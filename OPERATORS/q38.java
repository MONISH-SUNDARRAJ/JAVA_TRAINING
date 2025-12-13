import java.util.Scanner;
public class q38 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();
        int persons=sc.nextInt();
        int share=amount/persons;
        System.out.println("each person share is:"+share);
    }
}
