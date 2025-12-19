package com.ldgen.SpringBootInit;

import org.springframework.context.ApplicationEvent;

public class UserChangePasswordEvent extends ApplicationEvent {
    private String userId;

    public UserChangePasswordEvent(Object source) {
        super(new Object());
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
