package packect;
public class student {
	String name;
	String address;
	int age;	
	public student(String name,String address,int age) {
		this.age=age;
		this.name=name;
		this.address=address;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {	//定义成员方法
		this.age=age;				//使用this关键字访问成员变量    将局部变量的值赋给成员变量
		
	
		
	}
	public void shouwAge() {		//定义成员方法
		this.setAge(18);			//使用this访问成员方法
		System.out.println(this.age);//输出成员变量
		
	}



}
