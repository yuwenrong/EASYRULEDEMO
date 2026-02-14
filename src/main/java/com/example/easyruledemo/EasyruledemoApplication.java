package com.example.easyruledemo;

import com.example.easyruledemo.rules.annotation.AdultRule;
import com.example.easyruledemo.rules.annotation.HighScoreRule;
import com.example.easyruledemo.rules.annotation.ActiveUserRule;
import com.example.easyruledemo.rules.composite.CompositeRulesDemo;
import com.example.easyruledemo.rules.json.JsonRulesDemo;
import com.example.easyruledemo.rules.mvel.MvelRulesDemo;
import com.example.easyruledemo.rules.programmatic.ProgrammaticRulesDemo;
import com.example.easyruledemo.rules.yaml.YamlRulesDemo;
import org.jeasy.rules.api.Facts;
import org.jeasy.rules.api.Rules;
import org.jeasy.rules.core.DefaultRulesEngine;
import com.example.easyruledemo.model.User;

import java.io.FileNotFoundException;

public class EasyruledemoApplication {

	public static void main(String[] args) throws Exception {
		System.out.println("=== EasyRule 各种使用方式演示 ===\n");

		// 1. 注解方式
		runAnnotationRules();
		System.out.println();

		// 2. 编程方式
		ProgrammaticRulesDemo.run();
		System.out.println();

		// 3. YAML格式
		YamlRulesDemo.run();
		System.out.println();

		// 4. JSON格式
		JsonRulesDemo.run();
		System.out.println();

// 		// 5. MVEL格式
// 		MvelRulesDemo.run();
// 		System.out.println();

		// 6. 复合规则示例（AND/OR逻辑）
		CompositeRulesDemo.run();
		System.out.println();

		System.out.println("=== 所有演示完成 ===");
	}

	private static void runAnnotationRules() {
		System.out.println("=== 注解方式规则示例 ===");

		// 创建用户事实
		User user1 = new User("Alice", 25, true, 85.5);
		User user2 = new User("Bob", 17, false, 95.5);

		// 创建规则
		Rules rules = new Rules();
		rules.register(new AdultRule());
		rules.register(new HighScoreRule());
		rules.register(new ActiveUserRule());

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
