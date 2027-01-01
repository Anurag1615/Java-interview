package org.example.Adapter;

// Target Interface
interface PaymentProcess {

    double pay(double amount);
}

// Existing third-party provider
class Euronet {

    public double doPayment(double amountInRs) {

        System.out.println("Euronet payment: " + amountInRs + " Rs");

        return amountInRs;
    }
}

// New third-party provider
class Juspay {

    public int makePayment(int amountInPaisa) {

        System.out.println("Juspay payment: " + amountInPaisa + " Paise");

        return amountInPaisa;
    }
}

// Euronet Adapter
class EuronetAdapter implements PaymentProcess {

    private final Euronet euronet;

    public EuronetAdapter(Euronet euronet) {
        this.euronet = euronet;
    }

    @Override
    public double pay(double amount) {

        return euronet.doPayment(amount);
    }
}

// Juspay Adapter
class JuspayAdapter implements PaymentProcess {

    private final Juspay juspay;

    public JuspayAdapter(Juspay juspay) {
        this.juspay = juspay;
    }

    @Override
    public double pay(double amount) {

        // Convert rupees into paise
        int amountInPaisa = (int) Math.round(amount * 100);

        // Call Juspay
        int response = juspay.makePayment(amountInPaisa);

        // Convert paise into rupees
        return (double) response / 100;
    }
}

// Client
public class Main2 {

    public static void main(String[] args) {

        // Before migration
        PaymentProcess payment = new EuronetAdapter(new Euronet());

        System.out.println(payment.pay(10000));

        // After migration
        payment = new JuspayAdapter(new Juspay());

        System.out.println(payment.pay(10000));
    }
}