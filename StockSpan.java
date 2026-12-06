import java.util.*;

public class StockSpan {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] price = new int[n];
        int[] span = new int[n];

        Stack<Integer> s = new Stack<>();

        System.out.println("Enter stock prices:");

        for (int i = 0; i < n; i++) {
            price[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            while (!s.isEmpty() &&
                   price[s.peek()] <= price[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - s.peek();
            }

            s.push(i);
        }

        System.out.println("Stock Span:");

        for (int i = 0; i < n; i++) {
            System.out.print(span[i] + " ");
        }

        sc.close();
    }
}