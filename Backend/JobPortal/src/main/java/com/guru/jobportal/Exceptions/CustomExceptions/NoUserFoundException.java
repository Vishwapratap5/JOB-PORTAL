package com.guru.jobportal.Exceptions.CustomExceptions;

public class NoUserFoundException extends RuntimeException{
    public NoUserFoundException(String s) {
        super(s);
    }
}
