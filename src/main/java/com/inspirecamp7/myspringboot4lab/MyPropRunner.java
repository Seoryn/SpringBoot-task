package com.inspirecamp7.myspringboot4lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {
    private static final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    // 1-4. @Value 사용
    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    @Autowired
    private MyPropProperties myPropProperties;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 1-4. @Value 방식
        // System.out.println("username: " + username);
        // System.out.println("port: " + port);
        logger.debug("username: {}", username);
        logger.debug("port: {}", port);

        // 1-5. @ConfigurationProperties 방식
        logger.info("username: {}", myPropProperties.getUsername());
        logger.info("port: {}", myPropProperties.getPort());
    }
}