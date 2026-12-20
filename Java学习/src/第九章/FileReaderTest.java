package 第九章;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.util.Scanner;
public class FileReaderTest {

	public static void writeInfor() {
		try {
			FileWriter fr = new FileWriter("employee.txt",true);
			System.out.println("请输入员工信息:");
			System.out.print("姓名:");
			String name = new Scanner(System.in).nextLine();
			System.out.print("电话:");
			String phone = new Scanner(System.in).nextLine();
			fr.write(name+" "+phone+"\r\n");
			fr.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
		
	
	public static void readInfor() {
		try {
			FileReader fr = new FileReader("employee.txt");
			BufferedReader br = new BufferedReader(fr,1024);
			char[] chars = new char[1024];
			int len = br.read(chars);
			String str = new String(chars,0,len);
			System.out.println(str);
			System.out.print(str);
			br.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
		
		
		
		
		
	public static void main(String[] args) {
			writeInfor();
			readInfor();
	}

	

}
