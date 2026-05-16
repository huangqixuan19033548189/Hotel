package entity;

public class LuxuryRoom extends Room {
  public LuxuryRoom(String id) {
        super(id, "豪华套房", 599);
    }

public void show() {
        String cust = customer != null ? customer.getName() : "无";
        String phone = customer != null ? customer.getPhone() : "无";
        System.out.println(roomId + " | 豪华套房 | 599元/晚 | " + status + " | 顾客:" + cust + " | 电话:" + phone + " | " + bookDays + "晚 | 配置：总统床、独立书房+客厅、按摩浴缸、24小时管家、免费接送");
    }
}