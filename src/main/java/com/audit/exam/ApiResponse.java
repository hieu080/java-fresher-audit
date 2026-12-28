package com.audit.exam;

public class ApiResponse <T>{
    private int code;
    private T data;
    private String message;

    public ApiResponse(int i, Object o, String mes) {
    }
}
