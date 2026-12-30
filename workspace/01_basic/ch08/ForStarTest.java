package ch08;

public class ForStarTest {
    public static void main(String[] args){
        star1();



        // *
        // **
        // ***
        // ****
        // *****


    }

    // *****
    // *****
    // *****
    // *****
    // *****
    static void star1(){
        for(int i=0; i<5; i++){
            for(int k=0; k<5; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
