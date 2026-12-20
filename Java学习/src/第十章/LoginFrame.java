package µÚÊ®ÕÂ;

import java.awt.Button;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LoginFrame {

	public static void main(String[] args) {
		Frame frame = new Frame("login");
		frame.setVisible(true);
		frame.setSize(400,300);
		frame.setLayout(null);
		
		Label l1 = new Label("username:");
		l1.setBounds(20,50,80,25);
		frame.add(l1);
		TextField t1 = new TextField(20);
		t1.setBounds(100,50,200,25);
		frame.add(t1);
		Label l2 = new Label("password:");
		l2.setBounds(20,90,80,25);
		frame.add(l2);
		TextField t2 = new TextField(20);
		t2.setBounds(100,90,200,25);
		t2.setEchoChar('*');
		frame.add(t2);
		Button b1 = new Button("login");
		b1.setBounds(80,140,100,30);
		frame.add(b1);
		
		b1.addActionListener(e-> {
			String username = t1.getText();
			String password = t2.getText();
			System.out.println("username:"+ username);
			System.out.print("passworld:" + password);
		});
		
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
			
	}

}
