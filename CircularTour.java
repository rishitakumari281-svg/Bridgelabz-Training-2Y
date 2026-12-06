import java.util.*;

public class CircularTour {

    static int findStart(int[] petrol, int[] distance, int n) {

        int total = 0;
        int balance = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {

            int diff = petrol[i] - distance[i];

            total += diff;
            balance += diff;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        if (total >= 0) {
            return start;
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();

        int[] petrol = new int[n];
        int[] distance = new int[n];

        System.out.println("Enter petrol and distance:");

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        int result = findStart(petrol, distance, n);

        if (result == -1) {
            System.out.println("Circular tour is not possible");
        } else {
            System.out.println("Starting point: " + result);
        }

        sc.close();
    }
}