import java.util.Scanner;
public class q40{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n,len=0;
        int first=1;
        while(temp>0){
            len++;
            //first*=10;
            temp/=10;
        }
        temp=n;
        int last=0;
        for(int i=0;i<len-1;i++){
            first*=10;
        }
        // System.out.println(first);

        //first/=10;
        last=temp%10;

        int firstd = temp/first;
    
        temp%=first;
        int mid = temp/10;

        int fnd =(last*first)+(mid*10)+(firstd);
        
        // System.out.print(last);
        // System.out.print(mid);
        // System.out.println(firstd);
        System.out.print(fnd);
    }
}