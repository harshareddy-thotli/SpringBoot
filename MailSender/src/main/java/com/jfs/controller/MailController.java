package com.jfs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.service.MailService;

import jakarta.mail.MessagingException;

@RestController
@RequestMapping("/mail")
public class MailController {
	@Autowired
	MailService mailService;
	@PostMapping("/sent")
	public String sendEmail(@RequestParam(name="toEmail") String email) {
		try {
			return mailService.sendEmail(email);
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
}
