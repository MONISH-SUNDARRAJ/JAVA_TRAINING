import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the roll no: ");
        int num=sc.nextInt();
        sc.nextLine();
        System.out.print("enter the name: ");
        String str=sc.nextLine();
        System.out.println("Roll No:"+num+"\n" +"Name:"+str);
    }
}