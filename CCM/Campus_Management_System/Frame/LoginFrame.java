package Frame;
import Util.Conn;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * ClassName: LoginFrame
 * Package: Campus_Management_System.Frame
 *
 * @Author Lucy淳
 * @Create 2026/12/13 10:12
 */

public class LoginFrame extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPwd;
    private JLabel lblMsg;


    // 窗口构造函数
    public LoginFrame() {
        setTitle("校园管理系统 - 登录");
        setSize(480, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // 核心：取消布局管理器，绝对定位
        JPanel panel = new JPanel();
        panel.setLayout(null);    //  绝对布局  能出现到指定位置，但是无法适配窗口
        panel.setBounds(0,0,480,340);

        // 标题
        JLabel title = new JLabel("校园管理系统");
        title.setFont(new Font("微软雅黑", Font.BOLD, 26));
        title.setBounds(140, 30, 200, 40);
        panel.add(title);

        // 用户名标签 + 输入框
        JLabel labelUser = new JLabel("用户名：");
        labelUser.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        labelUser.setBounds(100, 100, 80, 30);
        panel.add(labelUser);

        txtUser = new JTextField();
        txtUser.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        // setBounds(x, y, 宽度, 高度) 这里你随便改
        txtUser.setBounds(180, 100, 200, 36);
        txtUser.setMargin(new Insets(6,8,6,8));
        panel.add(txtUser);

        // 密码标签 + 输入框
        JLabel labelPwd = new JLabel("密　码：");
        labelPwd.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        labelPwd.setBounds(100, 160, 80, 30);
        panel.add(labelPwd);

        txtPwd = new JPasswordField();
        txtPwd.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        txtPwd.setBounds(180, 160, 200, 36);
        txtPwd.setMargin(new Insets(6,8,6,8));
        panel.add(txtPwd);

        // 提示文字
        lblMsg = new JLabel(" ");
        lblMsg.setForeground(Color.RED);
        lblMsg.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        lblMsg.setBounds(100, 210, 280, 25);
        panel.add(lblMsg);

        // 登录按钮
        JButton btnLogin = new JButton("登 录");
        btnLogin.setFont(new Font("微软雅黑", Font.BOLD, 17));
        btnLogin.setBounds(170, 250, 140, 40);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(e -> loginCheck());
    }




    //  登录检查函数
    private void loginCheck() {
        String username = txtUser.getText().trim();
        String password = new String(txtPwd.getPassword()).trim();
        if (username.isEmpty() || password.isEmpty()) {
            lblMsg.setText("用户名或密码不能为空！");
            return;
        }

        Connection conn = null;    // 链接数据库
        PreparedStatement pstmt = null;
        ResultSet rs = null;    // 返回结果
        // 查询语句，三个字段，找登录表，类型                   用户名和密码是否正确
        String sql = "SELECT type FROM login WHERE username=? AND password=?";
        try {
            conn = Conn.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                int type = rs.getInt("type");
                this.dispose();
                switch (type) {
                    case 1:
                        new StudentFrame(username).setVisible(true);
                        break;
                    case 2:
                        new TeacherFrame(username).setVisible(true);
                        break;
                    case 3:
                        new AdminFrame(username).setVisible(true);
                        break;
                    case 4:
                        JOptionPane.showMessageDialog(null, "职工页面你可以自行扩展");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "身份类型异常");
                }
            } else {
                lblMsg.setText("用户名或密码错误！");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            lblMsg.setText("数据库异常！");
        } finally {
            Conn.close(conn, pstmt, rs);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}



