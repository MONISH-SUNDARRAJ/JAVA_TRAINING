import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the s/o: ");
        String so = sc.nextLine();
        System.out.print("Enter the door no: ");
        String dn = sc.nextLine();
        System.out.print("Enter the Address: ");
        String add = sc.nextLine();
        System.out.print("Enter the district: ");
        int dis = sc.nextInt();
        System.out.print("Enter the state: ");
        String st = sc.nextLine();
        System.out.print("your address: "+"\n"+so+"\n"+add+"\n"+dn+"\n"+dis+"\n"+st);
    }
}