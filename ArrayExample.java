import java.util.Scanner;
class ArrayExample{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter 5
         numbers:");
        for(int i = 0;i < 5;i++){
            arr[i] = s.nextInt();

        }
        System.out.println("The numbers are:");
        for(int i = 0;i < 10;i++){
            System.out.println(arr[i]);
        }
    }
}