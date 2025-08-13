package com.ptp.ptplatform.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("notification")
public class Notification {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String userId;
    private String type;
    private String title;
    private String content;
    private Integer targetId;
    private String targetType;
    private Boolean isRead;
    private LocalDateTime createTime;
}