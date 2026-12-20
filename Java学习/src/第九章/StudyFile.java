package ตฺพลีย;
import java.io.File;

public class StudyFile {

	public static void main(String[] args) {
		File file1= new File("D:/test.txt");
		File file2= new File("test.txt");
		File file3= new File("D:/source","test.txt");
		File folder1= new File("D:/source/");
		File file4= new File(folder1, "test.txt");
	}

}
