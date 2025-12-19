package com.ldgen.SpringBootInit;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ListenerEvent {

    @EventListener({UserChangePasswordEvent.class})
    public void LogListener(UserChangePasswordEvent event) {
        System.out.println("搜到事件"+event);
        System.out.println("开始执行业务操作生成关键日志。用户userId为：" +event.getUserId());
    }

    @EventListener({ UserChangePasswordEvent.class })
    public void messageListener(UserChangePasswordEvent event) {
        System.out.println("收到事件:" + event);
        System.out.println("开始执行业务操作给用户发送短信。用户userId为：" + event.getUserId());
    }



}
