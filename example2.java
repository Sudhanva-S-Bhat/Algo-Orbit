//add this
import java.util.Scanner;
class example2 {
    public static void main(String[] args) {
        Scanner sc1=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num=sc1.nextInt();
        int temp=num;
        int rev=0;
        while (temp!=0) {
            int rem=temp%10;
            temp=temp/10;
            rev=rev*10+rem;
        }
        if(num==rev)
            System.out.println("true");
        else
            System.out.println("false");
        
       }
}