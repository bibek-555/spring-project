package com.bway.springproject.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailUtils {
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Value("${spring.mail.username}")
	private String fromEmail;

	
	public void sendEmail(String toEmail, String subject, String message) {
		
		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setFrom(fromEmail);
		mail.setTo(toEmail);
		mail.setSubject(subject);
		mail.setText(message);
		
		mailSender.send(mail);
		
	}

}
