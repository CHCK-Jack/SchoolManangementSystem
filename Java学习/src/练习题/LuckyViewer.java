package 练习题;
import java.util.Scanner;
import java.util.Random;
public class LuckyViewer {

	public LuckyViewer() {
		// TODO 自动生成的构造函数存根
	}

	public static void main(String[] args) {
		//定义奖金数组
		int [] price = {100,200,300,400,500,1000};
		//定义观众姓名数组
		String[] name;
		//存储三个观众的索引
		int[] numName = new int[3];
		Scanner scanner = new Scanner(System.in);
		System.out.print("请输入观众的人数：");
		int personNum = scanner.nextInt();
		scanner.nextLine();
		name = new String[personNum];
		for (int i=0; i<personNum ; i++) {
			System.out.print("请输入第"+i+1+"个观众的姓名：");
			name[i] = scanner.nextLine();
			
		}
		
		Random random = new Random();
		for (int i =0;i<3;i++) {
			int randomindex = random.nextInt(name.length-1);
			boolean isRepeat = false;
			for(int j =0;j<1;j++) {
				if(numName[j] == randomindex) {
					isRepeat = true;break;
				}
			}
			if(!isRepeat) {
				numName[i] = randomindex;
				i++;
			}
		}
		System.out.print("===幸运观众名单及其奖金===");
		for(int i=0;i<numName.length;i++) {
			int prizeIndex = random.nextInt(price.length);
			System.out.println("第"+(i+1)+"个幸运观众："+name[numName[i]]+price[prizeIndex]+"元");
		}
	}

}
