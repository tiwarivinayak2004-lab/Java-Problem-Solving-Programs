import java.util.*;

public class ATM {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int req=sc.nextInt();
        int arr[]=new int[req];
        for(int i=0;i<req;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<req;i++){
            int amt=arr[i];
            if((amt%100!=0) || (amt>20000)){
                System.out.println("Invalid Amount");
                continue;
            }
            int five=0;
            int two=0;
            int one=0;
            while(amt>0){
                if(amt>=500){
                    five+=1;
                    amt-=500;
                }
                else if(amt<500 && amt>=200){
                    two+=1;
                    amt-=200;
                }
                else{
                    one+=1;
                    amt-=100;
                }
            }
            System.out.println("500:"+five+" 200:"+two+" 100:"+one);
        }
    }
}
