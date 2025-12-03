package com.heart.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;


public class User {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private int id;
    private String name;
    @JsonInclude(JsonInclude.Include.NON_NULL)//为空时不返回
    private String password;
    private String headerUrl;
    private String sex;
    private String birdate;
    private String num;
    private String address;
    private int likeCount;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", headerUrl='" + headerUrl + '\'' +
                ", sex='" + sex + '\'' +
                ", birdate='" + birdate + '\'' +
                ", num='" + num + '\'' +
                ", address='" + address + '\'' +
                ", likeCount=" + likeCount +
                '}';
    }


    public int getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getBirdate() {
        return birdate;
    }

    public void setBirdate(String birdate) {
        this.birdate = birdate;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHeaderUrl() {
        return headerUrl;
    }

    public void setHeaderUrl(String headerUrl) {
        this.headerUrl = headerUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
