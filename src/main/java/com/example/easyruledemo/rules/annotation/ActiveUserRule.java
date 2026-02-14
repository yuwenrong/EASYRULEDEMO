package com.example.easyruledemo.rules.annotation;

import com.example.easyruledemo.model.User;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Fact;
import org.jeasy.rules.annotation.Rule;

@Rule(name = "Active User Rule", description = "Check if user is active and set level")
public class ActiveUserRule {

    @Condition
    public boolean isActive(@Fact("user") User user) {
        return user.isActive();
    }

    @Action
    public void setActiveLevel(@Fact("user") User user) {
        user.setLevel("Active");
        System.out.println("User " + user.getName() + " is set to Active level");
    }
}
