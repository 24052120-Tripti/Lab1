import java.util.Scanner;
class Word{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1;
        System.out.println("Enter first string : ");
        s1 = sc.nextLine();
        String s2;
        System.out.println("Enter second string : ");
        s2 = sc.nextLine();
        System.out.println(s2+" "+s1);
        sc.close();
    }
}
