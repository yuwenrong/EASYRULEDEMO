package com.example.easyruledemo.rules.annotation;

import com.example.easyruledemo.model.User;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Fact;
import org.jeasy.rules.annotation.Rule;

@Rule(name = "Adult Rule", description = "Check if user is adult and set level")
public class AdultRule {

    @Condition
    public boolean isAdult(@Fact("user") User user) {
        return user.getAge() >= 18;
    }

    @Action
    public void setAdultLevel(@Fact("user") User user) {
        user.setLevel("Adult");
        System.out.println("User " + user.getName() + " is set to Adult level");
    }
}
