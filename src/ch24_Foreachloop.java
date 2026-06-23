public class ch24_Foreachloop {
    public static void main(String[] args){
        int[] arr={5,3,2,1,4};
        int key=10;
        boolean found=false;
        for (int num :arr){
            if(num==key){
                found=true;
                break;
            }

        }

        if (found){
            System.out.println("founded");
        }
        else {
            System.out.println("not founded");
        }
    }
}
