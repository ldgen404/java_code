package com.ldgen.SpringBootInit;

import org.springframework.context.ApplicationListener;

public class MessageListener implements ApplicationListener<UserChangePasswordEvent> {
    @Override
    public void onApplicationEvent(UserChangePasswordEvent event) {
        System.out.println("收到时间"+event);
        System.out.println("开始执行业务操作给用户发送短信。用户userId为：" +event.getUserId());
    }

}
