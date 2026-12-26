package enumtest;

public class EnumTest1 {
    public static void main(String[] args) {
        OrderState o = OrderState.PAYMENT_PENDING;
        System.out.println(o.getName());
        switch(o){
            case PAYMENT_PENDING->System.out.println("待支付");
            case PROCESSING->System.out.println("处理中");
            case PAYMENT_SUCCESS->System.out.println("支付成功");
            case PAYMENT_FAILED->System.out.println("支付失败");
            case CANCELLED->System.out.println("已取消");
            case COMPLETED->System.out.println("已完成");
        }
        System.out.println(o);
    }
}
