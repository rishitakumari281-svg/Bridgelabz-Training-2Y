import java.util.*;

public class CircularTourUsingQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<Integer> petrol = new LinkedList<>();
        Queue<Integer> distance = new LinkedList<>();

        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();

        System.out.println("Enter petrol and distance:");

        for (int i = 0; i < n; i++) {
            petrol.add(sc.nextInt());
            distance.add(sc.nextInt());
        }

        int total = 0;
        int balance = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {

            int p = petrol.remove();
            int d = distance.remove();

            int diff = p - d;

            total += diff;
            balance += diff;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        if (total >= 0) {
            System.out.println("Starting point: " + start);
        } else {
            System.out.println("Circular tour is not possible");
        }

        sc.close();
    }
}