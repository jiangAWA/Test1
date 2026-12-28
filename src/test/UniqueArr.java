package test;
import java.util.Random;

public class UniqueArr {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            while (true) {
                int num = rand.nextInt(100) + 1;
                arr[i] = num;
                if (i != arr[i]) {
                    break;
                }
                else{
                    continue;
                }
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}


