//tables
import java.util.Scanner;
class example1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Scanner sc1=new Scanner(System.in);
        System.out.print("Enter the number whose table to display : ");
        int num=sc1.nextInt();
        System.out.println("The Tables is ");
        for(int i=1;i<=10;i++){
            System.out.println(num+" * "+i+" = "+num*i);
        }
    }
}