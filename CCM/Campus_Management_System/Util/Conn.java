package Util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conn {

    // ========== 1. 连接 ==========

    /** 驱动类名：MySQL 8.x 必须是 com.mysql.cj.jdbc.Driver（带 cj） */
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /**
     * 连接 URL，参数逐个说明：
     *   jdbc:mysql://   固定协议头
     *   localhost       主机，本机就写 localhost
     *   3306            端口，MySQL 默认
     *   school_db       数据库名 ← 改成你自己的库
     *   useSSL=false            本地不用 SSL 加密，避免证书报错
     *   useUnicode=true         启用 Unicode 编码
     *   characterEncoding=utf8  字符集 UTF-8，防中文变"???"
     *   serverTimezone          时区，防报时区错误
     *   allowPublicKeyRetrieval MySQL8 新密码插件需要，防公钥报错
     */
    private static final String URL =
            "jdbc:mysql://localhost:3306/campusmanagementsystem"
                    + "?useSSL=false"
                    + "&useUnicode=true"
                    + "&characterEncoding=utf8"
                    + "&serverTimezone=Asia/Shanghai"
                    + "&allowPublicKeyRetrieval=true";

    /** 数据库用户名 */
    private static final String USER = "root";

    /** 数据库密码 ← 改成你自己的 MySQL 密码 */
    private static final String PASSWORD = "Weng20080412";

    // ========== 2. 静态代码块：类第一次被使用时自动执行一次 ==========

    static {
        try {
            // 加载驱动，整个程序运行期间只需要加载一次
            // 放在 static 块里，就实现了"只加载一次"
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            // 走到这里说明 jar 包没挂进项目，后面必然全崩，所以要立刻报出来
            throw new RuntimeException("数据库驱动加载失败，请检查 mysql-connector-j 的 jar 是否已 Add as Library", e);
        }
    }

    // ========== 3. 核心方法：获取连接 ==========

    /**
     * 获取一个数据库连接
     *
     * @return Connection 连接对象
     * @throws SQLException 连不上时抛出，交给调用方处理
     */
    public static Connection getConnection() throws SQLException {
        // DriverManager 会根据 URL 找到对应驱动，建立 TCP 连接并完成登录握手
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ========== 4. 工具方法：统一关闭资源 ==========

    /**
     * 关闭资源，顺序无所谓，内部会逐个判断是否为空
     * 用可变参数，调用时可以传 1 个、2 个或 3 个
     * 例如：DBUtil.close(rs, ps, conn);
     */
    public static void close(AutoCloseable... resources) {
        for (AutoCloseable res : resources) {
            if (res != null) {              // 防止空指针
                try {
                    res.close();            // 关闭，释放数据库连接
                } catch (Exception ignored) {
                    // 关闭失败一般不致命，忽略即可
                }
            }
        }
    }
}
