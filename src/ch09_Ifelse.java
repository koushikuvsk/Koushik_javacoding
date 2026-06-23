import java.util.Scanner;
public class ch09_Ifelse {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

       long l=sc.nextLong();

        if (l>0){
            System.out.println("Positive Number");

        }

        else if(l<0){
            System.out.println("negative number");

        }

        else{
            System.out.println("value is zero");
        }


    }
}
