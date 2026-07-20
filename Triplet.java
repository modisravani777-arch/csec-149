import java.util.*;
class Triplet{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        int max1=a[n-1]*a[n-2]*a[n-3];
        int max2=a[0]*a[1]*a[n-1];
        if(max1>max2){
            System.out.println(a[n-1]+" "+a[n-2]+" "+a[n-3]);
        }
        else{
            System.out.println(a[n-1]+" "+a[1]+" "+a[0]);
        }
    }
}