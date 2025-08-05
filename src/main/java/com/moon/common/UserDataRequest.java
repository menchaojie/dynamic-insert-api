package com.moon.common;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "用户数据请求")
public class UserDataRequest {
    @Schema(description = "用户名", example = "张三")
    private String username;
    @Schema(description = "邮箱", example = "zhang@test.com")
    private String email;
    @Schema(description = "手机", example = "13800138000")
    private String phone;
    @Schema(description = "地址", example = "北京市朝阳区")
    private String address;

    // getter/setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}