package entity;

import util.Ansi;

public class VIPRoom extends Room {
    public VIPRoom(String id) {
        super(id, "VIP套房", 299);
    }

    public void show() {
        String cust = customer != null ? customer.getName() : "无";
        String phone = customer != null ? customer.getPhone() : "无";
        System.out.println(roomId + " | VIP套房 | 299元/晚 | " + status + " | 顾客:" + cust + " | 电话:" + phone + " | "
                + bookDays + "晚 | 配置：大床、独立客厅、浴缸、免费早餐、专属服务");
    }

    @Override
    public boolean book(Customer c, int days) {
        if (c == null) {
            System.out.println(Ansi.RED + "顾客不能为空" + Ansi.RESET);
            return false;
        }

        if (!c.validate()) {
            return false;
        }
        if (!c.isVip()) {
            System.out.println(Ansi.RED + "非VIP顾客不能预订VIP套房" + Ansi.RESET);
            return false;
        }
        if (days <= 0) {
            System.out.println(Ansi.RED + "预订天数必须大于0" + Ansi.RESET);
            return false;
        }
        if (!status.equals("空闲")) {
            System.out.println(Ansi.RED + "房间" + roomId + "现在是" + status + "状态，没法预订" + Ansi.RESET);
            return false;
        }

        this.customer = c;
        this.bookDays = days;
        this.status = "已预订";

        double total = price * days * c.getDiscount();
        String vipInfo = "";
        if (c.isVip()) {
            vipInfo = Ansi.YELLOW + "[VIP" + (int) (c.getDiscount() * 100) + "折]" + Ansi.RESET;
        }

        System.out.println(Ansi.GREEN + "预订成功！房间" + roomId + "(" + type + ")，" + days + "晚，" + price + "元/晚，合计" + total
                + "元 " + vipInfo + Ansi.RESET);
        return true;
    }

}