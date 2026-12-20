package 第九章;
import java.util.Scanner;
import java.io.RandomAccessFile;

public class CopyFile {
	public static void main(String[] args) {
		System.out.println("请输入源文件路径：");
		Scanner scanner = new Scanner(System.in);
		String sourceFilePath = scanner.next();
		System.out.println("请输入目标文件路径：");
		String targetFilePath = scanner.next();
		try {
			RandomAccessFile sourceFile = new RandomAccessFile(sourceFilePath,"r");
			RandomAccessFile targetFile = new RandomAccessFile(targetFilePath,"rw");
			System.out.println("是否覆盖文件？(y/n)");
			String answer = scanner.next();
			if(answer.equals("y")) {
				while (sourceFile.getFilePointer() < sourceFile.length()) {
					char ch = (char) sourceFile.read();
					targetFile.write(ch);
				}
				System.out.println("文件复制成功！");
				sourceFile.close();
				targetFile.close();
			}
			else {
				System.out.println("取消复制！");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	} 


}
