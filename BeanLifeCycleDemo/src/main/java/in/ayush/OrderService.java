package in.ayush;

import org.springframework.context.annotation.ComponentScans;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;
    public OrderService(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }
    public void orderPlace()
    {
        paymentService.pay();
        System.out.println("Order Placed");
    }
}
