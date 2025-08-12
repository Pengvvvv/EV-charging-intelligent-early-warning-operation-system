使用说明书

 1. 系统概述

EV充电桩智能预警操作系统是一个基于Drools规则引擎的智能预警系统，用于监测和分析充电桩运行数据，自动识别潜在故障并生成预警报告。系统通过分析充电桩的三元组数据，应用预定义的业务规则，识别五种主要故障类型并统计其发生频率。

 2. 系统功能

- 充电桩故障预警分析
- 故障类型自动识别
- 故障统计与分类
- 结果报告生成
- 数据持久化存储

 3. 系统组成

 3.1 主要文件结构

EV-charging-intelligent-early-warning-operation-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── drools/
│   │   │       ├── DroolsChargingPileFault.java   主分析程序
│   │   │       ├── ReadExcel.java                 Excel数据读取
│   │   │       ├── Start.java                     程序启动入口
│   │   │       └── Triple.java                    三元组数据结构
│   │   └── resources/
│   │       ├── data/
│   │       │   ├── 样本三元组.nt                  输入数据文件
│   │       │   ├── 预警样本.xlsx                  Excel预警样本
│   │       │   └── results.txt                    输出结果文件
│   │       └── rules/
│   │           └── early_warning.drl              Drools规则文件
├── target/
│   └── lineloss.jar                               可执行JAR文件
└── pom.xml                                        Maven配置文件

 3.2 主要类说明

1. Start.java - 程序主入口，协调整个分析流程
2. DroolsChargingPileFault.java - 核心分析类，实现Drools规则引擎的集成和故障分析
3. ReadExcel.java - 负责读取Excel格式的预警样本数据
4. Triple.java - 定义三元组数据结构，用于表示充电桩数据

 4. 安装与配置

 4.1 环境要求

- Java JDK 18.0.2
- Maven 3.6.3

 4.2 安装步骤

1. 克隆或下载项目源代码
2. 在项目根目录下执行Maven构建命令：
   
   mvn clean install
   
3. 构建完成后，在target目录下会生成可执行JAR文件lineloss.jar

 5. 使用说明

 5.1 运行程序

1. 通过命令行运行：
   
 java -jar lineloss.jar 或  java -cp lineloss.jar drools.Start

 5.2 输入数据准备

1. 将充电桩数据以三元组格式保存在src/main/resources/data/样本三元组.nt文件中
2. 格式示例：
   
   <充电桩ID> <属性> <值>
 

 5.3 输出结果
程序运行完成后，会在src/main/resources/data/results.txt文件中生成分析报告.

 6. 故障类型说明

系统可识别以下五种故障类型：

1. 5001告警 - 连续两辆不同的车10分钟之内驶离，且该时段产生零电量订单或者短时长（小于1分钟）订单
2. 5003告警 - 直流桩连续2笔订单，平均电流<20A(平均电流=总电量/充电时长/400V)
3. 5004告警 - 直流桩5天内无订单；交流桩15天内无订单（目前默认为直流桩）
4. 5006告警 - 单桩每日订单次数大于等于10次，且零电量订单占比大于等于40%
5. 5008告警 - 单桩每日订单次数大于等于10次，且零电量订单占比大于等于40%

 7. 自定义规则

如需修改或添加新的预警规则：

1. 编辑src/main/resources/rules/early_warning.drl文件
2. 按照Drools规则语法编写新规则
3. 重新构建项目