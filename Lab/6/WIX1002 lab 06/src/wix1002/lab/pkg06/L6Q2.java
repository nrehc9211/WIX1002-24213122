package wix1002.lab.pkg06;

public class L6Q2 {
    public static void main(String[] args) {
        int size = 5;

     
        System.out.println("Triangle:");
        for (int i = 1; i <= size; i++) {
            multiPrint(size - i, ' ');       
            multiPrint(2 * i - 1, '*');     
            System.out.println();           
        }

        System.out.println(); 

  
        System.out.println("Diamond:");
       
        for (int i = 1; i <= size; i++) {
            multiPrint(size - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }
     
        for (int i = size - 1; i >= 1; i--) {
            multiPrint(size - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }
    }

  
    public static void multiPrint(int n, char c) {
        for (int i = 0; i < n; i++) {
            System.out.print(c);
        }
    }
}
