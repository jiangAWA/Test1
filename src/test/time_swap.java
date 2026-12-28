package test;
import java.util.Scanner;

public class time_swap {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入秒数:");
        int time_big = sc.nextInt();
        int hour = time_big / 3600;
        int minute = time_big % 3600 / 60;
        int seconde = time_big % 3600 % 60;
        String time = "时间:";
        time += "时间:" + hour + "时" + minute + "分" + seconde;
        System.out.println(time);
        /*System.out.print(hour);
        System.out.print('时');
        System.out.print(minute);
        System.out.print('分');
        System.out.print(seconde);
        System.out.print('秒');*/
    }
}
