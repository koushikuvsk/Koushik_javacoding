import java.util.Scanner;

public class ch13_Logicaland {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        String citizenship=sc.next();

        if(age>=18 & citizenship.equals("indian")){
            System.out.println("person can vote");
        }

        else {
            System.out.println("person cannot vote");
        }


    }
}
