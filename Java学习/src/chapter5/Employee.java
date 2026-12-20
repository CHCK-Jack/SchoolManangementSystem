package chapter5;

public class Employee {
	//成员变量
	private String name;
	private int age;
	private int phone;
	private String address;
// 对象初始化时的参数赋值给成员变量
	public Employee(String name,int age,int phone,String address) {
		this.name= name;
		this.address = address;
		this.age = age;
		this.phone =phone;
		
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

}
