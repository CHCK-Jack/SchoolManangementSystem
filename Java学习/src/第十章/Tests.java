package 第十章;
import java.awt.*;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

public class Tests {
	public static void main(String[] args) {
		JFrame frame = new JFrame("鼠标事件案例");
		frame.setSize(400,300);
		frame.setLayout(new BorderLayout());
		JTextPane textArea = new JTextPane();
		JButton button = new JButton("click me");
		frame.add(textArea,BorderLayout.CENTER);
		frame.add(button,BorderLayout.SOUTH);
		
		textArea.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				String msg = "文本区点击：X="+e.getX()+"Y="+e.getY()+"\n";
				//设置红色字体
				StyledDocument doc = textArea.getStyledDocument();
				SimpleAttributeSet redAttr= new SimpleAttributeSet();
				StyleConstants.setForeground(redAttr, Color.red);
				try {
					doc.insertString(doc.getLength(), msg, redAttr);
				}catch (BadLocationException ex) {
					ex.printStackTrace();
				}
			}
		});
		button.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				String msg = "按钮点击：X="+e.getX()+"Y="+e.getY()+"\n";
				StyledDocument doc = textArea.getStyledDocument();
				SimpleAttributeSet redAttr= new SimpleAttributeSet();
				StyleConstants.setForeground(redAttr, Color.blue);
				try {
					doc.insertString(doc.getLength(), msg, redAttr);
				}catch (BadLocationException ex) {
					ex.printStackTrace();
					System.out.println();
				}
			}
		});
		
		frame.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				super.windowClosing(e);
			}
		});
		frame.setVisible(true);
		
	}
}
