package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.HelpComment;

import java.util.List;

public interface HelpCommentService extends IService<HelpComment> {
    void incrementLike(int commentId);
    List<HelpComment> getReplies(int parentId);
    // 新增：获取帖子直接评论数
    long countByPostId(Integer postId);// 新增方法
    void commentOnHelpPost(HelpComment comment);
    void replyComment(HelpComment reply);
}