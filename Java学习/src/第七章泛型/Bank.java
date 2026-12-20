package 第七章泛型;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;
public class Bank {

	public static void main(String[] args) {
		Map<String,Double>accountMap = new HashMap<>();
		
		accountMap.put("张三", 1000.0);
		accountMap.put("李四", 10650.0);
		accountMap.put("刘五", 12400.0);
		accountMap.put("王六", 16900.0);
		System.out.println("系统初始化完成，已经添加四个账户");
		
		System.out.println("==================初始化账户信息===============");
		for (Map.Entry<String, Double> entity:accountMap.entrySet()) {
			System.out.println("账户名："+entity.getKey()+"，余额"+entity.getValue()+"元");
			
		}
		System.out.println("=================================");
		Scanner sc= new Scanner(System.in);
		System.out.println("请选择操作：1-存款	2-取款");
		int choice = sc.nextInt();
		
		System.out.print("请输入账户名：");
		String accountName = sc.next();
		System.out.print("请输入金额：");
		double amount =sc.nextDouble();
		
		
		if(accountMap.containsKey(accountName)) {
			double currentBalance = accountMap.get(accountName);
			if(choice == 1) {
				double newBalance = currentBalance + amount;
				accountMap.put(accountName, newBalance);
				System.out.println("存款更新 账户【"+accountName+"】当前金额"+newBalance+"元");
				
			}else if(choice ==2) {
				if(currentBalance >= amount) {
					double newBalance = currentBalance - amount;
					accountMap.put(accountName, newBalance);
					System.out.println("取款成功 账户【"+accountName+"】当前金额"+newBalance+"元");
				}else {
					System.out.println("取款失败 账户【余额不足】当前金额"+currentBalance+"元");
				}
			}else {
				System.out.println("操作错误 请选择1或者2");
			}
		}else {
			System.out.println("输入账号有误");
		}
		sc.close();
	}

}
