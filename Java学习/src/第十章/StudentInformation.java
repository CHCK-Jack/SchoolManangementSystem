package 第十章;
import javax.swing.*;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class StudentInformation extends JFrame implements ActionListener {
	private JTextField tfId,tfName;
	private JRadioButton rbMale,rbFemale;
	private JComboBox<String> cbYear;
	private JTable table;
	private DefaultTableModel tableModel;
	private JButton btnAdd, btnDel, btnExit;
	
	public StudentInformation() {
		setTitle("学生管理系统");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(500,400);
		setLocationRelativeTo(null);
		setLayout(new GridLayout(2,1));
		
		//上方面板
		JPanel panelInput = new JPanel(new GridLayout(5,2));
		panelInput.add(new JLabel("学号"));
		tfId = new JTextField();
		panelInput.add(tfId);
		
		panelInput.add(new JLabel("姓名"));
		tfName = new JTextField();
		panelInput.add(tfName);
		
		panelInput.add(new JLabel("性别"));
		JPanel panelGender = new JPanel();
		rbMale = new JRadioButton("男", true);
		rbFemale = new JRadioButton("女");
		ButtonGroup groupGender = new ButtonGroup();
		groupGender.add(rbMale);
		groupGender.add(rbFemale);
		panelGender.add(rbMale);
		panelGender.add(rbFemale);
		panelInput.add(panelGender);
		
		panelInput.add(new JLabel("出生年月"));
		String[]  years = {"1990"};
		cbYear = new JComboBox<>(years);
		panelInput.add(cbYear);
		
		panelInput.add(new JLabel(""));
		JPanel panelbtn = new JPanel();
		btnAdd = new JButton("添加");
		btnDel = new JButton("删除");
		btnExit = new JButton("退出");		

		btnAdd.addActionListener(this);
		btnDel.addActionListener(this);
		btnExit.addActionListener(this);
		panelbtn.add(btnAdd);
		panelbtn.add(btnDel);
		panelbtn.add(btnExit);
		panelInput.add(panelbtn);
		
		String[] columnNames = {"学号","姓名","性别","出生年月"};
		tableModel = new DefaultTableModel(columnNames, 0);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		
		add(panelInput);
		add(scrollPane);
	}
	
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == btnAdd) {
			String id = tfId.getText().trim();
			String name = tfName.getText().trim();
			String gender = rbMale.isSelected()?"男":"女";
			String year  = (String) cbYear.getSelectedItem();
			
			if(id.isEmpty() || name.isEmpty()) {
				JOptionPane.showMessageDialog(this, "学号和姓名不能为空！");
				return;
			}
			Object[] row = {id,name,gender,year};
			tableModel.addRow(row);
			//添加完整清空输入框
			tfId.setText("");
			tfName.setText("");
		}else if (e.getSource() == btnDel) {
			int selectedRow = table.getSelectedRow();
			if(selectedRow >= 0) {
				tableModel.removeRow(selectedRow);
			}else {
				JOptionPane.showMessageDialog(this,"请先选中要删除的才行！");
			}
		}else if(e.getSource() == btnExit) {
			System.exit(0);
		}
	}
	
	public static void main(String[] args) {
		new StudentInformation().setVisible(true);
	}
	
	}
	

