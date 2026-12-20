package 第九章;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class EvenNumber {
	public static void main(String[] args) {
		String currentDir = System.getProperty("user.dir");
		System.out.println("当前工作目录："+currentDir);
		try {
				
			FileOutputStream fos = new FileOutputStream("C:\\db/OddNumber.txt");
			BufferedOutputStream bos = new BufferedOutputStream(fos);
			for (int i = 0; i<100;i++) {
				if(i%2 != 0) {
					String str = i + ",";
					byte[] bytes = str.getBytes();
					bos.write(bytes);
					
				}
			}
			bos.close();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
