package com.ingsoftware.ingsoftware.service;

public interface EmailService {

    void sendEmail(Integer userId) throws Exception;
    String getEmailTemplate(Integer userId) throws Exception;
}
