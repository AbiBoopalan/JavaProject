package demoproject;

public class memory {
	public static void main(String[] args) {
		int a[] = { 10, 2, 5, 2, 8, 8, 8, 8, 8 };
		int b = a.length;
		int times = -1, count = 0;
		for (int num : a) {
			if (count == 0) {
				times = num;
				count = 1;
			} else if (num == times) {
				count++;
			} else {
				count--;
			}
//			if (num == times)
//				count++;
		}
		if (count > b / 2) {
			System.out.println(times);
		} else {
			System.out.println("No");
		}
	}
}