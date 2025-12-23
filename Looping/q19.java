import java.util.Scanner;
public class q19 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int len=0;
        int n=sc.nextInt();
        int temp=n;
        int sq=n*n;
        int tem=sq;
        while(temp>0){
            len++;
            temp/=10;
        }
        if(len<=2){
            n%=10;
            sq%=10;
        }else{
            n%=100;
            sq%=100;
        }
        if(sq==n){
            System.out.print("automorphic");
        }else{
            System.out.print("not automorphic");
        }
    }
}
