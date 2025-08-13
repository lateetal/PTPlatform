package com.turn.ttorrent.common;

public class SystemTimeService implements TimeService {

  @Override
  public long now() {
    return System.currentTimeMillis();
  }
  // 返回自 Unix 纪元（1970-01-01 00:00:00 UTC） 以来的毫秒数（long 类型）
}
