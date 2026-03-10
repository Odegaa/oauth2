package com.odegaa.oauth2.users;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JavaMailSender mailSender;

    public UserService(UserRepository userRepository, JavaMailSender mailSender) {
        this.userRepository = userRepository;
        this.mailSender = mailSender;
    }

    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(to);
        mailMessage.setFrom("odegaa.com");
        mailMessage.setSubject(subject);
        mailMessage.setText(body);

        mailSender.send(mailMessage);
    }

    public UserDTO getUserFromAuthentication(AbstractAuthenticationToken token) {
        Map<String, Object> attributes;

        if (token instanceof OAuth2AuthenticationToken) {
            assert ((OAuth2AuthenticationToken) token).getPrincipal() != null;
            attributes = ((OAuth2AuthenticationToken) token).getPrincipal().getAttributes();
        } else {
            throw new IllegalArgumentException("Invalid token type");
        }
        User user = getUser(attributes);
        userRepository.save(user);

        String subject = "Hello this is testing project with Java Spring Boot";
        String body = "This is testing project with Spring Boot by developer Odegaa";

        sendEmail(user.getEmail(), subject, body);

        return new UserDTO(
                getUser(attributes).getGivenName(),
                getUser(attributes).getFullName(),
                getUser(attributes).getEmail()
        );
    }

    private User getUser(Map<String, Object> attributes) {
        User user = new User();
        if (attributes.get("name") != null) {
            user.setFullName((String) attributes.get("name"));
        }
        if (attributes.get("given_name") != null) {
            user.setGivenName((String) attributes.get("given_name"));
        }
        if (attributes.get("email") != null) {
            user.setEmail((String) attributes.get("email"));
        }
        return user;
    }

}
