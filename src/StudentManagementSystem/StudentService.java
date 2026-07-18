package StudentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
	ArrayList<Student> list = new ArrayList<>();
	Scanner sc = new Scanner(System.in);
	
	public void addStudent() {
		System.out.print("Enter Student ID");
		int id = sc.nextInt();
		sc.nextLine();
		
		for(Student st : list) {
			if(st.getId()== id) {
				System.out.println("Student ID already exists!");
				return;
			}
		}
		System.out.print("Enter name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter course : ");
		String course = sc.nextLine();
		
		System.out.println("Enter Marks");
		double marks = sc.nextDouble();
		
		Student student = new Student(id, name, course, marks);
		list.add(student);
		
		System.out.println("Student Added Successfully.");
		}
	public void displayStudent() {
		if(list.isEmpty()) {
			System.out.println("No Student Found.");
			return;
		}
		for(Student st : list) {
			System.out.println(st);
		}
	}
	public void searchStudent() {
		System.out.print("Enter Student ID :");
		int id = sc.nextInt();
		for(Student s : list) {
			if(s.getId() == id) {
				System.out.println(s);
				return;
			}
		}
		System.out.println("Student Not Found");
	}
	public void updateStudent() {
		System.out.println("Enter Student ID :");
		int id = sc.nextInt();
		sc.nextLine();
		for(Student s : list) {
			if(s.getId() == id) {
				System.out.print("Enter New name :");
				s.setName(sc.nextLine());
				System.out.print("Enter New Course :");
				s.setCourse(sc.nextLine());
				System.out.print("Enter New marks:");
				s.setMarks(sc.nextDouble());
				
				System.out.println("Student Updated Successfully.");
				return;
			}
		}
		System.out.println("Student Not Found.");
		
	}
	public void deleteStudent() {
		System.out.println("Enter Student ID : ");
		int id = sc.nextInt();
		
		for(Student st : list)
		{
			if(st.getId()== id) {
				list.remove(st);
				System.out.println("Student Deleted Successfully.");
				return;
			}
		}
		System.out.println("Student Not Found.");
	}

}
