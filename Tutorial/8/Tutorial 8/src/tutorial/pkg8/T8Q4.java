package tutorial.pkg8;

class Payment {
    private double amount;
    private String chequeNumber;
    private String cardName;
    private String cardType;
    private String expirationDate;
    private String validationCode;

    public Payment(double amount) {
        this.amount = amount;
    }

    public Payment(double amount, String chequeNumber) {
        this.amount = amount;
        this.chequeNumber = chequeNumber;
    }

    public Payment(double amount, String cardName, String cardType, String expirationDate, String validationCode) {
        this.amount = amount;
        this.cardName = cardName;
        this.cardType = cardType;
        this.expirationDate = expirationDate;
        this.validationCode = validationCode;
    }
}

public class T8Q4 {

    Payment cashPayment = new Payment(100.0);
    Payment chequePayment = new Payment(200.0, "123456");   
    Payment cardPayment = new Payment(300.0, "John Doe", "Visa", "12/25", "123");

}
