package 练习题;

import java.util.LinkedList;

public class book {

	public book() {
		
	}

	public static void main(String[] args) {
		LinkedList<String> booklist = new LinkedList<>();
		booklist.add("《Java》");
		booklist.add("《C++》");
		booklist.add("《Python》");
		
		for(int i=0;i<booklist.size();i++) {
			String bookname = booklist.get(i);
			System.out.println("第"+(i+1)+"本书是："+bookname);
		}
		String firstname = booklist.getFirst();
		String lastname = booklist.getLast();
		for(int i=0;i<booklist.size();i++) {
			String bookname = booklist.get(i);
			System.out.println("第"+(i+1)+"本书是："+bookname);
		}
	}

}
