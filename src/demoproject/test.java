package demoproject;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 5, 6, 8, 9, 6, 8 };
		int max = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println(max);
	}

}
//------------------------------------------
//
//int a = 5;
//int b = 1;
//int c = 0;
//
//for (int i = 1; i < a; i++) {
//	c = a + b;
//	b = c;
//
//}
//System.out.println(b);
//}