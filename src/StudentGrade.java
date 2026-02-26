import java.util.Scanner;
class StudentGrade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int marks;
        System.out.println("Enter marks : ");
        marks = sc.nextInt();
        System.out.println("-----Grade secured-----");
        if(marks>=90){
            System.out.println("O");
        }
        else if(marks>=80){
            System.out.println("E");
        }
        else if(marks>=70){
            System.out.println("A");
        }
        else if(marks>=60){
            System.out.println("B");
        }
        else if(marks>=50){
            System.out.println("C");
        }
        else if(marks>=40){
            System.out.println("D");
        }
        else{
            System.out.println("Fail");
        }

    }
}
