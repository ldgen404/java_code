package com.ldgen;

import com.ldgen.SpringBootInit.Jvm.UserChangePasswordEvent;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;

@SpringBootTest
public class Main {

    @Autowired
    ApplicationEventPublisher applicationEventPublisher;


    @Test
    public void contextLoads(){
        applicationEventPublisher.publishEvent(new UserChangePasswordEvent("1111111111"));
    }
}
