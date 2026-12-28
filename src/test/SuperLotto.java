package test;
import java.util.Scanner;
import java.util.Random;

public class SuperLotto {
    public static void main(String[] args) {
        int[] red = {1, 2, 3, 4, 5};
        int[] blue = {1, 2};
        int[] GuessInfo = new int[red.length];
        int[] GuessBehind = new int[blue.length];
        MakeLotto(red, blue);
        Print(red);
        Print(blue);
        GuessLotto(GuessInfo, GuessBehind);
        int[] result = CheckLotto(red, blue, GuessInfo, GuessBehind);

        Print(GuessInfo);
        Print(GuessBehind);
        System.out.println("中奖情况：红球" + result[0] + "个，蓝球" + result[1] + "个");
        Check(result);
    }
    public static void IsUnique(int[] which, int max){
        Random random = new Random();
        for (int i = 0; i < which.length; i++) {
            boolean duplicate = true;
            while (duplicate) {
                duplicate = false;
                for (int j = 0; j < i; j++) {
                    if (which[i] == which[j]) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) {
                    which[i] = random.nextInt(max) + 1;
                }
            }
        }
    }
    public static void MakeLotto(int[] red, int[] blue) {
        Random random = new Random();
        for (int i = 0; i < red.length; i++) {
            red[i] = random.nextInt(35) + 1;
            IsUnique(red, 35);
        }
        for (int i = 0; i < blue.length; i++) {
            blue[i] = random.nextInt(12) + 1;
            IsUnique(blue, 12);
        }
    }

    public static void GuessLotto(int[] GuessInfo, int[] GuessBehind) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入您的猜数(红球5个，蓝球2个,红范围1-35，蓝范围1-12)：");
        for (int i = 0; i < GuessInfo.length; i++) {
            GuessInfo[i] = sc.nextInt();
        }
        for (int i = 0; i < GuessBehind.length; i++) {
            GuessBehind[i] = sc.nextInt();
        }
    }

    public static int[] CheckLotto(int[] red, int[] blue, int[] GuessInfo, int[] GuessBehind) {
        int redCount = 0;
        int blueCount = 0;
        for (int i = 0; i < red.length; i++) {
            for (int j = 0; j < GuessInfo.length; j++) {
                if (red[i] == GuessInfo[j]) {
                    redCount++;
                    red[i] = 0;
                }
            }
        }
        for (int i = 0; i < blue.length; i++) {
            for (int j = 0; j < GuessBehind.length; j++) {
                if (blue[i] == GuessBehind[j]) {
                    blueCount++;
                    blue[i] = 0;
                }
            }
        }
        return new int[]{redCount, blueCount};
    }
    public static void Print(int[] which){
        for (int i = 0; i < which.length; i++) {
            System.out.print(which[i] + " ");
        }
        System.out.println();
    }

    public static void Check(int[] result){
        if(result[0] == 5 && result[1] == 2)
            System.out.println("恭喜您中了全奖");
        else if(result[0] >= 4 && result[1] >= 1)
            System.out.println("恭喜您中了二等奖");
        else if(result[0] >= 3 && result[1] >= 1)
            System.out.println("恭喜您中了三等奖");
        else if(result[0] >= 2 && result[1] >= 1)
            System.out.println("恭喜您中了四等奖");
        else if(result[0] >= 1 && result[1] >= 1)
            System.out.println("恭喜您中了五等奖");
        else
            System.out.println("很遗憾，您没有中奖");
    }
}
