package demoproject;

import java.util.Scanner;

public class Numbers {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number Between Number to Identify Odd or Even");

		int NumFrom = scan.nextInt();
		int Numto = scan.nextInt();

		for (int i = NumFrom; i <= Numto; i++) {

			if (i % 2 == 0) {
				System.out.println(i + " % 2 = " + i % 2 + " Its Even Number ");
			} else if (i % 2 == 1) {
				System.out.println(i + " % 2 = " + i % 2 + " Its Odd Number ");
			}
		}

//		------------------------------------------------------

//		System.out.println("Enter the number Between Number to Identify Odd or Even");

//		int count = 0;
//		int NumFrom1 = 2;
//		int Numto2 = scan.nextInt();
//
//		for (int i = NumFrom1; i <= Numto2; i++) {
//			boolean isprime = true;
//			for (int j = NumFrom1; j <= Math.sqrt(i); j++) {
//				if (i % j == 0) {
//					isprime = false;
//					break;
//				}
//			}
//			if (isprime) {
//				System.out.println(i + " Number is a Prime ");
//			} else {
//				System.out.println(i + " Number is Not a Prime");
//			}
//		}

//		System.out.println(Math.sqrt(3));
		
//		------------------------------------------------------

//		Scanner scan = new Scanner(System.in);
		/*
		 * Factorial Numbers 1*2*3*4*5=120;
		 * 
		 */
//		int a = 1, b = 5;
//		for (int i = a; i <= b; i++) {
//			System.out.println(i);
//			a = a * i;
//			System.out.println(a);
//		}
		
//		int[] a = { 2, 12, 52, 43, 65 };
//		int[] b = { 5, 11, 18, 63, 85 };
//		System.out.println(arr[0][0]);
//		System.out.println(arr[1][0]);
//		System.out.println(arr[1][1]);
//		System.out.println(arr[1][2]);

//		for (int i = 0; i < 1; i++) {
//
//			for (int j = 1; j <= 1; j++) {
//
//				for (int c = 2; c <= 2; c++) {
//					System.out.println(b[c]);
//				}
//				System.out.println(a[j]);
//			}
//			System.out.println(a[i]);
//			System.out.println(b[i]);
//		}
		
//		Integer num1 = 400;
//		Integer num2 = 400;
//
//		if (num1.equals(num2)) {
//			System.out.println("Yes");
//		} else {
//			System.out.println("No");
//		}

//		String[] A = { "A", "B", "C", "D" };
//		String[] B = { "A", "B", "C", "D" };
//
//		boolean Arr = true;
//		for (int i = 0; i < A.length; i++) {
//
//			if (A[i] != B[i]) {
//				Arr = false;
//				break;
//			}
//		}
//		if (Arr) {
//			System.out.println("Yes");
//		} else {
//			System.out.println("No");
//		}
		
	}

}
