package com.example.thread.User.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.thread.User.model.ForgotPasswordRequest;
import com.example.thread.User.model.User;
import com.example.thread.User.repo.UserRepo;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

@Service
public class ForgotPasswordService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepo userRepo;

    @Value("${mail.smtp.username:noreply@example.com}")
    private String mailUsername;

    @Value("${mail.smtp.password:}")
    private String mailPassword;

    @Value("${frontend.url:http://localhost:3000}")
    private String frontendUrl;

    public boolean checkEmail(String email) {

        User user = userRepo.findByEmail(email);

        boolean f = false;
        if (user != null) {

            Random random = new Random();
            int num = random.nextInt(999999);
            user.setPasswordToken(getEncodedPassword(String.format("%d", num)));
            userRepo.save(user);
            f = true;
        }
        return f;
    }

    private String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }

    public Boolean ResPassword(ForgotPasswordRequest user) throws Exception {

        boolean f = false;

        User User1 = userRepo.findByEmail(user.getEmail());
        String newPass = user.getUserPassword();
        String passwdtoken = user.getPasswordTokengiven();

        if (User1 != null && User1.getPasswordToken().equalsIgnoreCase(passwdtoken)) {
            User1.setUserPassword(getEncodedPassword(newPass));
            userRepo.save(User1);
            f = true;

        }
        return f;

    }

    public boolean sendEmail(String emailTo) {
        boolean f = false;
        String to = emailTo;
        String from = mailUsername;

        // Variable for gmail
        String host = "smtp.gmail.com";

        // get the system properties
        Properties properties = System.getProperties();
        System.out.println("PROPERTIES " + properties);

        // setting important information to properties object

        // host set
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(mailUsername, mailPassword);
            }
        });

        session.setDebug(true);

        User user = userRepo.findByEmail(emailTo);

        String passwordToken = user.getPasswordToken();

        // Step 2 : compose the message [text,multi media]
        MimeMessage m = new MimeMessage(session);

        try {

            // from email
            m.setFrom(from);
            // adding recipient to message
            m.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            // adding subject to message
            m.setSubject("Password change Request for UserName : " + user.getUserName());
            // adding text to message
            m.setText(
                    "Dear user,\nPlease Click on the link to update Password \n " + frontendUrl + "/account/reset?id="
                            + passwordToken + "\n\n" + "Thanks\nTeam Thread");

            // send
            // Step 3 : send the message using Transport class
            Transport.send(m);
            f = true;
            System.out.println("Sent success...................");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }

}
