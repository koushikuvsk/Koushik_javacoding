import java.util.Scanner;
public class ch12_Terneryoperator {
    public static void main(String [] args){

        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();

        String answer= num % 2==0 ? "even": "odd";

        System.out.println(answer);

    }
}
