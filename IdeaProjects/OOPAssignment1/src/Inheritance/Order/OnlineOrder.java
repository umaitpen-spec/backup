package Inheritance.Order;

import java.time.LocalDate;

public class OnlineOrder extends CustomerOrder {
    private String address;
    private String trackingNum;
    private TrackingStatus tStatus;

    public OnlineOrder(int custId, String custName, LocalDate orderDate, String address, TrackingStatus tStatus) {
        super(custId, custName, orderDate);
        this.address = address;
        this.tStatus = tStatus;
    }

    public void calculateDeliveryTime()
    {
        //this.address = "";
        this.settStatus(TrackingStatus.INPROGRESS);
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public TrackingStatus gettStatus() {
        return tStatus;
    }

    public void settStatus(TrackingStatus tStatus) {
        this.tStatus = tStatus;
    }
}
