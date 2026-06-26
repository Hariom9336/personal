package classwork;
import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number :");
		int num = sc.nextInt();
		int original = num;
		int sum = 0;
		while (num !=0) {
			int lastdigit = num % 10; // get last digit
			// find factorial of digit
			int factorial = 1;
			for (int i =1; i <= lastdigit; i++) {
				factorial *= i;
			}
			sum = sum + factorial; // add factorial to sum
			num = num / 10;		// remove last digit
			
		}
		if (sum == original) {
			System.out.println(original + " is a Strong Number");
		} else {
			System.out.println(original + " is not a strong Number");
		}

	}

}
