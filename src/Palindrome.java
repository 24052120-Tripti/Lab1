import java.util.Scanner;
class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s, rev = "";
        int i;
        System.out.print("Enter a string: ");
        s = sc.nextLine();
        for(i = s.length() - 1; i >= 0; i--)
        {
            rev = rev + s.charAt(i);
        }
        if(s.equals(rev))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }

    }
}
