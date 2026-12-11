import java.util.Scanner;

public class Solution6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a First No number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a Second No number: ");
        int num2 = sc.nextInt();
        int diff = num1 - num2;
        System.out.println("Difference: " + diff);
        sc.close();
    }
}
