package classwork;

import java.util.Scanner;

public class SpyNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();
		int original = num;
		int sum = 0;
		int product = 1;
		while(num != 0) {
			int digit = num % 10;
			sum += digit;
			product *= digit;
			num = num / 10;
		}
		if (sum == product) {
			System.out.println(original + " is a Spy Number");
		} else {
			System.out.println(original + " is not a Spy Number");
		}
	}

}
