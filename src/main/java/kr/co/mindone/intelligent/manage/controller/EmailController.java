package kr.co.mindone.intelligent.manage.controller;

import io.swagger.annotations.Api;
import kr.co.mindone.intelligent.common.base.BaseContoller;
import kr.co.mindone.intelligent.manage.service.EmailService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "Manage")
@RequestMapping("mng")
@RestController
@AllArgsConstructor
public class EmailController extends BaseContoller {

    @Autowired
    private EmailService emailService;

    @PostMapping("/sendEmail")
    public ResponseEntity<String> sendEmail() {
        String recipient = "xogh2120@gmail.com";
        String subject = "로그 경보";
        String messageText = "로그 이상징후 발생";
        try {
            emailService.sendEmail(recipient, subject, messageText);
            return ResponseEntity.ok("Email sent successfully.");
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to send email.");
        }
    }

}
