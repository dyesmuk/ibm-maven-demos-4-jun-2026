package com.demo.service;

import com.demo.common.CommonMessage;

public class ServiceMessage {

    public static String getServiceMessage() {
        return CommonMessage.getMessage() + " -> Service Layer";
    }
}
