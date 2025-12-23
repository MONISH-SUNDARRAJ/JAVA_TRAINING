import java.util.Scanner;
public class q32{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int deci=0;
        int place=1;
        while(n>0){
            int rem=n%2;
            deci=deci+rem*place;
            place=place*2;
            n/=10;
        }
        System.out.println("Binary representation= "+deci);
    }
}
