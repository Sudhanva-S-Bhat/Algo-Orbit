//voter elegibility
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Scanner sc1=new Scanner(System.in);
        System.out.print("Enter your first name : ");
        String fname=sc.nextLine();
        System.out.print("Enter your last name : ");
        String lname=sc.nextLine();
        System.out.print("Enter your age : ");
        int age=sc1.nextInt();
        System.out.println("The Name is " + fname+" "+lname+" and Age is "+age+".");
        if (age>18) {
            System.out.println("You are Eligible for Voting.");
        } else {
            System.out.println("You are not Eligible for Voting.");
        }
        
    }
}