# EasyRule Demo Project

## 项目介绍

本项目是一个使用 EasyRule 规则引擎的示例项目，展示了 EasyRule 的各种使用方式和场景，包括：

1. **注解方式**：使用 `@Rule`、`@Condition`、`@Action` 注解定义规则
2. **编程方式**：使用 `RuleBuilder` 和 lambda 表达式创建规则
3. **YAML 格式**：从 YAML 文件加载规则定义
4. **JSON 格式**：从 JSON 文件加载规则定义
5. **MVEL 格式**：从 MVEL 文件加载规则定义
6. **复合规则**：使用 AND/OR 逻辑组合多个规则

## 技术栈

- Java 11
- Spring Boot 2.7.15
- EasyRule 4.1.0
- Maven 3.8+

## 项目结构

```
easyruledemo/
├── src/
│   ├── main/
│   │   ├── java/com/example/easyruledemo/
│   │   │   ├── model/             # 数据模型
│   │   │   ├── rules/             # 规则定义
│   │   │   │   ├── annotation/    # 注解方式规则
│   │   │   │   ├── programmatic/  # 编程方式规则
│   │   │   │   ├── yaml/          # YAML 格式规则
│   │   │   │   ├── json/          # JSON 格式规则
│   │   │   │   ├── mvel/          # MVEL 格式规则
│   │   │   │   └── composite/     # 复合规则（AND/OR逻辑）
│   │   │   └── EasyruledemoApplication.java  # 主应用程序
│   │   └── resources/
│   │       ├── rules.yaml         # YAML 规则定义文件
│   │       ├── rules.json         # JSON 规则定义文件
│   │       └── rules.mvel         # MVEL 规则定义文件
│   └── test/                      # 测试代码
├── pom.xml                        # Maven 配置文件
└── README.md                      # 项目说明文件
```

## 规则示例

### 1. 注解方式规则

- **AdultRule**：检查用户是否成年（年龄 >= 18）
- **HighScoreRule**：检查用户是否高分（分数 >= 90）
- **ActiveUserRule**：检查用户是否活跃（active == true）

### 2. 编程方式规则

使用 `RuleBuilder` 和 lambda 表达式动态创建规则，无需创建单独的规则类。

### 3. YAML 格式规则

从 `rules.yaml` 文件加载规则定义，支持外部配置和动态更新。

### 4. JSON 格式规则

从 `rules.json` 文件加载规则定义，适合与 REST API 集成。

### 5. MVEL 格式规则

从 `rules.mvel` 文件加载规则定义，支持更复杂的表达式。

### 6. 复合规则（AND/OR 逻辑）

- **AND 逻辑**：使用 `UnitRuleGroup`，要求所有规则都必须满足
- **OR 逻辑**：使用 `ActivationRuleGroup`，只要任一规则满足即可
- **条件逻辑**：使用 `ConditionalRuleGroup`，根据优先级规则的条件决定

## 运行项目

### 1. 环境要求

- JDK 11 或更高版本
- Maven 3.8 或更高版本

### 2. 构建项目

```bash
mvn clean package
```

### 3. 运行项目

```bash
mvn exec:java -Dexec.mainClass="com.example.easyruledemo.EasyruledemoApplication"
```

### 4. 运行结果

项目运行后，会输出各种规则执行的结果，包括：

- 注解方式规则执行结果
- 编程方式规则执行结果
- YAML 格式规则执行结果
- JSON 格式规则执行结果
- 复合规则（AND/OR 逻辑）执行结果

## 扩展指南

### 添加新规则

1. **注解方式**：创建新的规则类，使用 `@Rule`、`@Condition`、`@Action` 注解
2. **编程方式**：使用 `RuleBuilder` 创建规则
3. **文件格式**：在对应的 YAML/JSON/MVEL 文件中添加规则定义
4. **复合规则**：使用 `UnitRuleGroup`、`ActivationRuleGroup` 或 `ConditionalRuleGroup` 组合规则

### 自定义规则引擎配置

可以通过 `RulesEngineParameters` 配置规则引擎的行为，例如：

- 跳过已执行的规则
- 当规则执行时跳过后续规则
- 启用规则描述

## 注意事项

1. **Java 版本**：项目使用 Java 11，确保开发环境和运行环境的 Java 版本一致
2. **Spring Boot 版本**：项目使用 Spring Boot 2.7.15，与 Java 11 兼容
3. **EasyRule 版本**：项目使用 EasyRule 4.1.0，确保依赖版本正确
4. **规则文件格式**：确保 YAML、JSON、MVEL 文件的格式正确，否则会导致加载失败

## 参考资料

- [EasyRule 官方文档](https://github.com/j-easy/easy-rules/wiki)
- [Spring Boot 官方文档](https://spring.io/docs)
- [Maven 官方文档](https://maven.apache.org/guides/)

## 许可证

本项目为示例项目，仅供学习和参考使用。