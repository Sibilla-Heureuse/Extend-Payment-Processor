public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        CreditCard creditCard = new CreditCard("1234-5678-9012-3456");
        PayPal payPal = new PayPal("user@email.com");
        Bitcoin bitcoin = new Bitcoin("BTC-987654321");


        processor.processPayment(creditCard);
        processor.processPayment(payPal);
        processor.processPayment(bitcoin);
    }
}
