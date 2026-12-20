/*数据类型：字符（char）byte:二进制的数位
  布尔型（boolean）
  数值型（整形：int,byte,short,long/浮点型：float，double
 
 */

package chapter_one;

public class helloworld {
	static float h=2.99f; //成员变量：变量处开始到类结束的范围有效
	public static void main(String args[]) {
		System.out.println("欢迎学习JAVA");
		int a=1; //局部变量：在类的方法内部定义的变量
		double b_=2.2d;//精确小数
		float c2= 4.1f;
		final char D = 'f';//常量：final 只能修改一次，赋值的时候
		System.out.println(h);
		int x=10,y=-24;
		short x1=010, y1=-024;//八进制0开头
		int x2= 0xfff, y2= -0X3D4;//16进制0X 0x
		float c= 4.2e-5f;//科学计数法
		char c1='a';
		char c3= 97;//和前者者表示一样
		double d= 5.32e-6d;//e前面必须有数字，指数可正可负，但必须是整数
		String m="aaa\twww\nddd\bb\rccc";//
		String v="\101";
		System.out.println(c);
		System.out.println(d);
		System.out.println(v);
		/*转义字符
		 * 八进制\ d d d（123）
		 * 十六进制\ u d d d
		 * 单引号\' 双引号\" 反斜杠\\
		 * \t(制表符空四个)
		 *\r(回车键)
		 * \n(换行符)
		 * \f(换页符)
		 * \b(退格键)
		 */
		boolean e=true,
				r=false;//布尔类型；表示真与假，占用八位
		//(byte,short,char)--int--long--float--double数据类型优先级从低到高（后面可以转前面）
		double d3=3.141596;
		System.out.println((int)d3);//强制转换时低到高是溢出，高到低是损失
		//++a先加后赋值，a++先赋值后加
		//关系表达式由关系运算符和操作数组成   	字符型比较大小：空格 <数字 <大写字母<小写字母 <汉字
		//  &&与的意思 ||或的意思 ！非的意思
		
		boolean b11= true;boolean b22=false; 
		System.out.println(!b11+","+(b11&&b22)+",");
		//& | ^ ~(与[两个都对才对] 或[两个都错才错] 异或[一样是错，不一样是对] 非[取反])
		//左移<< 二进制向高位移动，高位舍弃，低位补0 
		//一个存储单元8位
		//-----
		//位运算符<<左移  >>带符号右移（不动第一位） >>>无符号右移（移动第一位）
		//赋值表达式：左端必须是变量，右端可以是任何表达式
		System.out.println(c3&=91);
		
		int by1=6; byte by2 = (byte)2;
		by1<<=2;
		System.out.println(by1);
		
		int x3= 20,y3 = 10;
		int max = x3 > y3 ? x3 :y3;
		System.out.println(max);
		
		//销毁finalize()
		//static	静态对象被所有对象共享，在内存中只有一个副本，在类初次加载的时候才会初始化
		//非静态变量事对象所拥有的，再创建对象的时候被初始化，存在多个副本，各个对象拥有的副本互不影响
		//abstract 只用于衍生出子类
	}

}