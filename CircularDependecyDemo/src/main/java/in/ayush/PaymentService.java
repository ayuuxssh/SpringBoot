package in.ayush;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    @Autowired
    private OrderService orderService;
   /* @Autowired*/
//    public PaymentService(OrderService orderService)
//    {
//        this.orderService=orderService;
//    }
    public void pay()
    {
        System.out.println("PaymentDone");

        // yeh kam payment details ko nhii krna chahiye
        /*orderService.orderDetails();*/
    }
}
