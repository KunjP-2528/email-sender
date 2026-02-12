package com.example.Email_sender;

import com.example.Email_sender.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send")
    public String sendMail() {
        emailService.sendHtmlMail(
                "richap0804@gmail.com",
                "Richa"
        );
        return "Email sent successfully!";
    }

}

