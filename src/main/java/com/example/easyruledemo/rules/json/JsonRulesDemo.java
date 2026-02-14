package com.example.easyruledemo.rules.json;

import com.example.easyruledemo.model.User;
import org.jeasy.rules.api.Facts;
import org.jeasy.rules.api.Rules;
import org.jeasy.rules.core.DefaultRulesEngine;
import org.jeasy.rules.mvel.MVELRuleFactory;
import org.jeasy.rules.support.reader.JsonRuleDefinitionReader;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class JsonRulesDemo {

    public static void run() throws Exception {
        System.out.println("=== JSON格式规则示例 ===");

        // 创建用户事实
        User user1 = new User("Alice", 25, true, 85.5);
        User user2 = new User("Bob", 17, false, 95.5);

        // 从JSON文件加载规则
        MVELRuleFactory ruleFactory = new MVELRuleFactory(new JsonRuleDefinitionReader());
        Rules rules = ruleFactory.createRules(new FileReader("target/classes/rules.json"));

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
