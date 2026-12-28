package test;

public class DeleteVal {
    public static void main(String[] args)
    {
        int[] arr = {1,1,2,2,3,3,4,4,7,7,5,5};
        int val = 3;
        int index = deleteVal(arr, val);
        for(int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        sort(arr, index);
        for(int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ")

            ;
        }
    }
    public static int deleteVal(int[] arr, int val) {
        int slow = 0;
        int index = 0;
        for(slow = 0; slow < arr.length; slow++) {
            if(arr[slow] != val) {
                arr[index] = arr[slow];
                index++;
            }
        }
        return index;
    }
    public static void sort(int[] arr, int index) {
        for(int i = 0; i < index; i++) {
            for(int j = i + 1; j < index; j++) {
                if(arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

}
