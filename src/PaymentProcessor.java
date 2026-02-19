public class PaymentProcessor {


    public void processPayment(CreditCard creditCard){
        System.out.println("Processing payment process with credit card");
        System.out.println("Card Number: " + creditCard.getCardNumber());
    }

    public void processPayment(PayPal payPal){
        System.out.println("Processing payment process with PayPal");
        System.out.println("PayPal Email: " + payPal.getEmail());
    }

    public void processPayment(Bitcoin bitcoin){
        System.out.println("Processing payment process");
        System.out.println("Transaction ID: " + bitcoin.getTransactionId());
    }
}
