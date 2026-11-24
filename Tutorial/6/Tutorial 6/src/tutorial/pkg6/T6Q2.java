package tutorial.pkg6;

public class T6Q2 {
    
    static void DecreasingOrder(int a, int b, int c) {
        if (a > b && a > c) {
            System.out.print(a + ", ");
            if(b>c){
                System.out.print(b + ", ");
                System.out.println(c +", ");
            }else{
                System.out.print(c + ", ");
                System.out.println(b +", ");                
            }
        } else if (b > a && b > c) {
            System.out.print(b + ", ");
            if(a>c){
                System.out.print(a + ", ");
                System.out.println(c +", ");
            }else{
                System.out.print(c + ", ");
                System.out.println(a +", ");                
            }
        } else {
            System.out.print(c + ", ");
            if(b>a){
                System.out.print(b + ", ");
                System.out.println(a +", ");
            }else{
                System.out.print(a + ", ");
                System.out.println(b +", ");                
            }
        }
    }  
    
    public static void main(String[] args) {
        DecreasingOrder(1,2,3);
    }
}
