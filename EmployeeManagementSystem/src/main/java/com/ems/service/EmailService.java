package com.ems.service;

import com.ems.entity.Email;
import com.ems.repository.EmailRepositiry;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private EmailRepositiry emailRepositiry;

    public void sendEmail(String to, String subject, String message){
        Email e = new Email();
        e.setRecipient(to);
        e.setSubject(subject);
        e.setMessage(message);
        e.setSentAt(LocalDateTime.now());

        try{
            SimpleMailMessage mes = new SimpleMailMessage();
            mes.setTo(to);
            mes.setSubject(subject);
            mes.setText(message);

            mailSender.send(mes);
            e.setStatus("SUCCESS");
        } catch (Exception ex) {
            e.setStatus("FAILURE");
        }
        emailRepositiry.save(e);
    }

    public void sendResetLink(String toEmail, String resetLink){
        String subject = "Password reset request Link";
        String message = "Hello \n\n Click the below reset link to reset your password:" +
                "\n"+resetLink+"\n\n if you didn't request this, please ignore his email";
        sendEmail(toEmail,subject,message);
    }
}
