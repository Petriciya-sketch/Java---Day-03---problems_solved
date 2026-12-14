
import java.util.Scanner;

class ShiftArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");

        for(int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < 5; i++) {

            int left = arr[i] << 1;
            int right = arr[i] >> 1;
            int result = left | right;

            System.out.println("Number: " + arr[i]);
            System.out.println("Left Shift: " + left);
            System.out.println("Right Shift: " + right);
            System.out.println("OR Result: " + result);
        }
    }
}
