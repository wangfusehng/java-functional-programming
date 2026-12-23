# Java 函数式编程学习

使用 Java 21 学习 Lambda、函数式接口、方法引用、Stream、Optional 和函数组合。
示例仅使用 JDK 标准库，不依赖第三方运行时库。

## 环境

- JDK 21
- Maven 3.9+（使用 Maven 构建时需要）

## 快速开始

在仓库根目录执行：

```powershell
mvn compile
java -cp target/classes learning.functional.Main
```

也可以直接通过 Java 源文件启动模式运行，不需要 Maven：

```powershell
java "-Dfile.encoding=UTF-8" src/main/java/learning/functional/Main.java
```

部分预期输出：

```text
isEven(4) = true
squareThenAddOne(4) = 17
evenSquares = [4, 16, 36]
total = 56
```

## 学习顺序

| 阶段 | 主题 | 练习 |
| --- | --- | --- |
| 1 | Lambda、变量捕获、effectively final | 把匿名类改写为 Lambda，解释变量捕获的限制 |
| 2 | Function、Predicate、Consumer、Supplier | 分别编写转换、校验、打印、延迟创建的例子 |
| 3 | 方法引用、函数组合 | 比较 andThen 与 compose 的执行顺序 |
| 4 | Stream 的惰性求值、中间操作和终止操作 | 用 filter、map、flatMap、reduce 处理集合 |
| 5 | Collectors 分组、分区、汇总 | 按商品类别分组并计算每类总价 |
| 6 | Optional | 处理 null 和空白名称，比较 orElse 与 orElseGet |
| 7 | 纯函数、不可变数据、副作用 | 用 record 表示商品，写不修改输入数据的转换函数 |
| 8 | 综合练习 | 用 Stream 实现订单筛选、分类统计和报表生成 |

## 入门练习

打开 `src/main/java/learning/functional/Main.java`，尝试：

1. 筛选奇数并求平方和，输入 `[1, 2, 3, 4, 5, 6]` 时结果应为 `35`。
2. 把 `square.andThen(addOne)` 改成 `square.compose(addOne)`，说明输入 `4` 为什么得到 `25`。
3. 给单词列表增加重复项，再用 `distinct()` 去重。
4. 分别用 `null`、`""`、`"   "`、`"  Java  "` 调用 `normalizeName`，观察结果。
5. 使用 `flatMap` 把 `List<List<Integer>>` 展平成一个列表。

注意：Stream 只能消费一次；优先使用无副作用的转换函数；调用 `parallel()` 前先分析共享状态和实际收益。

## 学习记录

建议每完成一项练习就提交一次：

```powershell
git add .
git commit -m "learn: practice stream filtering"
git push
```
