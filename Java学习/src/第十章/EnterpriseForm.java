package 第十章;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.FileWriter;
import java.awt.event.*;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.io.IOException;

public class EnterpriseForm extends JFrame{
	private JTextField tfName; //企业名称
	private JTextField tfCapital;	//注册资金 整数
	private JTextField tfStaff;		//员工数量 整数
	private JComboBox<String> cbIndustry; 	//行业下拉框
	private JTextField tfTurnover; //年营业额 浮点数
	private JTextField tfProfitRate; //利润率 浮点数
	private JButton btnSubmit;
	private JButton btnCancel;
	private JButton btnExit;
	
	public EnterpriseForm() {
		setTitle("个人信息调查窗口");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(500,400);
		setLocationRelativeTo(null);
		
		//主面板 网格布局 7行2列 间距6
		JPanel mainPanel = new JPanel(new GridLayout(7,2,6,6));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
		
		//企业名称
		mainPanel.add(new JLabel("企业名称"));
		tfName = new JTextField();
		mainPanel.add(tfName);
		
		mainPanel.add(new JLabel("注册资金（整数）"));
		tfCapital = new JTextField();
		mainPanel.add(tfCapital);
		
		mainPanel.add(new JLabel("员工人数（整数）"));
		tfStaff = new JTextField();
		mainPanel.add(tfStaff);
		
		mainPanel.add(new JLabel("年营业额"));
		tfTurnover = new JTextField();
		mainPanel.add(tfTurnover);
		
		mainPanel.add(new JLabel("利润率"));
		tfProfitRate = new JTextField();
		mainPanel.add(tfProfitRate);
		
		mainPanel.add(new JLabel("行业类型"));
		String[]  Industry = {"1","2","3","4"};
		cbIndustry = new JComboBox<>(Industry);
		mainPanel.add(cbIndustry);
		
		//三个按钮
		btnSubmit = new JButton("提交");
		btnCancel = new JButton("取消");
		btnExit = new JButton("退出");
		//定义一个按钮面板	流布局
		JPanel btnPanel = new JPanel(new FlowLayout());
		//把三个按钮放进按钮面板里面
		btnPanel.add(btnSubmit);
		btnPanel.add(btnCancel);
		btnPanel.add(btnExit);
		
		mainPanel.add(new JLabel());
		//把按钮面板放进主面板里
		mainPanel.add(btnPanel);
		//把主面板放进窗口中
		add(mainPanel);
		
		//提交按钮事件
		btnSubmit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				submitData();
			}
		});
		//取消按钮事件
		btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				clearAll();
			}
		});
		//退出按钮事件
		btnExit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
	}
	
	//提交信息
	private void submitData() {
		//获取所有输入的输入
		String name = tfName.getText().trim();
		String capitalStr = tfCapital.getText().trim();
		String staffStr= tfStaff.getText().trim();
		String turnoverStr = tfTurnover.getText().trim();
		String profitRateStr= tfProfitRate.getText().trim();
		String industry = (String) cbIndustry.getSelectedItem();
		
		//校验非空
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "所有项目不能为空！", "输入错误", JOptionPane.ERROR_MESSAGE);
			return;
		}
		//校验注册资金【整数】
		int capital;
		try {
			capital = Integer.parseInt(capitalStr);
		}catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "注册资金必须是整数！","输入错误",JOptionPane.ERROR_MESSAGE);
			return;
		}
		int staff;
		try {
			staff = Integer.parseInt(staffStr);
		}catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "人数必须是整数！","输入错误",JOptionPane.ERROR_MESSAGE);
			return;
		}
		double turnover;
		try {
			turnover = Double.parseDouble(turnoverStr);
		}catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "年营业额必须是小数！","输入错误",JOptionPane.ERROR_MESSAGE);
			return;
		}
		double profitRate;
		try {
			profitRate = Double.parseDouble(profitRateStr);
		}catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "利润必须是小数！","输入错误",JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		//写入文件
		String content = "=====企业信息=====\n"+
				"企业名称："+name+"\n"+
				"注册资金"+capital+"\n"+
				"员工数量"+staff+"\n"+
				"从事行业"+industry+"\n"+
				"年营业额"+turnover+"\n"+
				"利润率"+profitRate+"\n\n";
		try(FileWriter fw = new FileWriter("enterprise.txt",true)){
			fw.write(content);
			fw.flush();
			JOptionPane.showMessageDialog(this, "信息保存成功");
		}catch (IOException ex) {
			JOptionPane.showMessageDialog(this,
					"信息保存失败","错误",JOptionPane.ERROR_MESSAGE);
		}
		//取消按钮功能
	}
	
	
	
	
	
	private void clearAll() {
		tfName.setText("");
		tfCapital.setText("");
		tfStaff.setText("");
		tfTurnover.setText("");
		tfProfitRate.setText("");
		cbIndustry.setSelectedIndex(0);
		
	}
	
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		new EnterpriseForm().setVisible(true);
	}
				
	
}


























