import java.util.Scanner;
public class q28 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Vowels:");
        for(char ch='a';ch<='z';ch++){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                System.err.print(ch+" ");
            }
        }
        System.out.println();
        System.out.println("Consonents:");
        for(char ch='a';ch<='z';ch++){
            if(ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'){
                System.err.print(ch+" ");
            }
        }
    }
}