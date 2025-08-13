package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.TORRENT;

public interface TorrentService extends IService<TORRENT> {
    TORRENT getTorrentById(Integer id);  // Add this method
    void incrementLike(int postId);
    void incrementReplyCount(int postId);

}