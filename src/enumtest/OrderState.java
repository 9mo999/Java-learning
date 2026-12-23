package enumtest;

public enum OrderState {
    PAYMENT_PENDING("待支付"),
    PROCESSING("处理中"),
    PAYMENT_SUCCESS("支付成功"),
    PAYMENT_FAILED("支付失败"),
    CANCELLED("已取消"),
    COMPLETED("已完成");
    private String name;



    OrderState(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }


}
