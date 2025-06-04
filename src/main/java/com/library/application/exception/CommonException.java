package com.library.application.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import org.springframework.http.HttpStatus;


@Getter

public class CommonException extends RuntimeException {
    private final HttpStatus status;

    /**
     * @param msg
     * @param status
     */

    public  CommonException(String msg,HttpStatus status) {
        super(msg);
        this.status = status;

    }

    public CommonException(String msg, HttpStatus status, Throwable t) {
        super(msg, t);
        this.status = status;
    }

}
