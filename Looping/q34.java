import java.util.Scanner;
public class q34{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int len=0;
        while(temp>0){
            len++;
            temp/=10;
        }
        int digit=1,tot=0;
        for(int i=0;i<len-1;i++){
            digit*=10;
        }
            tot=n/digit;
            System.out.println(tot);
    }
}