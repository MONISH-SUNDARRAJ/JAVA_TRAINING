import java.util.Scanner;
public class q30{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0,count1=0;
        int n=sc.nextInt();
        while(n>0){
            if((n&1)==1)
                count++;
            else
                count1++;
            n=n>>1;
        }
        System.out.println("total 1s= "+count);
        System.out.println("total 0s= "+count1);
    }
}