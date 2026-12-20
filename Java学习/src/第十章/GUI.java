package 第十章;
import java.awt.*;

public class GUI {

	public static void main(String[] args) {
		Frame frame = new Frame("测试");
		frame.setVisible(true);
		frame.setSize(400,300);
		frame.setLayout(null);
		Panel pan = new Panel();
		pan.setBackground(Color.YELLOW);
		pan.setBounds(50,50,200,100);
		frame.add(pan);
		//Label 为标签
		//1.String getText():获取此标签的文本
		//2.void setText(String text):将此标签的文本设置为text
		Label l1= new Label("It's label");
		l1.setBounds(20,200,200,100);
		frame.add(l1);
		Button b1 = new Button("click me");
		b1.setBounds(20,300,80,25);
		b1.setBackground(Color.blue);
		frame.add(b1);
		//Checkbox
		//Checkbox(String label,boolean state,CheckboxGroup group)
		//CheckboxGroup group 放在一个组别下面
		//void setCheckboxGroup(CheckboxGroup g):设置此复选框的组名
		Checkbox cb1 = new Checkbox("relax");
		cb1.setBounds(20,650,100,25);
		frame.add(cb1);
		Checkbox cb2 = new Checkbox("study",true);
		cb2.setBounds(130,650,100,25);
		frame.add(cb2);
		Checkbox cb3 = new Checkbox("exercise",false);
		cb3.setBounds(240,650,100,25);
		frame.add(cb3);
		//放在一个组别下面成为单选框
		CheckboxGroup cbg1 = new CheckboxGroup();
		cb1.setCheckboxGroup(cbg1);
		cb2.setCheckboxGroup(cbg1);
		cb3.setCheckboxGroup(cbg1);
		
		TextField t1 = new TextField("This is a text field.",30);
		t1.setEchoChar('*');
		t1.setEditable(false);
		t1.setBounds(20,350,200,25);
		frame.add(t1);
		
		TextArea A1= new TextArea("It's textArea",5,30, TextArea.SCROLLBARS_BOTH);
		A1.setBounds(20,400,200,200);
		frame.add(A1);
		
		Choice c1 = new Choice();
		c1.add("Game");
		c1.add("Sport");
		c1.add("Music");
		c1.setBounds(20, 700, 100, 25);
		frame.add(c1);
		
		List ls1 = new List(5,true);
		ls1.add("Game");
		ls1.add("Sport");
		ls1.add("Music");
		ls1.setBounds(20, 750, 100, 100);
		frame.add(ls1);
	}

}
