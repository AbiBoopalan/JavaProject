package demoproject;

import java.util.Scanner;

public class program {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The count");
		int t = sc.nextInt(); // number of test cases

		while (t > 0) {
			int n = sc.nextInt(); // number of students
			int k = sc.nextInt(); // threshold

			int onTimeCount = 0;

			for (int i = 0; i < n; i++) {
				int arrival = sc.nextInt();
				if (arrival <= 0) {
					onTimeCount++; // student arrived on time
				}
			}

			if (onTimeCount < k) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		}

		sc.close();
	}
}