// 邀请码类
// 注册时使用的
package com.ptp.ptplatform.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.UUID;

@Table(name = "invite_code")
public class INVITE_CODE {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String code;
    private String generateUser;
    private Boolean isUsed;

    //方法
    public Integer getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getGenerateUser() {
        return generateUser;
    }

    public Boolean getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(Boolean isUsed) {
        this.isUsed = isUsed;
    }

    // Constructor (optional)
    public INVITE_CODE() {}

    //code是10位随机生成密码
    public INVITE_CODE(String generateUser) {
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        this.code = uuid.substring(0, 8);
        this.generateUser = generateUser;
        this.isUsed = false;
    }
}