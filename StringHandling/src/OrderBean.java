import java.io.Serial;
import java.io.Serializable;

public class OrderBean implements Serializable {
    @Serial
    private static final long serialVersionUID = -1385886864668516239L;
    private Long orderId;
    private String customerName;
    private String customerEmail;
    private Boolean paid;

    public OrderBean() {
    }

    public Long getOrderId() {
        return orderId;
    }


    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public Boolean getPaid() {
        return paid;
    }


    public void setPaid(Boolean paid) {
        this.paid = paid;
    }
}
