package entity;

public class StandardRoom extends Room {
    public StandardRoom(String id) {
        super(id, "标准间", 199);
    }

    public void show() {
        String cust = customer != null ? customer.getName() : "无";
        String phone = customer != null ? customer.getPhone() : "无";
        System.out.println(roomId + " | 标准间 | 199元/晚 | " + status + " | 顾客:" + cust + " | 电话:" + phone + " | " + bookDays + "晚 | 配置：单人床/双人床、独立卫浴、空调、电视");
    }
}