import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int t=s.nextInt();
        while(t-->0){
            String str=s.next();
            int n=str.length();
            boolean hasNext=false;
            for(int i=0;i<n-1;i++){
                if(str.charAt(i)==str.charAt(i+1)){
                    hasNext=true;
                    break;
                }
            }
            if(hasNext){
                System.out.println(1);
            }
            else{
                System.out.println(n);
            }
        }
    }
}