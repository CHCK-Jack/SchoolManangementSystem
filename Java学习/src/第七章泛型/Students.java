package 第七章泛型;

import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class Students {

	public static void main(String[] args) {
		TreeSet<Double>studentSet = new TreeSet<>();
		studentSet.add(60.3);
		studentSet.add(90.8);
		studentSet.add(50.0);
		studentSet.add(40.4);
		studentSet.add(80.1);
		Iterator<Double>iterator=studentSet.iterator();
		while (iterator.hasNext()) {
			Double score = iterator.next();
			System.out.println(score);
		}
		System.out.println("低于60.0分数："+ studentSet.headSet(60.0));
		System.out.println("高于90.0分数："+ studentSet.tailSet(90.0));
	}

}
