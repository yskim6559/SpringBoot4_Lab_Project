package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.property.MyPropProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class MyPropRunner implements ApplicationRunner {
    private final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);
    @Value("${myprop.username}")
    String username;

    @Value("${myprop.port}")
    int port;

    @Autowired
    MyPropProperties properties;

    @Autowired
    MyEnvironment myEnvironment;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        //System.out.println("환경변수 myprop.username= " + myPropUserName);
        //System.out.println("환경변수 myprop.port= " + myPropPort);
        logger.debug("${myprop.myPropUserName} = {}", username);
        logger.debug("${myprop.port} = {}", port);

        logger.info("MyProperties.getUserName() = {}", properties.getUserName());
        logger.info("MyProperties.getPort()={}", properties.getPort());
        logger.info("현재 모드 = {}", myEnvironment.getMode());
    }
}
