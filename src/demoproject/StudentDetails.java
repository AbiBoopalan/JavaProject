package demoproject;

public class StudentDetails {

	static String StudentName;
	static int Age;
	static boolean Hostelreq;

	public static String getStudentName() {
		return StudentName;
	}

	public static void setStudentName(String StudentName) {
		StudentName = StudentName;
	}

	public static int getAge() {
		return Age;
	}

	public static void setAge(int age) {
		Age = age;
	}

	public static boolean isHostelreq() {
		return Hostelreq;
	}

	public static void setHostelreq(boolean hostelreq) {
		Hostelreq = hostelreq;
	}

}
