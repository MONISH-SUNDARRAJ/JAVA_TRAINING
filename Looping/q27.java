import java.util.Scanner;
public class q27 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        char ch1=sc.next().charAt(0);
        for(char cm=(char)(ch+1);cm<ch1;cm++){
            System.out.println(cm);
        }
    }
}