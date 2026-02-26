import java.util.Scanner;
class StudentDetails{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.println("Enter name of the student : ");
        name = sc.nextLine();
        String sec;
        System.out.println("Enter sec of the student : ");
        sec = sc.nextLine();
        int roll;
        System.out.println("Enter roll of the student : ");
        roll = sc.nextInt();
        System.out.println("------Student's Details------");
        System.out.println("Student's name : "+name);
        System.out.println("Student's sec : "+sec);
        System.out.println("Student's roll : "+roll);
    }
}