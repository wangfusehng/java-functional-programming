package learning.functional.function_obj;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

public class DelayExecute {
    private static final Logger log = LogManager.getLogger(DelayExecute.class);

    public static void main(String[] args) {
        Configurator.setLevel(log.getName(), Level.INFO);

        // DEBUG 关闭：日志不输出，但方法参数会先求值，仍然查询数据库、耗时 1 秒。
//        log.info("INFO 级别：直接传入查询结果");
//        log.debug("查询结果：{}", queryDatabase());
//
        // DEBUG 关闭：传入函数对象，Log4j2 不调用它，跳过耗时操作。
        log.info("INFO 级别：传入函数对象");
        log.debug("查询结果：{}", () -> queryDatabase());
//
//        // DEBUG 开启：Log4j2 才调用函数对象，执行查询。
//        Configurator.setLevel(log.getName(), Level.DEBUG);
//        log.info("DEBUG 级别：传入函数对象");
//        log.debug("查询结果：{}", () -> queryDatabase());
    }

    private static String queryDatabase() {
        System.out.println("正在查询数据库，模拟耗时 1 秒……");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("查询被中断", e);
        }
        return "Alice";
    }
}
