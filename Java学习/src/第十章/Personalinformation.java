package 第十章;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


// 个人信息调查窗口 纯Swing版本，兼容JDK21，无中文乱码
public class Personalinformation extends JFrame {
    // 文本框：姓名、年龄
    JTextField tfName, tfAge;

    // 性别单选
    JRadioButton rbMale, rbFemale;
    ButtonGroup genderGroup;

    // 籍贯下拉框
    JComboBox<String> cityCombo;

    // 爱好复选框（可多选）
    JCheckBox cbReading, cbProgramming, cbSwimming;

    // 喜欢的网站列表，允许多选
    JList<String> siteList;

    // 按钮
    JButton btnConfirm, btnCancel, btnExit;

    public Personalinformation() {
        setTitle("个人信息调查窗口");
        setSize(450, 400);
        setLayout(new GridLayout(7, 2, 8, 8));
        setLocation(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // swing推荐关闭方式，替代windowListener

        // 1.姓名
        add(new JLabel("姓名："));
        tfName = new JTextField();
        add(tfName);

        // 2.年龄
        add(new JLabel("年龄："));
        tfAge = new JTextField();
        add(tfAge);

        // 3.性别
        add(new JLabel("性别："));
        JPanel pGender = new JPanel();
        genderGroup = new ButtonGroup();
        rbMale = new JRadioButton("男", true);
        rbFemale = new JRadioButton("女", false);
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        pGender.add(rbMale);
        pGender.add(rbFemale);
        add(pGender);

        // 4.籍贯下拉框
        add(new JLabel("籍贯："));
        cityCombo = new JComboBox<>();
        cityCombo.addItem("北京");
        cityCombo.addItem("上海");
        cityCombo.addItem("广州");
        cityCombo.addItem("深圳");
        cityCombo.addItem("杭州");
        cityCombo.addItem("西安");
        add(cityCombo);

        // 5.爱好 复选框
        add(new JLabel("爱好："));
        JPanel pHobby = new JPanel();
        cbReading = new JCheckBox("阅读");
        cbProgramming = new JCheckBox("编程");
        cbSwimming = new JCheckBox("游泳");
        pHobby.add(cbReading);
        pHobby.add(cbProgramming);
        pHobby.add(cbSwimming);
        add(pHobby);

        // 6.喜欢的网站 JList，多选模式
        add(new JLabel("喜欢的网站："));
        String[] sites = {"百度", "淘宝", "京东", "谷歌"};
        siteList = new JList<>(sites);
        siteList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        siteList.setVisibleRowCount(4);
        add(new JScrollPane(siteList)); // JList必须套JScrollPane，否则滚动、显示异常

        // 7.按钮面板
        JPanel pButton = new JPanel();
        btnConfirm = new JButton("提交");
        btnCancel = new JButton("取消");
        btnExit = new JButton("退出");
        pButton.add(btnConfirm);
        pButton.add(btnCancel);
        pButton.add(btnExit);
        add(pButton);

        // 绑定监听器
        MyButtonListener listener = new MyButtonListener();
        btnConfirm.addActionListener(listener);
        btnCancel.addActionListener(listener);
        btnExit.addActionListener(listener);
    }

    class MyButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnConfirm) {
                printInfo();
            } else if (e.getSource() == btnCancel) {
                clearAll();
            } else if (e.getSource() == btnExit) {
                System.exit(0);
            }
        }
    }

    /**
     * 打印填写信息到控制台，逻辑和原AWT版本完全一致
     */
    public void printInfo() {
        System.out.println("=========填写的个人信息=========");
        System.out.println("姓名：" + tfName.getText());
        System.out.println("年龄：" + tfAge.getText());
        // 获取选中的性别
        String gender = rbMale.isSelected() ? rbMale.getText() : rbFemale.getText();
        System.out.println("性别：" + gender);
        System.out.println("籍贯：" + cityCombo.getSelectedItem());

        System.out.print("爱好：");
        if (cbReading.isSelected()) System.out.print(cbReading.getText() + " ");
        if (cbProgramming.isSelected()) System.out.print(cbProgramming.getText() + " ");
        if (cbSwimming.isSelected()) System.out.print(cbSwimming.getText() + " ");
        System.out.println();

        System.out.print("喜欢的网站：");
        java.util.List<String> selectedSite = siteList.getSelectedValuesList();
        for (String s : selectedSite) {
            System.out.print(s + " ");
        }
        System.out.println("\n====================================");
    }

    /**
     * 清空所有表单，恢复初始状态
     */
    public void clearAll() {
        tfName.setText("");
        tfAge.setText("");
        cityCombo.setSelectedIndex(0);
        rbMale.setSelected(true);

        cbReading.setSelected(false);
        cbProgramming.setSelected(false);
        cbSwimming.setSelected(false);

        siteList.clearSelection(); // swing一行清空全部选中，不用循环
    }

    public static void main(String[] args) {
        // Swing最佳实践：界面在事件调度线程启动
        SwingUtilities.invokeLater(() -> {
        	Personalinformation frame = new Personalinformation();
            frame.setVisible(true);
        });
    }
}












