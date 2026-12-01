package com.mycompany.ooprproj1;

abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        if (trackingNumber != null && !trackingNumber.trim().isEmpty()) {
            this.trackingNumber = trackingNumber;
        }
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        if (baseFee >= 0) {
            this.baseFee = baseFee;
        }
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        if (baseFee >= 0) {
            this.baseFee = baseFee;
        }
    }

    public double getExpressSurcharge() {
        return expressSurcharge;
    }

    public void setExpressSurcharge(double expressSurcharge) {
        if (expressSurcharge >= 0) {
            this.expressSurcharge = expressSurcharge;
        }
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

public class DeliveryDemo {
    public static void main(String[] args) {
        Delivery d1 = new StandardDelivery("D101", 80.00);
        Delivery d2 = new ExpressDelivery("D102", 80.00, 50.00);

        System.out.printf("%s | Standard | PHP %,.2f%n", 
                d1.getTrackingNumber(), d1.calculateFee());

        ExpressDelivery express = (ExpressDelivery) d2;
        System.out.printf("%s | Express | PHP %,.2f (PHP %.0f base fee plus PHP %.0f surcharge)%n", 
                d2.getTrackingNumber(), d2.calculateFee(),
                express.getBaseFee(), express.getExpressSurcharge());
    }
}