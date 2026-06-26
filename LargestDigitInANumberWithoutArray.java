package classwork;
import java.util.Scanner;
public class LargestDigitInANumberWithoutArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        num = Math.abs(num);  // handle negative numbers

	        int max = 0;

	        while (num != 0) {
	            int digit = num % 10;  // get last digit

	            if (digit > max) {
	                max = digit;      // update largest digit
	            }

	            num = num / 10;       // remove last digit
	        }

	        System.out.println("Largest digit is: " + max);

	}

}
