
import java.util.Scanner;

public class Hike
 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String path = sc.next();

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            char step = path.charAt(i);

            if (step == 'U') {
                level++;

                if (level == 0) {
                    valleys++;
                }
            }
            else {
                level--;
            }
        }

        System.out.println(valleys);

        sc.close();
    }
}
