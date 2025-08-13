package com.ptp.ptplatform.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("download_torrent")
public class DOWNLOAD_TORRENT {

    private Integer id;
    private String username;
    private Integer torrentid;
    private boolean finished;
    private LocalDateTime created;
    private LocalDateTime updated;
    private long fileSize;


    public DOWNLOAD_TORRENT() {}

    public DOWNLOAD_TORRENT(String username, Integer torrentid, long fileSize) {
        this.username = username;
        this.torrentid = torrentid;
        this.created = LocalDateTime.now();
        this.updated = this.created;
        this.fileSize = fileSize;
        this.finished = false;
    }
}
