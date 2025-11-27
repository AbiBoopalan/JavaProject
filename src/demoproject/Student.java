package demoproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		List<StudentDetails> lststudents = new ArrayList<StudentDetails>();

		for (int x = 1; x <= 2; x++) {

			System.out.println("Enter Student Details");
//			Scanner Scan = new Scanner(System.in);
			String Name = "A";
			int Age = 1;
			Boolean Hos = true;

			StudentDetails student = new StudentDetails();
			student.setStudentName(Name);
			student.setAge(Age);
			student.setHostelreq(Hos);

			lststudents.add(student);
		}

		for (StudentDetails student1 : lststudents) {
			System.out.println(student1.getStudentName() + "|" + student1.getAge() + "|" + student1.isHostelreq());
		}

	}

}
