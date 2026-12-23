package learning.functional;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Java 21 函数式编程入门：运行后尝试完成 README 中的练习。 */
public class Main {

    public static void main(String[] args) {
        // 1. Lambda 与函数式接口：把行为存入变量，也能作为参数传递。
        Predicate<Integer> isEven = number -> number % 2 == 0;
        Function<Integer, Integer> square = number -> number * number;
        System.out.println("isEven(4) = " + isEven.test(4));

        // 2. 函数组合：andThen 先执行自身，再执行参数函数。
        Function<Integer, Integer> addOne = number -> number + 1;
        Function<Integer, Integer> squareThenAddOne = square.andThen(addOne);
        System.out.println("squareThenAddOne(4) = " + squareThenAddOne.apply(4));

        // 3. Stream：声明筛选和转换规则，不修改原始列表。
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> evenSquares = numbers.stream()
                .filter(isEven)
                .map(square)
                .toList();
        int total = evenSquares.stream().reduce(0, Integer::sum);
        System.out.println("evenSquares = " + evenSquares);
        System.out.println("total = " + total);

        // 4. 方法引用与 Collector：按首字母分组。
        var wordsByInitial = List.of("apple", "banana", "avocado").stream()
                .map(String::toUpperCase)
                .collect(Collectors.groupingBy(word -> word.charAt(0)));
        System.out.println("wordsByInitial = " + wordsByInitial);

        // 5. Optional：显式表达可能缺失的返回值，并指定默认值。
        System.out.println("name = " + normalizeName("  Java  ").orElse("Guest"));
        System.out.println("missingName = " + normalizeName(null).orElse("Guest"));
    }

    /** 纯函数：结果只依赖输入，不修改外部状态。 */
    static Optional<String> normalizeName(String rawName) {
        return Optional.ofNullable(rawName)
                .map(String::strip)
                .filter(Predicate.not(String::isEmpty));
    }
}
