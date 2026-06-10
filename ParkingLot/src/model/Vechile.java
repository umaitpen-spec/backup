package model;


import strategy.Payment.PaymentStrategy;

import java.time.LocalDate;

public abstract class Vechile {
    private String vechileNo;
    private VechileType vType;

    private double totAmt;
    private PaymentStrategy paymentType;

    public Vechile(String vechileNo, VechileType vType) {
        this.vechileNo = vechileNo;
        this.vType = vType;
        this.totAmt = 0;
        this.paymentType = null;
    }
}
