package com.example.easyruledemo.rules.annotation;

import com.example.easyruledemo.model.User;
import org.jeasy.rules.annotation.Action;
import org.jeasy.rules.annotation.Condition;
import org.jeasy.rules.annotation.Fact;
import org.jeasy.rules.annotation.Rule;

@Rule(name = "High Score Rule", description = "Check if user has high score and set level")
public class HighScoreRule {

    @Condition
    public boolean hasHighScore(@Fact("user") User user) {
        return user.getScore() >= 90;
    }

    @Action
    public void setHighLevel(@Fact("user") User user) {
        user.setLevel("High");
        System.out.println("User " + user.getName() + " is set to High level");
    }
}
