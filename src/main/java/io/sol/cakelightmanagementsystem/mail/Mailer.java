package io.sol.cakelightmanagementsystem.mail;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/mail")
public class Mailer {
    private final MailService mailService;

    public Mailer(MailService mailService) {
        this.mailService = mailService;
    }

    @GetMapping("/send")
    public String sendMail(String to, String subject, String content) {
        mailService.sendMail(to, subject, content);
        return "redirect:/mail_success";
    }
}
