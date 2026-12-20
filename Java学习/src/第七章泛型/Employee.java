package 第七章泛型;

import java.util.HashMap;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.Map;

class Employee {
	private Map<String,String> employeeMap;
	
	public Employee() {
		employeeMap = new HashMap<>();
		
	}
	public void printInfor() {
		System.out.println("===========当前所有员工信息=============");
		//获取所有员工工号
		Iterator<String> iterator = employeeMap.keySet().iterator();
		//遍历迭代器
		while (iterator.hasNext()) {
			String id = iterator.next();
			String name = employeeMap.get(id);
			System.out.println("工号:"+id+",姓名:"+name);
		}
		System.out.println("========================");
	}
	public void addEmployee(String id , String name) {
		employeeMap.put( id, name);
		this.printInfor();//调用自己的类
	}
	public boolean removeEmployee(String id) {
		if(employeeMap.containsKey(id)) {
			employeeMap.remove(id);
			return true;
		}
		else {
			System.out.println("无法删除员工信息不存在");
			return false;
		}
	}
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.addEmployee("001", "张三");
		emp.addEmployee("002", "李四");
		emp.addEmployee("003", "王五");
		emp.addEmployee("004", "李六");
		emp.addEmployee("005", "刘七");
		
		Scanner sc = new Scanner(System.in);
		System.out.print("请输入工号:");
		String deleteid = sc.next();
		emp.removeEmployee(deleteid);
		sc.close();
	}
}
