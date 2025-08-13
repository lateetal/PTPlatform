package com.ptp.ptplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user_recommendation_history")
public class RECOMMEND_HISTORY {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String username;
    private Integer torrentId;

    @TableField("recommended_at")
    private LocalDateTime recommendedAt;

    private Boolean shown;
    private Boolean clicked;

    public RECOMMEND_HISTORY() {}

    public RECOMMEND_HISTORY(String username, Integer torrentId) {
        this.username = username;
        this.torrentId = torrentId;
        this.recommendedAt = LocalDateTime.now();
        this.shown = false;
        this.clicked = false;
    }
}
