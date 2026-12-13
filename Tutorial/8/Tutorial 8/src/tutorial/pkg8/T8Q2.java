package tutorial.pkg8;


class Digit {
    private int value;

    Digit(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

        public int digitMultiplication(int value){
        int product = 1;
        while (value > 0) {
            int digit = value % 10;
            displayDigit(digit);
            product *= digit;
            value /= 10;
        }
        return product;
    }

    public void displayDigit(int digit) {
        System.out.println("Digit: " + digit % 10);
    }
}
public class T8Q2 {

    public static void main(String[] args) {
        Digit digit = new Digit(1345);
        System.out.println("Product of digits: " + digit.digitMultiplication(digit.getValue()));

        Digit tester = new Digit(4567);
        System.out.println("Product of digits: " + tester.digitMultiplication(tester.getValue()));
    }

}
