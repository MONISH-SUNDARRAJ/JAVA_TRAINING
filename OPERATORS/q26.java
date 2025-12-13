import java.util.Scanner;
public class q26 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double f=sc.nextDouble();
        double c=(f-32)/1.8;
        System.out.printf("fahrenheit of %.2f is the celcius of%.2f",f,c);
    }}