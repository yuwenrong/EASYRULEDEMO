package com.example.easyruledemo.rules.composite;

import com.example.easyruledemo.model.User;
import com.example.easyruledemo.rules.annotation.AdultRule;
import com.example.easyruledemo.rules.annotation.ActiveUserRule;
import com.example.easyruledemo.rules.annotation.HighScoreRule;
import org.jeasy.rules.api.Facts;
import org.jeasy.rules.api.Rules;
import org.jeasy.rules.core.DefaultRulesEngine;
import org.jeasy.rules.support.composite.ActivationRuleGroup;
import org.jeasy.rules.support.composite.ConditionalRuleGroup;
import org.jeasy.rules.support.composite.UnitRuleGroup;

public class CompositeRulesDemo {

    public static void run() {
        System.out.println("=== 复合规则示例 (AND/OR 逻辑) ===");

        // 创建用户事实
        User user1 = new User("Alice", 25, true, 95.5); // 成年、活跃、高分
        User user2 = new User("Bob", 17, false, 85.5); // 未成年、不活跃、低分
        User user3 = new User("Charlie", 22, true, 85.5); // 成年、活跃、低分

        // 1. AND 逻辑示例 (UnitRuleGroup)
        System.out.println("\n1. AND 逻辑示例 (UnitRuleGroup)");
        runAndLogicDemo(user1, user2);

        // 2. OR 逻辑示例 (ActivationRuleGroup)
        System.out.println("\n2. OR 逻辑示例 (ActivationRuleGroup)");
        runOrLogicDemo(user1, user2, user3);

        // 3. 条件逻辑示例 (ConditionalRuleGroup)
        System.out.println("\n3. 条件逻辑示例 (ConditionalRuleGroup)");
        runConditionalLogicDemo(user1, user2, user3);
    }

    private static void runAndLogicDemo(User user1, User user2) {
        System.out.println("=== AND 逻辑：所有规则都必须满足 ===");

        // 创建AND规则组（所有规则都必须满足）
        UnitRuleGroup andGroup = new UnitRuleGroup("AND Rule Group", "所有条件都必须满足");
        andGroup.addRule(new AdultRule());
        andGroup.addRule(new ActiveUserRule());
        andGroup.addRule(new HighScoreRule());

        // 创建规则集
        Rules rules = new Rules();
        rules.register(andGroup);

        // 创建规则引擎
        DefaultRulesEngine rulesEngine = new DefaultRulesEngine();

        // 测试用户1：成年、活跃、高分（应该满足所有条件）
        System.out.println("\nTesting user1 (成年、活跃、高分): " + user1);
        Facts facts1 = new Facts();
        facts1.put("user", user1);
        rulesEngine.fire(rules, facts1);
        System.out.println("Result: " + user1);

        // 测试用户2：未成年、不活跃、低分（不应该满足任何条件）
        System.out.println("\nTesting user2 (未成年、不活跃、低分): " + user2);
        Facts facts2 = new Facts();
        facts2.put("user", user2);
        rulesEngine.fire(rules, facts2);
        System.out.println("Result: " + user2);
    }

    private static void runOrLogicDemo(User user1, User user2, User user3) {
        System.out.println("=== OR 逻辑：满足任一规则即可 ===");

        // 创建OR规则组（满足任一规则即可）
        ActivationRuleGroup orGroup = new ActivationRuleGroup("OR Rule Group", "满足任一条件即可");
        orGroup.addRule(new AdultRule());
        orGroup.addRule(new ActiveUserRule());
        orGroup.addRule(new HighScoreRule());

        // 创建规则集
        Rules rules = new Rules();
        rules.register(orGroup);

        // 创建规则引擎
        DefaultRulesEngine rulesEngine = new DefaultRulesEngine();

        // 测试用户1：成年、活跃、高分（应该触发第一个规则）
        System.out.println("\nTesting user1 (成年、活跃、高分): " + user1);
        Facts facts1 = new Facts();
        facts1.put("user", user1);
        rulesEngine.fire(rules, facts1);
        System.out.println("Result: " + user1);

        // 测试用户2：未成年、不活跃、低分（不应该触发任何规则）
        System.out.println("\nTesting user2 (未成年、不活跃、低分): " + user2);
        Facts facts2 = new Facts();
        facts2.put("user", user2);
        rulesEngine.fire(rules, facts2);
        System.out.println("Result: " + user2);

        // 测试用户3：成年、活跃、低分（应该触发第一个规则）
        System.out.println("\nTesting user3 (成年、活跃、低分): " + user3);
        Facts facts3 = new Facts();
        facts3.put("user", user3);
        rulesEngine.fire(rules, facts3);
        System.out.println("Result: " + user3);
    }

    private static void runConditionalLogicDemo(User user1, User user2, User user3) {
        System.out.println("=== 条件逻辑：根据优先级决定 ===");

        // 创建条件规则组（根据优先级规则的条件决定）
        ConditionalRuleGroup conditionalGroup = new ConditionalRuleGroup("Conditional Rule Group", "根据优先级规则的条件决定");
        conditionalGroup.addRule(new HighScoreRule()); // 优先级1（默认优先级）
        conditionalGroup.addRule(new AdultRule());    // 优先级2
        conditionalGroup.addRule(new ActiveUserRule()); // 优先级3

        // 创建规则集
        Rules rules = new Rules();
        rules.register(conditionalGroup);

        // 创建规则引擎
        DefaultRulesEngine rulesEngine = new DefaultRulesEngine();

        // 测试用户1：成年、活跃、高分（高分规则应该触发，然后可能触发其他规则）
        System.out.println("\nTesting user1 (成年、活跃、高分): " + user1);
        Facts facts1 = new Facts();
        facts1.put("user", user1);
        rulesEngine.fire(rules, facts1);
        System.out.println("Result: " + user1);

        // 测试用户2：未成年、不活跃、低分（不应该触发任何规则）
        System.out.println("\nTesting user2 (未成年、不活跃、低分): " + user2);
        Facts facts2 = new Facts();
        facts2.put("user", user2);
        rulesEngine.fire(rules, facts2);
        System.out.println("Result: " + user2);

        // 测试用户3：成年、活跃、低分（高分规则不触发，可能触发成年规则）
        System.out.println("\nTesting user3 (成年、活跃、低分): " + user3);
        Facts facts3 = new Facts();
        facts3.put("user", user3);
        rulesEngine.fire(rules, facts3);
        System.out.println("Result: " + user3);
    }

    // 规则引擎实例
    private static final DefaultRulesEngine rulesEngine = new DefaultRulesEngine();
}
