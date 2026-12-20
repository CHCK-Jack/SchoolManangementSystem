package 第九章;

import java.io.File;

public class FileOperation {

	public static void main(String[] args) {
		File dir = new File("testDir");
		
		File[] file = new File[] {
				new File("testDir/test1.txt"),
				new File("testDir/test2.txt"),
				new File("testDir/test3.txt")
		};
		if(!dir.exists()) {
			dir.mkdir();
			System.out.println("目录已创建："+dir.getAbsolutePath());
		}
		for(File f:file) {
			if(!f.exists()) {
				try {
					f.createNewFile();
					System.out.println("文件已创建："+f.getAbsolutePath());
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		File firstfile = file[0];
		File newfile = new File(dir, "newtest1.txt");
		if (firstfile.renameTo(newfile)) {
			System.out.println("文件已重命名："+newfile.getAbsolutePath());
		}
		System.out.println("=======当前目录下的所有文件名===========");
		for(File f:file) {
			System.out.println(f.getName());
		}
		for(File f:file) {
			if(f.exists()) {
				f.delete();
			}
		}
		newfile.delete();
		System.out.println("==============删除目录下的所有文件名=========");
		for(File f:file) {
			if(f.exists()) {
				System.out.println(f.getName());
			}
		}
	}

}
