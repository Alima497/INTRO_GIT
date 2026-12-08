abstract  class PaymentProcess {
    private String merchant_id;
    public PaymentProcess(String merchant_id) {
        this.merchant_id=merchant_id;

    }

    public abstract boolean processPayment (double amount) ;
    public String getMerchantID() {
        return merchant_id;
    }
}

class CreditCardPayment extends PaymentProcess {
    private String cardNumber;
    private String CCV;
    public CreditCardPayment (String merchant_Id, String cardNumber, String CCV ) {
        super (merchant_Id) ;
        this.cardNumber = cardNumber;
        this.CCV = CCV;

    }
    public boolean processPayment  (double amount ) {
        if ( cardNumber.length() == 16 && cardNumber.matches("\\d{16} ")) {
            System.out.println("Credit Card: Payment successful - $ " + amount) ;
            return true ;
        } else {
            System.out.println("Credit card : Invalid card number");
            return false;
        }
    }
}

class PayPalPayment extends PaymentProcess {
    private String emailAddress;
    public PayPalPayment (String merchant_Id, String emailAddress) {
        super (merchant_Id);
        this.emailAddress= emailAddress;
    }
    public boolean processPayment (double amount ) {
        if ( emailAddress.contains ("@") && emailAddress.contains(".")) {
            System.out.println("PayPalPayment: Payment successful $  "+amount);
            return true;
            } else {
            System.out.println("PayPal: Invalid email Address");
            return false;
        }
    }
}
class CryptoPayment extends PaymentProcess {
    private String walletAddress;
    public CryptoPayment(String merchant_Id, String walletAddress) {
        super(merchant_Id);
        this.walletAddress = walletAddress;
    }
    public boolean processPayment(double amount) {
        if (walletAddress.startsWith("0x")) {
            System.out.println("Crypto: Payment successful - $" + amount);
            return true;
        } else {
            System.out.println("Crypto: Invalid wallet address");
            return false;
        }
    }
}

public class Main2 {
    public static void main(String[] args) {
        PaymentProcess[] paymentQueue = {
                new CreditCardPayment("M123", "1234567890123456", "123"),
                new PayPalPayment("M123", "user@gmail.com"),
                new CryptoPayment("M123", "0x123456789ABC")
        };
        for (PaymentProcess payment : paymentQueue) {
            payment.processPayment(250.00);
        }
        System.out.println("\nMerchant ID: " +
                paymentQueue[0].getMerchantID());

        System.out.println("\nTesting Abstract Class:");
//        PaymentProcess p = new PaymentProcess("M123");
    }
}
