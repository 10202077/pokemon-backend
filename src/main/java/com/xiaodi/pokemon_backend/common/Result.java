package com.xiaodi.pokemon_backend.common;

public class Result<T> {
    private int code; //状态码
    private String message; //提示信息
    private T data; //具体数据，可以是任何类型

    //成功返回（带数据）
    public static <T> Result<T> success(T data){
        Result<T> r = new Result<>();
        r.code = 200;
        r.message = "success";
        r.data = data;
        return r;
    }

    //失败时返回（带错误码和消息）
    public static <T> Result<T> error(int code,String message){
        Result<T> r = new Result<>();
        r.code = code;
        r.message = message;
        return r;

    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
