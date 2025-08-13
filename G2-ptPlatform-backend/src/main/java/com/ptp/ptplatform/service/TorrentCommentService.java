package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.TorrentComment;

import java.util.List;

public interface TorrentCommentService extends IService<TorrentComment> {
    void incrementLike(int commentId);
    List<TorrentComment> getReplies(int parentId);
    void commentOnTorrentPost(TorrentComment comment);
}