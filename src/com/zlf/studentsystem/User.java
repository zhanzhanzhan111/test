package com.zlf.studentsystem;


//注册功能：
//1，用户名需要满足以下要求：
//验证要求：
//用户名唯一
//用户名长度必须在3-15位之间
//只能是字母加数字的组合，但是不能是纯数字





//忘记密码：
//1，键盘录入用户名，判断当前用户名是否存在，如不存在，直接结束方法，并提示：未注册
//2，键盘录入身份证号码和手机号码
//3，判断当前用户的身份证号码和手机号码是否一致，
//如果一致，则提示输入密码，进行修改。
//如果不一致，则提示：账号信息不匹配，修改失败。


public class User {
    //用户类：
//属性：用户名、密码、身份证号码、手机号码
    private String username;
    private String password;
    private String idNumber;
    private String phoneNumber;

    public User() {
    }

    public User(String username, String password, String idNumber, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.idNumber = idNumber;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
