package com.momos.momos.service;

import com.momos.momos.client.MomosFeignClient;
import com.momos.momos.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private MomosFeignClient momosFeignClient;

    public String fetchEmail(String email) {

     return momosFeignClient.getUserEmail(email);
     


    }
}


