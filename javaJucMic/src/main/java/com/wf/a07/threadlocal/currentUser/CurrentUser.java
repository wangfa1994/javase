package com.wf.a07.threadlocal.currentUser;

public class CurrentUser {

    private static final ThreadLocal<String> USER_INFO = new ThreadLocal<>();

    public static void set(String user){
        USER_INFO.set(user);
    }

    public static String getCurrentUSer(){
        return USER_INFO.get();
    }

    public static void clear(){
        USER_INFO.remove();
    }
}
