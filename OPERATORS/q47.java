import java.util.Scanner;
public class q47{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sellprice=sc.nextInt();
        int loss=sc.nextInt();
        int total=sellprice+loss;
        System.out.println(total);
    }
}