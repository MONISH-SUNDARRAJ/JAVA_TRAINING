import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the hours: ");
        int hours = sc.nextInt();
        System.out.print("Enter the Minute: ");
        int min = sc.nextInt();
        System.out.print("Enter the seconds: ");
        int sec = sc.nextInt();
        System.out.printf("Your Date Of Birth is: %02d:%02d:%d",hours,min,sec);
    }
}