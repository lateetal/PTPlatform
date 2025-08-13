package com.turn.ttorrent.tracker;

public interface AddressChecker {

  /**
   * this method must return true if is incorrect ip and other peers can not connect to this peer. If this method return true
   * tracker doesn't register the peer for current torrent
   *
   * 检验传入的peer ip是否是正确的
   * @param ip specified address
   */
  boolean isBadAddress(String ip);

}
