package com.lq.mylearn.singleton;

//懒汉模式，常用
public class LazyMode {

    private static LazyMode instance =null;

    private LazyMode(){

    }

    private static LazyMode getInstance(){
        if(instance==null){
            synchronized (LazyMode.class){
                if (instance==null){
                    instance = new LazyMode();
                }
            }
        }
        return instance;
    }
}
