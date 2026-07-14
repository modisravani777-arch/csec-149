import java.io.*;
import java.util.*;
public class division{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        double x=sc.nextDouble();
        double y=sc.nextDouble();
        double l=0,r=Math.abs(x);
        double ans=0;
        while(r-l>0.0000001){
            double m=(l+r)/2;
            if(m*Math.abs(y)<=Math.abs(x)){
                ans=m;
                l=m;
            }else{
                r=m;
            }
        }
        if((x<0)^(y<0)){
            ans=-ans;
        }
        System.out.printf("%.6f\n",ans);
    }
}