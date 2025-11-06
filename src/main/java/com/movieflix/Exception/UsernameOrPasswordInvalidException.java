package com.movieflix.Exception;

public class UsernameOrPasswordInvalidException extends RuntimeException{

    public UsernameOrPasswordInvalidException(String message) {
        super(message);
    }
}
