package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.HelpComment;
import com.ptp.ptplatform.entity.HelpPost;

public interface HelpPostService extends IService<HelpPost> {
    void incrementLike(Integer postId);
    void incrementReplyCount(Integer postId);
    void likePost(Integer postId, String likerId);//点赞，并通知该帖子的作者。
    void commentOnHelpPost(HelpComment comment); //在帖子下发表一条新评论，并通知该帖子的作者。
}