package test;
public class Text01 {
    public static void main(String[] args) {
        int[] arr = {1,4,6,7,8,9};
        int left = 0;
        int right = arr.length - 1;
        int index = 6;
        int stuck = 3;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == index) {
                System.out.println(i);;
                break;
            }
            if (arr[i] > stuck) {
                left++;
            }
            if (arr[i] < stuck) {
                right--;
            }else if(left == right){
                break;
            }
        }
        System.out.print("应该插入在:"+left+"\n");
    }
}

