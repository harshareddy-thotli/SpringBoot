package com.jfs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailService {
	
	@Autowired
	JavaMailSender javaMailSender;

    public String sendEmail(String to) throws MessagingException {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("REDBUS OTP");
        int otp = (int)(Math.random()*900000) + 100000;
        message.setText("You OTP for RedBus is : "+otp);
        message.setFrom("harshavardhanreddythotli993@gmail.com");
        javaMailSender.send(message);
        
        MimeMessage msg = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(msg, true);

        helper.setFrom("harshavardhanreddythotli993@gmail.com");
        helper.setTo("miyapuramvaishnavi050@gmail.com");
        helper.setSubject("Your RedBus OTP");

        String htmlContent = "<h3>Your OTP for RedBus is: <b>" + otp + "</b></h3>"
                           + "<p>Please do not share this OTP with anyone.</p>";

        helper.setText(htmlContent, true); // true → enables HTML

        javaMailSender.send(msg);
        
        return "sent";
    }
}
