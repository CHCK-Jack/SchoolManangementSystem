import java.util.Scanner;
import java.util.InputMismatchException;

// 自定义异常：用电量不合法（负数）
class IllegalPowerException extends Exception {
    public IllegalPowerException() {
        super("用电量不能为负数！");
    }
}

public class dianfei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("请输入本月用电度数：");
            int degree = sc.nextInt();

            // 检查是否负数，抛出自定义异常
            if (degree < 0) {
                throw new IllegalPowerException();
            }

            // 计算电费
            int total = calculateBill(degree);

            // 计算比值：电费 / 用电量
            double ratio = total / degree;

            System.out.println("----------------------------------");
            System.out.printf("本月用电量：%.2f 度\n", degree);
            System.out.printf("本月电费：%.2f 元\n", total);
            System.out.printf("电费与用电量比值：%.4f\n", ratio);

        } catch (InputMismatchException e) {
            System.out.println("输入错误！请输入数字。");
        } catch (IllegalPowerException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("用电量为0，无法计算比值！");
        } finally {
            sc.close();
        }
    }

    // 阶梯电价计算方法
    public static int calculateBill(int degree) {
        double cost = 0;
        if (degree <= 240) {
            cost = degree * 0.50;
        } else if (degree <= 400) {
            cost = 240 * 0.50 + (degree - 240) * 0.53;
        } else {
            cost = 240 * 0.50 + 160 * 0.53 + (degree - 400) * 0.78;
        }
        return (int)cost;
    }
}