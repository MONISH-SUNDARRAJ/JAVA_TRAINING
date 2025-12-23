import java.util.Scanner;
public class q13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int square=0;
        for(int i=0;i<=n;i++){
            if(i*i==n){
                System.out.print("perfect square");
                return;
            }
        }
        
            System.out.print("not perfect square");
    }
}