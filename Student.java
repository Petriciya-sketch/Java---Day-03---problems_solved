import java.util.Scanner;
class Student{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter the marks of 5 students:");
        for(int i = 0;i < 5;i++){
            arr[i] = s.nextInt();

        }
        System.out.println("The marks are:");
        for(int i = 0;i < 5;i++){
            System.out.println(arr[i]);
        }
    }
}