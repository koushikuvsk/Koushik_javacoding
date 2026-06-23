import java.util.Scanner;

public class ch22_Arrayinputandoputput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[6];

        for (int i= 0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        //o/p loop
        for (int i=0;i<arr.length;i++){

            System.out.println("at index = " + i +  " value = " + arr[i]);


        }

    }
}
