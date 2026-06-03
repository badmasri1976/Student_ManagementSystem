package student_management;
import java.util.Scanner;
public class StudentManagement{
	static int[] ids=new int[10];
    static String[] names=new String[10];
    static double[] marks=new double[10];
    static int count=0;

    static void addStudent(Scanner sc){
        System.out.print("Enter Student ID: ");
        ids[count]=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        names[count]=sc.nextLine();
        System.out.print("Enter Marks: ");
        marks[count]=sc.nextDouble();
        count++;
        System.out.println("Student Added Successfully!");
    }
    static void viewStudents(){
    	if (count==0){
            System.out.println("No Students Found");
            return;
        }
    	System.out.println("\nStudent List");
    	for (int i=0;i<count;i++){
            System.out.println("--------------------");
            System.out.println("ID: "+ids[i]);
            System.out.println("Name: "+names[i]);
            System.out.println("Marks: "+marks[i]);
        }
    }
    static void searchStudent(Scanner sc){
    	System.out.print("Enter Student ID: ");
        int searchId=sc.nextInt();
        for (int i=0;i<count;i++){
        	if (ids[i]==searchId){
                System.out.println("Student Found");
                System.out.println("ID: "+ids[i]);
                System.out.println("Name: "+names[i]);
                System.out.println("Marks: "+marks[i]);
                return;
            }
        }
        System.out.println("Student Not Found");
    }
    public static void main(String[] args){
    	Scanner sc=new Scanner(System.in);
    	while(true){
    		System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Choose Option: ");
            int choice = sc.nextInt();
            switch (choice){
            	case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    System.out.println("Thank You");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}