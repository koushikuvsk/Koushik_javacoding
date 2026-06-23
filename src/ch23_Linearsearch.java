import java.util.Scanner;

public class ch23_Linearsearch {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] linear=new int[n];
        for(int i =0;i<linear.length;i++){
            linear[i]=sc.nextInt();
        }

        int key=sc.nextInt();

        int ans=-1;

        /*for (int i=0;i<linear.length;i++){
            if(linear[i]==key){
                ans=i;
                break;
            }


        }*/

        for(int i =n-1;i>=0;i--){
            if(linear[i]==key){
                ans=i;
                        break;
            }
        }

        System.out.println(ans);
    }

}
