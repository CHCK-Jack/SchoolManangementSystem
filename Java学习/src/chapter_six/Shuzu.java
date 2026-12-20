package chapter_six;

import java.util.Arrays;

public class Shuzu {

	public static void Shuzu(String[] arg) {
		//一维数组声明
		int[] intArray;
		//初始化
		//静态初始化
		double[] doubleArray = {1.1,1.2,6.66};
		int year[]= {2020,2021,2022,2023};
		//动态初始化（先不赋值，定容量）
		int[] salary;
		salary = new int[3];
		char[] c= new char[3];
		System.out.println(year[year.length-1]);
		//二维数组声明
		char[][]charArray;
		char charArray2[][];
		//二维数组的初始化
		//静态初始化
		int[][]intArray3= {{1,2},{3,5},{4,5,6}};
		//动态初始化
		int[][] intArray4= new int[3][4];//确定行和列
		int[][] intArray5= new int[3][];//先确定行，再确定列
		intArray5[0]=new int[2];intArray5[1]=new int[4];intArray5[2]=new int[6];//每行单独定列数
		intArray5[0][0] =0;
		System.out.println(intArray3[1][0]);
		//数组常用工具,导入Array工具
		int[] intArray6= {1,2,3};int[] intArray7= {1,2,3,4};
		//equals(a1[],a2[])返回boolean类型 如果两个数组的长度且值都一样则返回true 否则返回false
		System.out.print(Arrays.equals(intArray6, intArray7));
		//fill(a[],val)为数组赋值元素，都赋值成val
		Arrays.fill(intArray6,100);
		System.out.println(intArray6[intArray6.length-1]);
		//void fill(a[],fromIndex,toInex,val)数组从。。。到。。赋值为val 包头不包尾
		Arrays.fill(intArray7, 0,2,500);
		System.out.println(intArray7[intArray7.length-1]+"	");
		int[] intArray8= {5,4,3,2,6,8,9,1,7};
		Arrays.sort(intArray8);
		int j =0 ;
		while (j<intArray8.length) {
			System.out.print(intArray8[j]);
			j++;
		}
		System.out.println();
		
		int[] intArray9= {5,4,3,2,6,8,9,1,7};
		Arrays.sort(intArray9,2,7);
		for(int i= 0;i<intArray9.length;i++)
			System.out.print(intArray9[i]);
		System.out.println(intArray3);
		
		System.out.println(Arrays.toString(intArray8));
		
	}

}
