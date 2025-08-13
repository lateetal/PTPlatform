package com.turn.ttorrent.tracker;

import com.turn.ttorrent.common.protocol.AnnounceRequestMessage;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;

// 管理和存储 torrents（种子文件）信息的仓库，它实现了对 torrents 的增、查、更新、清理等操作。
// 这个类的实现主要用于一个 Tracker 服务器，负责管理 torrent 信息并对参与下载和上传的 peer 进行跟踪。

//torrent存储仓库，能根据infohash的值，获取唯一的torrent，能实现上传
// torrent 相关信息：整个 BT 种子文件实际上就是一个 bencoding 编码的 Dictionary, 它有两个 Key, 分别是 announce 和 info
// announce是btTracker的url
// info是字典，对应资源相关信息，name，piece length（分片长度）
//      piece（处理将数据分片）
//      length / files（这两个键不能同时存在, 有且仅有其中一个，只是一个文件是length，文件夹是files）

public class TorrentsRepository {

    private final ReentrantLock[] myLocks;
    //  ConcurrentMap一种线程安全的map映射，键值对应，torrent 的哈希值--TrackedTorrent
    private final ConcurrentMap<String, TrackedTorrent> myTorrents;

    // 构造函数
    public TorrentsRepository(int locksCount) {

        if (locksCount <= 0) {
            throw new IllegalArgumentException("Lock count must be positive");
        }

        myLocks = new ReentrantLock[locksCount];
        for (int i = 0; i < myLocks.length; i++) {
            myLocks[i] = new ReentrantLock();
        }
        myTorrents = new ConcurrentHashMap<String, TrackedTorrent>();
    }

    //  根据传入的种子的哈希值hexInfoHash，获取TrackedTorrent对象
    public TrackedTorrent getTorrent(String hexInfoHash) {
        return myTorrents.get(hexInfoHash);
    }

    // torrent不存在，进行添加操作
    public void putIfAbsent(String hexInfoHash, TrackedTorrent torrent) {
        myTorrents.putIfAbsent(hexInfoHash, torrent);
        //调用myTorrents类型ConcurrentMap下的添加函数
    }
    // 更新torrent数据
    public TrackedTorrent putIfAbsentAndUpdate(String hexInfoHash, TrackedTorrent torrent,
                                               AnnounceRequestMessage.RequestEvent event, ByteBuffer peerId,
                                               String hexPeerId, String ip, int port, long uploaded, long downloaded,
                                               long left) throws UnsupportedEncodingException {
        TrackedTorrent actualTorrent;
        try {
            lockFor(hexInfoHash).lock();
            TrackedTorrent oldTorrent = myTorrents.putIfAbsent(hexInfoHash, torrent);
            actualTorrent = oldTorrent == null ? torrent : oldTorrent;
            actualTorrent.update(event, peerId, hexPeerId, ip, port, uploaded, downloaded, left);
        } finally {
            lockFor(hexInfoHash).unlock();
        }
        return actualTorrent;
    }

    // 锁，避免阻塞其他torrent操作
    private ReentrantLock lockFor(String torrentHash) {
        return myLocks[Math.abs(torrentHash.hashCode()) % myLocks.length];
    }

    @SuppressWarnings("unused")
    public void clear() {
        myTorrents.clear();
    }

    public void cleanup(int torrentExpireTimeoutSec) {
        for (TrackedTorrent trackedTorrent : myTorrents.values()) {
            try {
                lockFor(trackedTorrent.getHexInfoHash()).lock();
                trackedTorrent.collectUnfreshPeers(torrentExpireTimeoutSec);
                if (trackedTorrent.getPeers().size() == 0) {
                    myTorrents.remove(trackedTorrent.getHexInfoHash());
                }
            } finally {
                lockFor(trackedTorrent.getHexInfoHash()).unlock();
            }
        }
    }


    public Map<String, TrackedTorrent> getTorrents() {
        return new HashMap<String, TrackedTorrent>(myTorrents);
    }

}
