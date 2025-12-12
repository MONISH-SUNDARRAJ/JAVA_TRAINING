import java.util.Scanner;
public class Main{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int b = sc.nextInt();
    String a = Integer.toOctalString(b);
    System.out.println("Integer to Octal");
    System.out.print(a);
    }
}