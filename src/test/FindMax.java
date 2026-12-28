package test;

public class FindMax {
    public static void main(String[] args) {
        int[] array = {3, 5, 1, 8, 2, 9, 4};
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.print("数组中的最大值为:" + max + "\n");
    }
}

