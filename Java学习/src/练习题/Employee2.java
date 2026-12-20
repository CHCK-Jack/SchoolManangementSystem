package 练习题;
import java.util.ArrayList;

public class Employee2 {
	public static void main(String[] args) {
		ArrayList<String> nametime = new ArrayList<String>();
		nametime.add("张三9：00");
		nametime.add("李四10：00");
		
		for(int i =0;i<nametime.size();i++) {
			String info = nametime.get(i);
			System.out.println(info);
		}

	}

}
