import java.util.Scanner;
public class Leap {
    public static void main(String[] args) {
        System.out.println("Enter the year you want to test:");
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        if (x % 4 == 0 && x % 100 != 0 || x % 400 == 0) {
            System.out.println("leap year!!");
        } else {
            System.out.println("Not a leap year");
        }
        scan.close();
    }
}