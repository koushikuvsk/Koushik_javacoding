import java.util.Scanner;

public class ch16_Forloopproblem {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int maxvalue= Integer.MIN_VALUE;
        for (int i=1; i<=n;i++){
            int current= sc.nextInt();
            maxvalue=Math.max(current,maxvalue);
        }

        System.out.println("maximun value is : " + maxvalue);



    }
}
