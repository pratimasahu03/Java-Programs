import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num : ");
        int N = sc.nextInt();

        int count = 0;
        for (int D = 1; D <= N; D++) {
            if (N % D == 0) {
                count++;
            }
        }
        System.out.println(N + " Total Divisiors are : " + count);
        sc.close();
    }
}
