import java.util.Scanner;
public class Main{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    String b = sc.nextLine();
    int a = Integer.parseInt(b,16);
    System.out.println("Hexadecimal to Integer");
    System.out.print(a);
    }
}