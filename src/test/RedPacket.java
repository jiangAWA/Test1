package test;
import java.util.Random;

public class RedPacket {
    public static void main(String[] args){
        Random random = new Random();
        int total = 100;
        int num = 10;
        for(int i = 0; i < num ; i++){
            int count = i + 1;
            int person = num - i - 1;
            int money = 0;
            if(person == 0)
                money = total;
            else{
                    money = random.nextInt(total - person) + 1;
            }
            System.out.println("Person " + count + " gets " + money + " yuan");
            total -= money;
        }
    }
}


