public class ch19_Breakstatement {
    public static void main(String[] args){
        for(int i=1; i<=10;i++){
            if(i==5){

                System.out.println("This break also for while and do-while");
                break;
            }
            System.out.println(i);

        }
    }
}
