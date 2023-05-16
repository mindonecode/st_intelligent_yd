package kr.co.mindone.intelligent.manage.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

@Service
@Slf4j
@AllArgsConstructor
public class EmailService {
    private final Environment environment;

    public void sendEmail(String recipient, String subject, String messageText) throws Exception {
        // 메일 설정
        String host = "smtp.gmail.com";
        String username = "mindone2001@gmail.com";  // 보내는 사람 이메일 주소
        String password = environment.getProperty("mailpw"); // 프로퍼티에서 비밀번호 가져오기
//        String password = "juxuhakudgjeydug";
        // 메일 속성 설정
        Properties props = new Properties();
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.user", username);
        props.put("mail.smtp.password", password);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");

        // 세션 생성
        Session session = Session.getDefaultInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        Transport transport = session.getTransport("smtp");

        // 메일 작성
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(username));  // 보내는 사람 이메일 주소
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipient));  // 받는 사람 이메일 주소
        message.setSubject(subject);
        message.setText(messageText);

        // 메일 전송
        transport.connect();
        Transport.send(message);
    }
}
