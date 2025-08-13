package com.ptp.ptplatform.utils;
import java.util.HashMap;
import java.util.Map;

//AAAAAAAAAAAAAaaaaa
public class Result {
    private Boolean success;
    private Integer code;
    private String message;
    private Map<String,Object> data = new HashMap<>();

    public Boolean getSuccess() {
        return success;
    }
    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public Integer getCode() {
        return code;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public String getMessage() {
        return message;
    }
    public Result setMessage(String message) {
        this.message = message;
        return this;
    }
    public Map<String, Object> getData() {
        return data;
    }
    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    private Result() {}
    public static Result ok() {
        Result result = new Result();
        result.setSuccess(true);
        result.setCode(resultCode.SUCCESS);
        result.setMessage("成功");
        return result;
    }

    public static Result error(int i) {
        Result result = new Result();
        result.setSuccess(false);
        result.setCode(resultCode.ERROR);
        result.setMessage("失败");
        return result;
    }

    public Result success(Boolean success) {
        this.setSuccess(success);
        return this;
    }
    public Result message(String message) {
        this.setMessage(message);
        return this;
    }
    public Result code(Integer code) {
        this.setCode(code);
        return this;
    }

    public Result data(String key, Object value) {
        this.data.put(key,value);
        return this;
    }

    public Result data(Map<String, Object> map) {
        this.setData(map);
        return this;
    }

    public boolean isSuccess(){
        return success;
    }
}
