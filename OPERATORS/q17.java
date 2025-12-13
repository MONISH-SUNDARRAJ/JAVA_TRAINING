import java.util.Scanner;
public class q17 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	String res=(a>0 && (a&(a-1))==0)
    ?a+" is squareof 2"
    :a+" not not square of 2";
	System.out.print(res);
}}