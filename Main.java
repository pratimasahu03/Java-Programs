import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = sc.nextInt();

        while (num >= 10) {
            int sum = 0;
            while (num > 0) {
                int lastDigit = num % 10;
                sum += lastDigit;
                num /= 10;
            }
          num = sum;
        }

        System.out.println("Sum of Digits is : " + num);
        sc.close();
    }
}
