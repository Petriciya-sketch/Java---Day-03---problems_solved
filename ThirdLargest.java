import java.util.Scanner;

class ThirdSmallest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        int first = arr[0];
        int second = arr[1];
        int third = arr[2];

        if (first > second) {
            int temp = first;
            first = second;
            second = temp;
        }

        if (second > third) {
            int temp = second;
            second = third;
            third = temp;
        }

        if (first > second) {
            int temp = first;
            first = second;
            second = temp;
        }

        for (int i = 3; i < 5; i++) {

            if (arr[i] < first) {
                third = second;
                second = first;
                first = arr[i];
            }
            else if (arr[i] < second) {
                third = second;
                second = arr[i];
            }
            else if (arr[i] < third) {
                third = arr[i];
            }
        }

        System.out.println("Third Smallest: " + third);

        sc.close();
    }
}