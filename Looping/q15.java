import java.util.Scanner;
public class q15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int fact=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
            fact+=i;
            // System.out.println(fact);
        }
    }
    if(fact==n){
        System.out.print("perfect");
    }else{
        System.out.print("not");
    }
}
}