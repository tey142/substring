import java.util.Scanner;
public class findsubfreq{
    static int find(String s1, String s2){
        int count=0;
        int idx=0;
        while(idx>=0){
            idx=s1.indexOf(s2, idx);
            if(idx>=0){
                count++;
                idx+=s2.length();
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        findsubfreq o=new findsubfreq();
        System.out.println("enter the string: ");
        String s1=sc.nextLine();
        System.out.println("enter the substring to see how often it occurs:");
        String s2=sc.nextLine();
        System.out.println(s2+" occurs in "+s1+" "+o.find(s1, s2)+" times");
    }
}