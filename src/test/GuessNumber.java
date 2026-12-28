package test;
import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("请输入最大值:");
        int max = sc.nextInt();
        int number = rand.nextInt(max) + 1;
        while(true) {
            System.out.print("请输入1-"+max+"之间的数字:");
            int guess = sc.nextInt();
            if (guess == number) {
                System.out.print("恭喜你猜对了!\n");
                break;
            } else if (guess > number) {
                System.out.println("你猜大了!");
            } else {
                System.out.println("你猜小了!");
            }
        }
    }
}

