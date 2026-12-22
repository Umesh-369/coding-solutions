import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int t=s.nextInt();
        while(t-->0){
           String str=s.next();
           StringBuilder sb=new StringBuilder(str);
           int n=str.length();
           if(sb.charAt(n-2)=='u' && sb.charAt(n-1)=='s'){
               sb.setCharAt(n-2,'i');
               sb.deleteCharAt(n-1);
           }
           System.out.println(sb.toString());
        }
    }
}