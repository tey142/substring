import java.util.Scanner;
public class findsub{
    static boolean findsub(String s1, String s2){
        int idx=s1.indexOf(s2);
        if(idx>=0){
            return true;
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string: ");
        String s1=sc.nextLine();
        System.out.println("enter the substring: ");
        String s2=sc.nextLine();
        findsub o=new findsub();
        if(o.findsub(s1, s2)==true){
            System.out.println(s2+" is a substring of "+s1);
        }
        else{
            System.out.println(s2+" is not a substring of "+s1);
        }
    }
}