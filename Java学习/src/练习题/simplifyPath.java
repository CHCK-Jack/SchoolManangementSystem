package 练习题;

import java.util.*;

public class simplifyPath {

	public static String simplifyPath(String path) {
		//按照/分割
		String[] parts = path.split("/");
		Deque<String> stack = new ArrayDeque<>(); //集合形式  定义一个栈  一端操作，先进后出
		for(String s:parts) {
			if(s.isEmpty() ||s.equals(".")){
				continue;
			}
			if(s.equals("..")) {
				if(!stack.isEmpty()) {
					stack.pop();				
					}
			}else {
				stack.push(s);
			}
		}
		StringBuilder sb = new StringBuilder();
		while (!stack.isEmpty()) {
			sb.append("/").append(stack.pollLast());
		}
		return sb.length()==0 ? "/" : sb.toString();
	}
	public static void main(String args[]) {
		System.out.print(simplifyPath("/a/..//cc/b/./.../"));
	}
}
