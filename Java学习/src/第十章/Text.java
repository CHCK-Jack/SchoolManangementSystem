package 第十章;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
//类定义 继承 JFrame窗口类 实现ActionListener事件监听器
public class Text extends JFrame implements ActionListener {
	private JTextArea textArea;
	private JMenuBar menuBar;
	private JMenu menuFile;
	private JMenuItem itemNew,itemOpen,itemClose,itemSave,itemExit;
	private JFileChooser fileChooser;
	private File currentFile;
	private JMenu menuEdit;
	private JMenuItem itemCopy,itemCut,itemPaste;
	
	public Text() {
		setTitle("简易文本编辑器");
		setSize(700,450);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null); //窗口居中
		
		//创建菜单栏
		menuBar = new JMenuBar();
		menuFile = new JMenu("文件");
		itemNew = new JMenuItem("新建文件");
		itemOpen = new JMenuItem("打开文件");
		itemClose= new JMenuItem("关闭文件");
		itemSave= new JMenuItem("保存文件");
		itemExit= new JMenuItem("退出");
		menuEdit  = new JMenu("编辑");
		itemCopy = new JMenuItem("复制");
		itemCut = new JMenuItem("剪切");
		itemPaste = new JMenuItem("黏贴");
				
		//将菜单
		menuFile.add(itemNew);
		menuFile.add(itemOpen);
		menuFile.add(itemClose);
		menuFile.add(itemSave);
		menuEdit.add(itemCopy);
		menuEdit.add(itemCut);
		menuEdit.add(itemPaste);
		menuFile.addSeparator();//分割
		menuFile.add(itemExit);
		//
		menuBar.add(menuFile);
		menuBar.add(menuEdit);
		
		setJMenuBar(menuBar);
		
		textArea = new JTextArea();
		textArea.setLineWrap(true);
		JScrollPane scrollPane = new JScrollPane(textArea);
		add(scrollPane, BorderLayout.CENTER);
		
		fileChooser = new JFileChooser();
		
		itemNew.addActionListener(this);
		itemOpen.addActionListener(this);
		itemClose.addActionListener(this);
		itemSave.addActionListener(this);
		itemExit.addActionListener(this);
		itemCopy.addActionListener(this);
		itemCut.addActionListener(this);
		itemPaste.addActionListener(this);
	}
	//事件处理方法
	//重写事件处理方法： 点击菜单时自动执行这个方法
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == itemNew) { 
			textArea.setText("");//新建文件 清空文本
			currentFile = null; //未绑定任何文件
		}else if (e.getSource()== itemOpen) {
			int result = fileChooser.showOpenDialog(this);
			if (result == JFileChooser.APPROVE_OPTION) {	//判断用户是否点击对话框的【打开】按钮
				currentFile = fileChooser.getSelectedFile();	//获取选中的文件
				//语法要求 要么try-catch		要么方法声明throws抛出	必须二选一
				try(FileReader reader = new FileReader(currentFile)){	//文件读写操作会抛出受检异常
					textArea.read(reader, null);	//读取当前的文件 载入文本
				}catch (IOException ex) {
					JOptionPane.showMessageDialog(this,"打开失败");
				}
			}
		}else if (e.getSource()== itemClose) {
			textArea.setText("");
			currentFile = null;
		}else if (e.getSource()== itemSave) {
			if(currentFile == null) {
				int result = fileChooser.showSaveDialog(this);
				if(result ==JFileChooser.APPROVE_OPTION)
					currentFile = fileChooser.getSelectedFile();
				else
					return;
			}
			try(FileWriter writer = new FileWriter(currentFile)){
				textArea.write(writer);		//
				JOptionPane.showMessageDialog(this, "保存成功");
			} catch (IOException ex) {
				JOptionPane.showMessageDialog(this, "保存失败");
				ex.printStackTrace();
			}
			
		}else if (e.getSource()== itemExit) {
			System.exit(0);	//退出程序
		}else if(e.getSource()== itemCopy) {
			textArea.copy();
		}else if(e.getSource()== itemCut) {
			textArea.cut();
		}else if(e.getSource()== itemPaste) {
			textArea.paste();
		}
			
	}
	
	public static void main(String[] args) {
		//lambda表达式 线程启动
		/**
		 * SwingUtilities.invokeLator(()->
		 * 		new	SimpleTextEditor().setVisible(true)
		 * );
		 */
		Text editor = new Text();
		editor.setVisible(true);
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}		