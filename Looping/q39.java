import java.util.Scanner;
public class q39{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n,len=0;
        while(temp>0){
            len++;
            temp/=10;
        }
        int digit=0;
        for(int i=0;i<=len;i++){
            digit=n%10;
            n/=10;
            if(digit<(n%10)){
                System.out.print("yes");
            return;
            }
        }
        System.out.print("no");
    }
}
