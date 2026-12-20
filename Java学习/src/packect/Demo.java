package packect;
import packect.student;

public class Demo {
	public static void main(String[] args) {
		student s1 = new student("张三","上海", 18);
		System.out.println(s1.getAge());
		s1.setAge(19);
		System.out.println(s1.getAge());
	}
		

}