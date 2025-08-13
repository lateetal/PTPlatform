package com.ptp.ptplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ptp.ptplatform.entity.RequestComment;
import com.ptp.ptplatform.entity.RequestPost;

public interface RequestPostService extends IService<RequestPost> {
    void incrementLike(Integer postId);
    void incrementReplyCount(Integer postId);
    void likePost(Integer postId, String likerId);//点赞，并通知该帖子的作者。
    void commentOnRequestPost(RequestComment comment); //在帖子下发表一条新评论，并通知该帖子的作者。
}