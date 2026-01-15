package annotation;

@MyComponent("orderService")
public class OrderService {
    public void processOrder() {
        System.out.println("주문 처리 중...");
    }
}