package Tutorial_08;

import java.util.*;

public class ClassManager {
    public static void main (String[] args) {
        Map<String, List<String>> classData = new HashMap<>();
        int choice = 0;
        Scanner sc = new Scanner (System.in);
        do {
            System.out.println("========Menu========");
            System.out.println("1. Add a student to a class");
            System.out.println("2. Display all students in a class");
            System.out.println("3. Exit");
            choice = sc.nextInt();
            sc.nextLine(); //Xu li ky tu enter thua

            switch (choice) {
                case 1:
                    System.out.println("Enter the class's name: ");
                    String className = sc.nextLine();

                    System.out.println("Enter the student's name: ");
                    String studentName = sc.nextLine();

                    List<String> students = classData.get(className);
                    //Neu lop chua ton tai, tao lop moi
                    if(students == null) {
                        students = new ArrayList<>();
                        //Dua vao danh sach moi
                        classData.put(className, students);
                    }
                    students.add(studentName);
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                    System.out.println("Enter the class's name: ");
                    className = sc.nextLine();
                    List<String> studentList = classData.get(className);
                    if(studentList == null) {
                        System.out.println("Class not found");
                    } else {
                        System.out.println("Student in class " + className + ": ");
                        for(String student: studentList) {
                            System.out.println("- " + student);
                        }
                    } break;
                case 3:
                    System.out.println("Exiting... ");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
}
