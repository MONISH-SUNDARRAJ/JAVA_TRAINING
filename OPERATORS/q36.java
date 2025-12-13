import java.util.Scanner;
public class q36 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double dis=10;
        double rate=sc.nextInt();
        double afterdis=rate-(rate*dis/100);
        System.out.println("price after discount is:"+afterdis);
        }
    }