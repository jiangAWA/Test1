package test;
import java.util.Random;

public class GetRain {
    public static void main(String[] args){
        Random random = new Random();
        int[] height1 = {1,2,3,4,5,6,7,8,9,10};
        int Max = height1.length;
        for(int i = 0; i < Max; i++)
            height1[i] = random.nextInt(10);
        int[] height2 = new int[Max];
        int[] RightGet = new int[Max];
        int[] LeftGet2 = new int[Max];
        int rain = 0;
        int highest = 0;
        for(int i = 0; i < Max; i++){
            if(height1[i] > highest){
                highest = height1[i];
            }
            if(highest > height1[i]){
                RightGet[i] += highest - height1[i];
            }
            height2[i] = height1[Max - 1 - i];
            System.out.print(height1[i] + " ");
        }
        System.out.println();
        highest = 0;
        for(int i = 0; i < Max; i++){
            if(height2[i] > highest){
                highest = height2[i];
            }
            if(highest > height2[i]){
                LeftGet2[Max - i - 1] += highest - height2[i];
            }
        }
        for(int i = 0; i < Max; i++){
            if(RightGet[i] == LeftGet2[i]){
                rain += RightGet[i];
            }
            rain += Math.min(RightGet[i], LeftGet2[i]);
        }
        System.out.println(rain);
    }
}

