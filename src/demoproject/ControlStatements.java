package demoproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControlStatements {

	public static void main(String[] args) {

		List<Products> lstProduct = new ArrayList<Products>();

		for (int x = 0; x < 2; x++) {

			Scanner scan = new Scanner(System.in);
			Products proDetails = new Products();

			System.out.println("Enter The ProductName");
			proDetails.setProductname(scan.nextLine());

			System.out.println("Enter The Active");
			proDetails.setActive(scan.nextLine());

			System.out.println("Enter The Productcode");
			proDetails.setProductcode(scan.nextInt());

			System.out.println("Enter The Salemode");
			proDetails.setSalemode(scan.nextInt());

			lstProduct.add(proDetails);

		}

		for (Products s : lstProduct) {
			System.out.println(s.getProductname());
		}

	}
}
