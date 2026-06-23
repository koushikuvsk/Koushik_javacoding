public class ch20_Randomgame {
    public static void main(String[] args){
        while(true){

            int num=(int) (Math.random()*10+1);
            if (num==5)
                break;
            if(num %4==0) {
                System.out.println("k");
                continue;
            }

            System.out.println(num +" ");
        }

    }
}
