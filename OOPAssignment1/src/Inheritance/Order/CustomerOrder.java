package Inheritance.Order;

import java.time.LocalDate;

public class CustomerOrder {
    private int custId;
    private String custName;
    private LocalDate orderDate;

    public CustomerOrder(int custId, String custName, LocalDate orderDate) {
        this.custId = custId;
        this.custName = custName;
        this.orderDate = orderDate;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }
}
