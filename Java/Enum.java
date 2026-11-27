enum OrderStatus{
    PLACED,CONFIRMED,SHIPPED,DELIVERED;
}

public class Enum {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;
        for(OrderStatus s: OrderStatus.values()){
            System.out.println(s);
        }
        switch(status){
            case PLACED:
                System.out.println("Your Order is Placed.");
                break;
            case CONFIRMED:
                System.out.println("Your Order is Confirmed.");
                break;
            case SHIPPED:
                System.out.println("Your Order is Shipped.");
                break;
            case DELIVERED:
                System.out.println("Your Order is Delivered.");
                break;
        }
    }
}
