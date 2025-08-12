package drools;

/**
 * Triple 类表示一个三元组 (subject, predicate, object)，
 * 通常用于语义网络、规则引擎或知识图谱中存储关系数据。
 */
public class Triple {
    private String subject;   // 主体
    private String predicate; // 谓语
    private String object;    // 宾语

    /**
     * 构造方法，用于初始化 Triple 对象。
     *
     * @param subject   主体部分。
     * @param predicate 谓语部分。
     * @param object    宾语部分。
     */
    public Triple(String subject, String predicate, String object) {
        this.subject = subject;
        this.predicate = predicate;
        this.object = object;

        // 如果需要将 object 转换为浮点数，可解开以下注释。
        // this.ovalue = Float.parseFloat(object);
    }

    /**
     * 静态方法：将字符串转换为浮点数。
     * 如果字符串为空或格式不正确，则返回 -1。
     *
     * @param str 要转换的字符串。
     * @return 转换后的浮点数；如果转换失败，返回 -1。
     */
    public static float convert2float(String str) {
        float ovalue;

        // 检查字符串是否为空或长度为零。
        if (str == null || str.length() == 0) {
            return -1;
        }

        try {
            // 尝试将字符串解析为浮点数。
            ovalue = Float.parseFloat(str);
            return ovalue;
        } catch (NumberFormatException e) {
            // 如果解析失败，返回 -1。
            return -1;
        }
    }

    /**
     * 获取主体（subject）。
     *
     * @return 返回主体字符串。
     */
    public String getSubject() {
        return subject;
    }

    /**
     * 设置主体（subject）。
     *
     * @param subject 要设置的主体字符串。
     */
    public void setSubject(String subject) {
        this.subject = subject;
    }

    /**
     * 获取谓语（predicate）。
     *
     * @return 返回谓语字符串。
     */
    public String getPredicate() {
        return predicate;
    }

    /**
     * 设置谓语（predicate）。
     *
     * @param predicate 要设置的谓语字符串。
     */
    public void setPredicate(String predicate) {
        this.predicate = predicate;
    }

    /**
     * 获取宾语（object）。
     *
     * @return 返回宾语字符串。
     */
    public String getObject() {
        return object;
    }

    /**
     * 设置宾语（object）。
     *
     * @param object 要设置的宾语字符串。
     */
    public void setObject(String object) {
        this.object = object;
    }

    /**
     * 重写 toString 方法，返回三元组的字符串表示形式。
     *
     * @return 格式化为 "subject predicate object ."
     */
    @Override
    public String toString() {
        return subject + " " + predicate + " " + object + " .";
    }
}
