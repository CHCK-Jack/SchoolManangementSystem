package Frame;

import javax.swing.*;
import java.awt.*;

/**
 * ClassName: StudentFrame
 * Package: Campus_Management_System.Frame
 *
 * @Author Lucy淳
 * @Create 2026/12/13 10:15
 */

public class StudentFrame extends JFrame {
    public StudentFrame(String username) {
        setTitle("学生主页 - " + username);
        setSize(1050, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // ========== 顶部菜单栏 ==========
        JMenuBar menuBar = new JMenuBar();

        JMenu menuHome = new JMenu("首页");
        JMenuItem itemExit = new JMenuItem("退出登录");
        itemExit.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        menuHome.add(itemExit);

        JMenu menuInfo = new JMenu("信息");
        JMenuItem itemProfile = new JMenuItem("个人信息");
        JMenuItem itemTimetable = new JMenuItem("查看课表");
        menuInfo.add(itemProfile);
        menuInfo.add(itemTimetable);

        JMenu menuQuery = new JMenu("查询");
        JMenuItem itemScore = new JMenuItem("查询成绩");
        menuQuery.add(itemScore);

        JMenu menuSys = new JMenu("系统");
        JMenuItem itemAbout = new JMenuItem("关于系统");
        menuSys.add(itemAbout);

        menuBar.add(menuHome);
        menuBar.add(menuInfo);
        menuBar.add(menuQuery);
        menuBar.add(menuSys);
        setJMenuBar(menuBar);

        // ========== 主体面板：绝对定位 ==========
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 650, 450);

        JLabel welcome = new JLabel("欢迎，学生：" + username, SwingConstants.CENTER);
        welcome.setFont(new Font("微软雅黑", Font.BOLD, 20));
        welcome.setBounds(0, 20, 650, 40);
        panel.add(welcome);

        // 四个大功能按钮，你可以自由改 x,y,w,h
        JButton btnTimetable = new JButton("查看课表");
        btnTimetable.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        btnTimetable.setBounds(80, 90, 220, 130);
        panel.add(btnTimetable);

        JButton btnScore = new JButton("查询成绩");
        btnScore.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        btnScore.setBounds(350, 90, 220, 130);
        panel.add(btnScore);

        JButton btnProfile = new JButton("个人信息");
        btnProfile.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        btnProfile.setBounds(80, 250, 220, 130);
        panel.add(btnProfile);

        JButton btnLogout = new JButton("退出登录");
        btnLogout.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        btnLogout.setBounds(350, 250, 220, 130);
        panel.add(btnLogout);

        add(panel);
    }
}
