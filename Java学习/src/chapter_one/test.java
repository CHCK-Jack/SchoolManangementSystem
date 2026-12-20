package chapter_one;
import java.util.Scanner;
public class test {
	public static void main(String[] arg) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("请输入一个半径");
		double r = scanner.nextDouble();
		//scanner.nextLine();
		//System.out.print("请输入一个字符串");
		//String str = scanner.nextLine();
		//scanner.close();
		//System.out.println(num+str);

		double v = 4/3*3.14*r;
		System.out.println(v);
		
	}


}
