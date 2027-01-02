package in.ayush;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Lazy
public class CartService {
Map<Integer,String> mp;
    public CartService()
    {
        mp = new HashMap<>();
        System.out.println("CartService constructor is called");
    }
    public void addToCart()
    {
        System.out.println("Added to Cart");
    }
// Helps to run anything which we want to call before calling any methods
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initialization callbacks");
//     mp.put(1,"Aayush");
//     mp.put(2,"Avinash");
//    }
    public void start()
    {
        System.out.println("Initialization callbacks");
      mp.put(1,"Aayush");
    mp.put(2,"Avinash");
    }
      @PostConstruct
    public void start2()
    {
        System.out.println("Initialization callbacks");
        mp.put(1,"Aayush");
        mp.put(2,"Avinash");
    }
    public String getValue(int key)
    {
        return mp.get(key);
    }

//    @Override
//    public void destroy() throws Exception {
//        System.out.println("Bean is getting destroyed");
//    }
    @PreDestroy
    public void stop()
    {
        System.out.println("Bean is getting destroyed");
    }
}
