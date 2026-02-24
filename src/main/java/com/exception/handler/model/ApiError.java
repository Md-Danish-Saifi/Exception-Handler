package com.exception.handler.model;

import java.util.Date;

public class ApiError {
    public int status;
    public String message;
    public Date date;

    public ApiError(int status, String message, Date date) {
        this.status = status;
        this.message = message;
        this.date = date;
    }
}
