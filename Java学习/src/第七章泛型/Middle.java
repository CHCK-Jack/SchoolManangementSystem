package µÚÆßÕÂ·ºĞÍ;

import java.lang.reflect.Array;

public class Middle {
	public static <T> T middle(T[] array){
		if (array==null || array.length==0) {
			return null;
		}
	int midindex = array.length/2;
	return array[midindex];
	}
	
	public static void main(String[] args) {
		String[] s= {"abc","def","qwe"};
		Integer[] i = {1,2,3,4,5,6};
		System.out.println(middle(i));
		System.out.println(middle(s));
		
	}
	
	
}
