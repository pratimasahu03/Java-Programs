import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Marks : ");
        int marks = sc.nextInt();

        if (marks >= 90) {
            System.out.println("A+");
        } else if(marks >= 80) {
            System.out.println("A");
        }else if(marks >= 70) {
            System.out.println("B+");
        }else if(marks >= 60) {
            System.out.println("B");
        }else if(marks >= 50) {
            System.out.println("C+");
        }else if(marks >= 40) {
            System.out.println("C");
        }else if(marks > 27) {
            System.out.println("D");
        }else if(marks == 27) {
            System.out.println("Pass No Grade");
        }else{
            System.out.println("Fail");
        }
        sc.close();
    }
}
