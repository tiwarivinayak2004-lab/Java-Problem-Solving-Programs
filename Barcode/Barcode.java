import java.util.*;

public class Barcode {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int ids=sc.nextInt();
        int arr[]=new int[ids];
        for(int i=0;i<ids;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<ids;i++){
            int n=arr[i];
            int cnt=0;
            while(true){
                int sum=0;
                if(n==0){
                    System.out.println(0);
                    break;
                }
                while(n>0){
                    int a=n%10;
                    sum+=a;
                    n=n/10;
                }
                cnt=cntdig(sum);
                if(cnt==1){
                    System.out.println(sum);
                    break;
                }
                else{
                    n=sum;
                }
            }
        }

    }
    public static int cntdig(int n){
        if(n==0) return 1;
        int cnt=0;
        while(n>0){
            cnt++;
            n=n/10;
        }
        return cnt;
    }
}
