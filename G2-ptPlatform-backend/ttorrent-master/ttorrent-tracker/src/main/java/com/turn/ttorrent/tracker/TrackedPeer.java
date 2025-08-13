/**
 * Copyright (C) 2011-2012 Turn, Inc.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.turn.ttorrent.tracker;

import com.turn.ttorrent.Constants;
import com.turn.ttorrent.bcodec.BEValue;
import com.turn.ttorrent.common.*;
import org.slf4j.Logger;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;


/**
 * A BitTorrent tracker peer.
 * <p>
 * <p>
 * Represents a peer exchanging on a given torrent. In this implementation,
 * we don't really care about the status of the peers and how much they
 * have downloaded / exchanged because we are not a torrent exchange and
 * don't need to keep track of what peers are doing while they're
 * downloading. We only care about when they start, and when they are done.
 * </p>
 * <p>
 * <p>
 * We also never expire peers automatically. Unless peers send a STOPPED
 * announce request, they remain as long as the torrent object they are a
 * part of.
 * </p>
 */

// 跟踪peer（对等结点，相当于使用该tracker的用户）
/* 管理一个TrackedTorrent种子的相关的用户对象，能帮助在下载时候找到对象。
* 新下载用户完成下载后被标记为完成，可以添加
* */
// 管理用户登录时间
public class TrackedPeer extends Peer {

  private static final Logger logger =
          TorrentLoggerFactory.getLogger(TrackedPeer.class);

  private final TimeService myTimeService;
  private long uploaded;
  private long downloaded;
  private long left;
  private TrackedTorrent torrent;//为什么包含这个实例？？

  /**
   * Represents the state of a peer exchanging on this torrent.
   * 展示用户和种子间的状态关系
   * <p>
   * <p>
   * Peers can be in the STARTED state, meaning they have announced
   * themselves to us and are eventually exchanging data with other peers.
   * Note that a peer starting with a completed file will also be in the
   * started state and will never notify as being in the completed state.
   * This information can be inferred from the fact that the peer reports 0
   * bytes left to download.
   * </p>
   * <p>
   * <p>
   * Peers enter the COMPLETED state when they announce they have entirely
   * downloaded the file. As stated above, we may also elect them for this
   * state if they report 0 bytes left to download.
   * </p>
   * <p>
   * <p>
   * Peers enter the STOPPED state very briefly before being removed. We
   * still pass them to the STOPPED state in case someone else kept a
   * reference on them.
   * </p>
   */
  public enum PeerState {
    UNKNOWN,
    STARTED,
    COMPLETED,
    STOPPED
  }

  private PeerState state;
  private long lastAnnounce; //登录时间记录

  /**
   * Instantiate a new tracked peer for the given torrent.
   * 为给定的 torrent 实例化一个新的跟踪对等点。
   *
   * @param torrent The torrent this peer exchanges on.
   * @param ip      The peer's IP address.
   * @param port    The peer's port.
   * @param peerId  The byte-encoded peer ID.
   */
  public TrackedPeer(TrackedTorrent torrent, String ip, int port, ByteBuffer peerId) {
    this(torrent, ip, port, peerId, new SystemTimeService());
  }

  TrackedPeer(TrackedTorrent torrent, String ip, int port,
              ByteBuffer peerId, TimeService timeService) {
    super(ip, port, peerId);
    myTimeService = timeService;
    this.torrent = torrent;

    // Instantiated peers start in the UNKNOWN state.
    this.state = PeerState.UNKNOWN;
    this.lastAnnounce = myTimeService.now();

    this.uploaded = 0;
    this.downloaded = 0;
    this.left = 0;
  }

  /**
   * Update this peer's state and information.
   * <p>
   * <p>
   * <b>Note:</b> if the peer reports 0 bytes left to download, its state will
   * be automatically be set to COMPLETED.
   * </p>
   *
   * @param state      The peer's state.
   * @param uploaded   Uploaded byte count, as reported by the peer.
   * @param downloaded Downloaded byte count, as reported by the peer.
   * @param left       Left-to-download byte count, as reported by the peer.
   */
  public void update(PeerState state, long uploaded, long downloaded,
                     long left) {

    // 自动检测下载完成
    if (PeerState.STARTED.equals(state) && left == 0) {
      state = PeerState.COMPLETED;
    }

    if (!state.equals(this.state)) {
      logger.trace("Peer {} {} download of {}.",
              new Object[]{
                      this,
                      state.name().toLowerCase(),
                      this.torrent,
              });
    }

    this.state = state;
    this.lastAnnounce = myTimeService.now();
    this.uploaded = uploaded;
    this.downloaded = downloaded;
    this.left = left;
  }

  /**
   * Tells whether this peer has completed its download and can thus be
   * considered a seeder.
   * 告知这个peer是否完成上传，能否作为一个seeder种子持有者
   */
  public boolean isCompleted() {
    return PeerState.COMPLETED.equals(this.state);
  }

  /**
   * Returns how many bytes the peer reported it has uploaded so far.
   */
  public long getUploaded() {
    return this.uploaded;
  }

  /**
   * Returns how many bytes the peer reported it has downloaded so far.
   */
  public long getDownloaded() {
    return this.downloaded;
  }

  /**
   * Returns how many bytes the peer reported it needs to retrieve before
   * its download is complete.
   * 目前还剩余多少内容没有下载
   */
  public long getLeft() {
    return this.left;
  }

  /**
   * Tells whether this peer has checked in with the tracker recently.
   * <p>
   * <p>
   * Non-fresh peers are automatically terminated and collected by the
   * Tracker.
   * 用户是否活跃
   * </p>
   */
  public boolean isFresh(int expireTimeoutSec) {
    return this.lastAnnounce + expireTimeoutSec * 1000 > myTimeService.now();
  }

  /**
   * Returns a BEValue representing this peer for inclusion in an
   * announce reply from the tracker.
   * <p>
   * The returned BEValue is a dictionary containing the peer ID (in its
   * original byte-encoded form), the peer's IP and the peer's port.
   */
  public BEValue toBEValue() throws UnsupportedEncodingException {
    Map<String, BEValue> peer = new HashMap<String, BEValue>();
    if (this.hasPeerId()) {
      peer.put("peer id", new BEValue(this.getPeerIdArray()));
    }
    peer.put("ip", new BEValue(this.getIp(), Constants.BYTE_ENCODING));
    peer.put("port", new BEValue(this.getPort()));
    return new BEValue(peer);
  }
}
