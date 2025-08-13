package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.RequestComment;

import java.util.List;

public interface RequestCommentService extends IService<RequestComment> {
    void incrementLike(int commentId);
    List<RequestComment> getReplies(int parentId);
    // 新增：获取帖子直接评论数
    long countByPostId(Integer postId);// 新增方法
    void commentOnRequestPost(RequestComment comment);
    void replyComment(RequestComment reply);
}