import java.util.Scanner;
public class q49 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
	System.out.print("enter the total pens: ");
	int totalpen=sc.nextInt();
	System.out.print("enter the amount of 1 pen: ");
	int price1=sc.nextInt();
	int group=totalpen/5;
    int free=group*2;
	int buyed=totalpen-free;
	int topay=buyed*price1;
	System.out.println("total buyed pens: "+buyed);
	System.out.print("need to pay: "+topay);
}
}