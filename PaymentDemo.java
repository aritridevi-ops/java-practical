class Payment {
    void pay() {
        System.out.println("Payment Done");
    }
}

class Cash extends Payment {
    void pay() {
        System.out.println("Cash Payment");
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment p = new Cash();
        p.pay();
    }
}