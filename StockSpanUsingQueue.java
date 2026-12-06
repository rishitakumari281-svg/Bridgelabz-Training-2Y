import java.util.*;

public class StockSpanUsingQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<Integer> q = new LinkedList<>();

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        System.out.println("Enter stock prices:");

        for (int i = 0; i < n; i++) {
            q.add(sc.nextInt());
        }

        int[] price = new int[n];
        int[] span = new int[n];

        for (int i = 0; i < n; i++) {
            price[i] = q.remove();
        }

        for (int i = 0; i < n; i++) {

            span[i] = 1;

            for (int j = i - 1; j >= 0; j--) {

                if (price[j] <= price[i]) {
                    span[i]++;
                } else {
                    break;
                }
            }
        }

        System.out.println("Stock Span:");

        for (int i = 0; i < n; i++) {
            System.out.print(span[i] + " ");
        }

        sc.close();
    }
}