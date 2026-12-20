package Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 测试类：只负责验证数据库能不能连、能不能查
 */
public class TestConn {

    // main 在这里的唯一作用：给 IDEA 一个"Run 的入口"
    public static void main(String[] args) {

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // 连接的事全交给 DBUtil，这里一行都不用写 URL 和密码
            conn = Conn.getConnection();
            System.out.println("【1】连接成功 ✅ " + conn);

            // 验证能查
            ps = conn.prepareStatement("select id, name, age from student");
            rs = ps.executeQuery();

            System.out.println("【2】查询成功 ✅ 数据如下：");
            while (rs.next()) {
                System.out.println("    " + rs.getInt("id")
                        + " | " + rs.getString("name")
                        + " | " + rs.getInt("age"));
            }

            System.out.println("🎉 JDBC 全链路验证通过");

        } catch (Exception e) {
            System.out.println("❌ 失败：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 统一关闭，顺序：结果集 → 语句 → 连接
            Conn.close(rs, ps, conn);
        }
    }
}


INSERT INTO login(username,type,password)VALUES ('stu01',1,'Stu123'),('tea01',1,'tea123'),('admir01',1,'admir123');
UPDATE login SET type=2 WHERE username='tea01';
UPDATE login SET type=3 WHERE username='admir01';







































