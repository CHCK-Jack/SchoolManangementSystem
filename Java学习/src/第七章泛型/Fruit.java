package 第七章泛型;
import java.util.HashSet;
import java.util.Iterator;
public class Fruit {

	public static void main(String[] args) {
		
		HashSet<String>fruitset = new HashSet<>();
		
		fruitset.add("apple");
		fruitset.add("banana");
		System.out.println("水果种类");
		Iterator<String>iterator=fruitset.iterator();
		while (iterator.hasNext()) {
			String fruit = iterator.next();
			System.out.println(fruit);
		}
	}

}
