package 第九章;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;

public class FileStreamTest {

	public static void main(String[] args) {
		String currentDir = System.getProperty("user.dir");
		System.out.println("当前工作目录："+currentDir);
		try {
				
			FileOutputStream fos = new FileOutputStream("C:\\Users\\34171/Desktop\\Eclipse\\Eclipse\\Java学习\\Java学习\\FileStreamTest.txt");
			BufferedOutputStream bos = new BufferedOutputStream(fos);
			String str = "Jack,hello,world!";
			byte[] bytes = str.getBytes();
			bos.write(bytes);
			bos.close();
			
			FileInputStream fis = new FileInputStream("FileStreamTest.txt");
			BufferedInputStream bis = new BufferedInputStream(fis);
			byte[] bytes1 = new byte[1024];
			int len = bis.read(bytes1);
			String str1 = new String(bytes1, 0, len);
			System.out.println(str1);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
