package drools;

import java.io.IOException;
import java.net.URISyntaxException;

/**
 * 主启动类，用于调用其他类的方法来执行程序逻辑。
 */
public class Start {
    /**
     * 主方法，程序入口。
     *
     * @param args 命令行参数。
     * @throws IOException           如果发生 I/O 异常。
     * @throws URISyntaxException    如果 URI 格式不正确。
     */
    public static void main(String[] args) throws IOException, URISyntaxException {
        try {
            // 创建 ReadExcel 对象并调用其 main 方法，读取 Excel 文件。
            ReadExcel readExcel = new ReadExcel();
            readExcel.main(args);

            // 创建 DroolsChargingPileFault 对象并调用其 main 方法，
            // 执行与充电桩故障相关的 Drools 规则引擎逻辑。
            DroolsChargingPileFault droolsChargingPileFault1 = new DroolsChargingPileFault();
            droolsChargingPileFault1.main(args);
        } catch (Exception e) {
            // 捕获所有异常并打印堆栈跟踪信息。
            e.printStackTrace();
        }
    }
}







