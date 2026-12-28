package test;
import java.util.Random;

public class GiveTicket {
    public static void main(String[] args){
        Random random = new Random();
        int person = 1000;
        int GiveUp = 0;
        String[] Name = {"张三", "李四", "王五", "赵六", "孙七"};
        int[] number = {0, 1, 2, 3, 4, 5};
        int[] BeGive = {0, 0, 0, 0, 0};
        for(int i = 0; i < person; i++){
            int choice = random.nextInt(6);
            switch(choice){
                case 0:
                    GiveUp++;
                    break;
                case 1:
                    BeGive[0]++;
                    break;
                case 2:
                    BeGive[1]++;
                    break;
                case 3:
                    BeGive[2]++;
                    break;
                case 4:
                    BeGive[3]++;
                    break;
                case 5:
                    BeGive[4]++;
                    break;
            }
        }
        System.out.println("弃票人数: " + GiveUp + "，弃票概率: " + ((double)GiveUp/person * 100) + "%");
        for(int i = 1; i < 5; i++){
            if(BeGive[0] < BeGive[i]){
                number[0] = number[i];
            }
        }
        double x = (double)BeGive[number[0]] / person * 100;
        String x_str = String.format("%.2f", x);
        System.out.println("得票最多的人是第" + (number[0] + 1) + "号:" + Name[number[0]]);
        System.out.println("得票最多的人的票数是: " + BeGive[number[0]] + "票," + "得票率是: " + x_str + "%");
    }
}

