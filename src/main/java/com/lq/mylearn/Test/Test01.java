package com.lq.mylearn.Test;

import com.lq.mylearn.bean.User01;

public class Test01 {
    public static void main(String[] args) {
        User01 user01 = new User01();
        user01.setId(1);
        user01.setUsername("zhang");
        user01.setPwd("123");
        User01 user02 = new User01();
        user02.setId(1);
        user02.setUsername("zhang");
        user02.setPwd("123");
        System.out.println(user01.equals(user02));

    }
}
