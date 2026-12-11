import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        int position = -1;

        for (int i = 0; i < n; i++) {
            if (numbers[i] == target) {
                position = i;
                break;
            }
        }

        System.out.println(position == -1 ? "Not Found" : "Found at index " + position);
        sc.close();
    }
}
