package com.lq.mylearn.bean;

//重写hashcode和equals方法
public class User01 {

    private int id;
    private String username;
    private String pwd;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    @Override
    public int hashCode() {

        int result = 12;
        result =result*31+(new Integer(id)).hashCode();
        result =result*31+username.hashCode();
        result =result*31+pwd.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof User01){
            User01 user = (User01) obj;
            boolean idEquals = (id != 0) &&(id==user.getId());
            boolean nameEquals = (id != 0) &&(username.equals(user.getUsername()));
            boolean pwdEquals = (id != 0) &&(pwd.equals(user.getPwd()));
            return idEquals&&nameEquals&&pwdEquals;
        }
        return false;
    }
}
