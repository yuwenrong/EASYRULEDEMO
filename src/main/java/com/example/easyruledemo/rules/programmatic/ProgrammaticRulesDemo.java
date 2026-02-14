package com.example.easyruledemo.rules.programmatic;

import com.example.easyruledemo.model.User;
import org.jeasy.rules.api.Facts;
import org.jeasy.rules.api.Rules;
import org.jeasy.rules.core.DefaultRulesEngine;
import org.jeasy.rules.core.RuleBuilder;

public class ProgrammaticRulesDemo {

    public static void run() {
        System.out.println("=== 编程方式规则示例 ===");

        // 创建用户事实
        User user1 = new User("Alice", 25, true, 85.5);
        User user2 = new User("Bob", 17, false, 95.5);

        // 创建规则
        var adultRule = new RuleBuilder()
                .name("Adult Rule")
                .description("Check if user is adult and set level")
                .when(facts -> ((User) facts.get("user")).getAge() >= 18)
                .then(facts -> {
                    User user = (User) facts.get("user");
                    user.setLevel("Adult");
                    System.out.println("Set " + user.getName() + " to Adult level");
                })
                .build();

        var highScoreRule = new RuleBuilder()
                .name("High Score Rule")
                .description("Check if user has high score and set level")
                .when(facts -> ((User) facts.get("user")).getScore() >= 90)
                .then(facts -> {
                    User user = (User) facts.get("user");
                    user.setLevel("VIP");
                    System.out.println("Set " + user.getName() + " to VIP level");
                })
                .build();

        var activeRule = new RuleBuilder()
                .name("Active Rule")
                .description("Check if user is active and set level")
                .when(facts -> ((User) facts.get("user")).isActive())
                .then(facts -> {
                    User user = (User) facts.get("user");
                    user.setLevel("Active");
                    System.out.println("Set " + user.getName() + " to Active level");
                })
                .build();

        // 创建规则集
        Rules rules = new Rules();
        rules.register(adultRule);
        rules.register(highScoreRule);
        rules.register(activeRule);

        // 创建规则引擎
        DefaultRulesEngine rulesEngine = new DefaultRulesEngine();

        // 测试用户1
        System.out.println("\nTesting user1: " + user1);
        Facts facts1 = new Facts();
        facts1.put("user", user1);
        rulesEngine.fire(rules, facts1);
        System.out.println("Result: " + user1);

        // 测试用户2
        System.out.println("\nTesting user2: " + user2);
        Facts facts2 = new Facts();
        facts2.put("user", user2);
        rulesEngine.fire(rules, facts2);
        System.out.println("Result: " + user2);
    }
}
