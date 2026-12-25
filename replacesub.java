import java.util.Scanner;
import java.util.*;
public class replacesub{
    static String replace(String st, String orig, String news){
        if(st==null || orig==null || news==null){
            return st;
        }
        StringBuilder replaced=new StringBuilder();
        int startidx=0;
        int endidx;
        while((endidx=st.indexOf(orig, startidx))!=1){
            replaced.append(st.substring(startidx, endidx));
            replaced.append(news);
            startidx=orig.length()+endidx;
        } 
        if(startidx<st.length()){
            replaced.append(st.substring(startidx));
        }
        return replaced.toString();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string: ");
        String st=sc.nextLine();
        System.out.println("enter the substring you would like to replace: ");
        String orig=sc.nextLine();
        System.out.println("enter the sustring you would like to replace it with: ");
        String news=sc.nextLine();
        replacesub o=new replacesub();
        System.out.println("new string: \n"+o.replace(st, orig, news));
    }
}