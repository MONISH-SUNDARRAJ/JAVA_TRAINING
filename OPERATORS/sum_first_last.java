import java.util.Scanner;
public class sum_first_last{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int f=a/10;
    int fi=f/10;
    int l=a%10;
    int sum=fi+l;
    System.out.print(sum);
}
}