import java.util.Scanner;

class SecondLargest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = arr[0];
        int second = arr[1];

        if (second > largest) {
            int temp = largest;
            largest = second;
            second = temp;
        }

        for (int i = 2; i < 5; i++) {

            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            }
            else if (arr[i] > second && arr[i] < largest) {
                second = arr[i];
            }
        }

        System.out.println("Second Largest: " + second);

        sc.close();
    }
}