package 练习题;

import java.util.List;
import java.util.ArrayList;

public class Yanghui {

	public static int[][] generate(int numRows) {
		//特殊情况
		if (numRows<=0) {
			return new int[0][0];
			
		}
		//初始化
		int[][]triangle = new int[numRows][];
		triangle[0] = new int[1];
		triangle[0][0] = 1;
		//创建杨辉三角
		for (int i=1 ; i<numRows; i++) {
			triangle[i] = new int[i+1];
			//定义第一行
			triangle[i][0] =1;
			triangle[i][i] =1;
			//计算中间值
			 for(int j=1;j<i;j++) {
				 triangle[i][j] = triangle[i-1][j-1]+triangle[i-1][j];
			 }
		}
		return triangle;
	}
	
	public static List<List<Integer>> PascalTriangle(int numRows){
		List<List<Integer>> triangle = new ArrayList<>();//List嵌套List充当二维数组
		//行数为0时
		if(numRows==0) {
			return triangle;
		}
		//第一行固定为1时
		List<Integer> firstrow = new ArrayList<>();
		firstrow.add(1);
		triangle.add(firstrow);
		//从第二行开始
		for(int i = 1; i<numRows ;i++) {
			//将当前行定义成一个新的列表  并且获得上一行
			List<Integer> prerow=triangle.get(i-1);
			List<Integer> currentrow = new ArrayList<>();
			currentrow.add(1);//行首为1
			//计算中间元素
			for(int j=1;j<i;j++) {
				currentrow.add(prerow.get(j-1)+prerow.get(j));
			}
			currentrow.add(1);
			triangle.add(currentrow);
			
		}
		return triangle;
	}
	
	
	
	public static void main(String args[]) {
		int row=5;
		List<List<Integer>> result = PascalTriangle(row);
		for (List<Integer> i:result) {	//循环调用方式
			System.out.println(i);
		}
		/**
		int[][] result=generate(5);
		for(int i=0; i <result.length;i++) {
			for(int j=0; j <result[i].length;j++) {
				System.out.print(result[i][j]);	
			}
			System.out.println();
		}
		**/
	}
		
}
