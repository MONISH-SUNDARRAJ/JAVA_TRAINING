import java.util.Scanner;
public class q22 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        int a=sc.nextInt();
        int b=sc.nextInt();
            for(int i=0;i<b;i++){
                count+=a;  
            }
        System.out.print(count);
    }
}