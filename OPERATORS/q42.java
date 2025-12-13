import java.util.Scanner;
public class q42{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int candies=sc.nextInt();
        int persons=sc.nextInt();
        int share=candies/persons;
        System.out.println("each person share is:"+share);
    }
}
