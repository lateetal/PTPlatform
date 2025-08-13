package com.ptp.ptplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName(value = "request_posts")
public class RequestPost {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;        // 使用包装类型以支持 null
    private String authorId;
    private String title;
    private String content;
    private String imageUrl;
    private Integer likeCount;
    private Integer replyCount;
    private LocalDateTime createTime;
}