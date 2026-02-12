package com.study.deploy.security;

public class UnauthenticatedException extends RuntimeException{

    public UnauthenticatedException(String msg) {
        super(msg);
    }

}
