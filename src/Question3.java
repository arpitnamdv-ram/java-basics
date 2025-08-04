import java.util.Scanner;
public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt(); // user input

        int i = 1; // initialize counter to 1
        while (i <= N) { // loop condition
            System.out.print(i + " "); // print current number
            i++; // increment counter
        }
        sc.close();
    }
}
