import java.util.Scanner;
public class q48 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
	System.out.print("enter the total mangoes: ");
	int totalmangoes=sc.nextInt();
	System.out.print("enter the amount of 1 mango: ");
	int price1=sc.nextInt();
	int free=totalmangoes/4;
	int buyed=totalmangoes-free;
	int topay=buyed*price1;
	System.out.println("total buyed mangoes: "+buyed);
	System.out.print("need to pay: "+topay);
}
}