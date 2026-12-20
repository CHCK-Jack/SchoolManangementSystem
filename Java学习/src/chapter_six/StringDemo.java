package chapter_six;

public class StringDemo {

	public static void main(String[] args) {
		
		String s= "hello";
		String str1,str2;
		str1 = "123";
		str2 = "456";
		String s1 = new String("helo");
		String s2 = new String(s1);
		
		char[] c = {'a','b','c','d','e'};
		String c1 = new String(c);
		String c2 = new String(c,2,3);
		//字符串长度
		System.out.println(s.length());
		//字符串拼接
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		//字符串的比较 返回布尔类型
		//s1 s2引用地址不一样
		//==比较的是引用地址
		System.out.println(s1.equals(s2));
		System.out.println(s1==s2);
		//compare to比的是下标第一个不等字符的差值
		String b = new String("abcde");
		b.compareTo("boy");  //返回-1
		b.compareTo("aba");		//返回2
		b.compareTo("abcde");	//返回0
		//根据字符串查找
		String sindex = new String("I am a good student");
		System.out.println(sindex.indexOf("a"));
		System.out.println(sindex.lastIndexOf("a"));
		System.out.println(sindex.charAt(7));
		//字符串的截取
		String china = "I love China";
		String d1 = china.substring(2,5);
		String d2 = china.substring(2);
		System.out.println(d1);
		System.out.println(d2);
		//字符串的替换
		String e = "the cat on the tree is small";
		String f = e.replaceFirst("the", "that");
		String g = e.replace("the", "that");
		String h = e.replaceAll("the", "that");
		System.out.println(f+","+g+","+h);
		//字符串大小写转换
		String i = new String("Hello,李莹");
		System.out.println(i.toLowerCase());
		System.out.println(i.toUpperCase());
		//去除字符串的首尾空格
		String j = "I am a student";
		String temp= j.trim();
		System.out.println(temp);
		//判断字符串的内容
		String k="华为手机";
		k.startsWith("华为");		//T
		k.endsWith("电视");		//F
		k.contains("手机");		//T
		//字符串的分割
		String sp = "abc*def$hij-klm";
		String[] sparr = sp.split("\\*|\\$|\\-");
		for(int z =0;z<sparr.length;z++)
			System.out.println(sparr[z]);
		//获取字符数组
		String sc = "更上一层楼";
		char[] scarr = sc.toCharArray();
		for(int z =0;z<scarr.length;z++)
			System.out.println(scarr[z]);
		//格式化字符串    %%百分比类型	%e指数类型	%x	%d	%c	%s
		String sf = String.format("%d月%s", 4,"春风似剪刀");
		System.out.println(sf);
		//StringBuffer类
		//String一旦初始化，它的值和所分配内存就不能改变了
		StringBuffer sb1 = new StringBuffer();
		StringBuffer sb2 = new StringBuffer(30);
		StringBuffer sb3 = new StringBuffer("Hello");
		
		StringBuffer sbf = new StringBuffer();
		sbf.append(" 1 2 3");
		sbf.append("4 5 6");
		sbf.insert(11, 789);
		sbf.delete(11, 15);
		
		
		
		
		
		
		
		
	}

}
