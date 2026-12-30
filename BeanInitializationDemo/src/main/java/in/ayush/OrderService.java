package in.ayush;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

public class OrderService {
    private PaymentService paymentService;
    public OrderService(@Lazy PaymentService paymentService)
    {
        this.paymentService=paymentService;
        System.out.println("OrderService Created");
    }

}
