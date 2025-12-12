import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Date: ");
        int date = sc.nextInt();
        System.out.print("Enter the Month: ");
        int month = sc.nextInt();
        System.out.print("Enter the Year: ");
        int year = sc.nextInt();
        System.out.printf("Your Date Of Birth is: %02d/%02d/%d",date,month,year);
    }
}