package com.ptp.ptplatform.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ANNOUNCEMENT {
    private Integer id;
    private String title;
    private String content;
    private LocalDateTime createTime;
}