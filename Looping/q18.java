import java.util.Scanner;
public class q18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print((n%7==0) || (n%10==7)?"Buzz num":"not buzz");
        }
    }
