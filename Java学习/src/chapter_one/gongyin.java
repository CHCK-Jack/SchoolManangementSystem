package chapter_one;
import java.util.Scanner;
import java.util.Random;

public class gongyin {
	public static void gongyin() {
		for(int i=1;i<=9;i++) {
			for(int j= 1;j<=i;j++) {
				System.out.print(j+"*"+i+"="+j*i+"\t");
			}
			System.out.println();
		}
	}
	public static boolean sushu(){
		Scanner scanner = new Scanner(System.in);
		System.out.print("输入一个数字：");
		int a = scanner.nextInt();
		
		for(int i =2;i<=a/2;i++) {
			if(a%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void zhaosushu() {
		int a=2;
		int k =0;
		while(a<=100) {
			boolean flag=true;
			for(int i =2;i<=a/2;i++)
				if(a%i==0) 
					flag= false;
			if(k==5) {
				
				System.out.println();
				k=0;
			}
			if (flag == true) {
				System.out.print(a+"\t");
				k=k+1;
			}
			a=a+1;	
		}
		
	}
	public static void gcd_lcm() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("输入2个数字：");
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		int min= a;int max=b;
		if(a>b) {
			 min=b;max=a;
		}
		int gcd=0;int lcm =0;
		for(int i =1;i<min;i++) {
			if(a%i==0 && b%i==0) {
				gcd=i;
			}
		}
		for(int i =max;i<=a*b;i++) {
			if(i%a==0&&i%b==0) {
				lcm=i;break;
			}
			
		}
		
		System.out.print("最大公因数是"+gcd+"最小公倍数是"+lcm);
	}	
	
	public static void today() {
		
		
	}
	public static void Dataofyear() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("输入年月日：");
		int year=scanner.nextInt();
		int month=scanner.nextInt();
		int day=scanner.nextInt();
		boolean isLeapYear =(year%4==0 &&year%100!=0)||(year%400==0);
		int data = 0;
		switch(month) {
			case 12:data+=30;
			case 11:data+=31;
			case 10:data+=30;
			case 9:data+=31;
			case 8:data+=31;
			case 7:data+=30;
			case 6:data+=31;
			case 5:data+=30;
			case 4:data+=31;
			case 3:data+=isLeapYear?29:28;
			case 2:data+=31;
			case 1:data+=day;
		}
		System.out.println(data);
	}
	public static void Zuidazhenshu() {
		int b=0;
		for(int a=0;b<=1000;a++) {
			b+=a;
			if (b>1000) {
				System.out.print(a);
			}
		}
		
	}
	public static void Caishuzi() {
		Random random = new Random();
		int k=random.nextInt(100)+1;
		Scanner scanner = new Scanner(System.in);
		while(true) {
			int i = scanner.nextInt();
			if(i>k)
				System.out.print("猜大了");
			else if(i<k)
				System.out.print("猜小了");
			else {
				System.out.print("猜中了");
				break;
			}
		}
	}
	
	public static void Zuhe() {
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				for(int k=0;k<=5;k++) {
					for(int m=0;m<=5;m++) {
						System.out.print("ijkm");
						 
					}
				}
			}
		}
	}
	
	public static void jisuan() {
		
	}
	
	
	public static void main(String[] arg) {
		//gcd_lcm();
		//Dataofyear();
		//Zuidazhenshu();
		//Caishuzi();
		//int week=1;
		//Zuhe();
/*		
		switch (week) {
			case 1:
				System.out.println("1");break;
			case 2:
				System.out.println("2");break;
			case 3:
				System.out.println("3");break;
			case 4:
				System.out.println("4");break;
			case 5:
				System.out.println("5");break;
			case 6:
				System.out.println("6");break;
			case 7:
				System.out.println("7");break;
		}
		
*/	
	}

}	