import java.util.*;
public class median {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] nums1 = new int[n1];
        for(int i=0;i<n1;i++){
            nums1[i]=sc.nextInt();
        }
        int n2=sc.nextInt();
        int[] nums2=new int[n2];
        for(int i=0;i<n2;i++) {
            nums2[i]=sc.nextInt();
        }
        int[] ans = new int[n1+n2];
        int i=0,j=0,k=0;
        while(i<n1&&j<n2){
            if(nums1[i]<=nums2[j]){
                ans[k++]=nums1[i++];
            } else{
                ans[k++]=nums2[j++];
            }
        }
        while(i<n1){
            ans[k++]=nums1[i++];
        }
        while(j<n2){
            ans[k++]=nums2[j++];
        }
        int n=ans.length;
        if(n%2==1){
            System.out.println(ans[n/2]);
        } else{
            double median=(ans[n/2-1]+ans[n/2])/2.0;
            System.out.println(median);
        }
    }
}