package cglib;

public class OrderServiceImpl {
    public void createOrder(String product) {
        System.out.println("创建订单: " + product);
    }

    public String getOrderStatus(int orderId) {
        return "订单状态: 已发货";
    }
}
