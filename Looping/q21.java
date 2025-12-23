import java.util.Scanner;
public class q21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
        if(Math.pow(3,i)==n){
            System.out.print("power of 3");
            return;
        }else if(Math.pow(3,i)>n){
            System.out.print("not pow of 3");
            return;
        }
    }
}}
