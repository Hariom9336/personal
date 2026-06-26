package classwork;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();
		int square = num * num;
		int sum = 0;
		int temp = square;
		while(temp != 0) {
			int digit = temp % 10;
			sum += digit;
			temp = temp / 10; 
		}
		 if (sum == num) {
	            System.out.println(num + " is a Neon Number");
	      } else {
	            System.out.println(num + " is NOT a Neon Number");
	      }



	}

}
