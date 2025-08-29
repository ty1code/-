package com.heart.util;

import com.fasterxml.jackson.annotation.JsonInclude;

public class Result<T> {
    private String code;
    private String msg;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Result() {
    }

    public Result(T data) {
        this.data = data;
    }

    public static Result success() {
        Result result = new Result<>();
        result.setCode("200");
        result.setMsg("成功");
        return result;
    }

    public static Result error() {
        Result result = new Result<>();
        result.setCode("500");
        result.setMsg("服务异常");
        return result;
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>(data);
        result.setCode("200");
        result.setMsg("成功");
        return result;
    }

    public static <T> Result<T> error(T data, String msg) {
        Result result = new Result();
        result.setCode("500");
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    public static Result error(String data) {
        Result result = new Result();
        result.setCode("500");
        result.setMsg("服务异常");
        result.setData(data);
        return result;
    }

    public static Result error(String code,String data,String msg) {
        Result result = new Result();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }


}
