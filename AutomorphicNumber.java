package classwork;
import java.util.Scanner;
public class AutomorphicNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int square = num * num;

        int temp = num;

        // Find power of 10 based on number of digits
        int digits = 1;

        while (temp != 0) {
            digits *= 10;
            temp /= 10;
        }

        if (square % digits == num) {
            System.out.println(num + " is an Automorphic Number");
        } else {
            System.out.println(num + " is NOT an Automorphic Number");
        }


	}

}
