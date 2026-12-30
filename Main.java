import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {

            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int j = 0; j < n; j++) {
                arr[j] = sc.nextInt();
            }
            boolean space = true;
            for (int x = 0; x < n; x++) {
                int max = Integer.MIN_VALUE;
                for (int y = x; y < n; y++) {
                    max = Math.max(max, arr[y]);
                    if (!space) {
                        System.out.print(" ");
                    }

                    System.out.print(max);
                    space = false;
                }
            }
            System.out.println();

        }      }
}