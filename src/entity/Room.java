package entity;

import util.Ansi;

public class Room {
    protected String roomId; // 房间号
    protected String type; // 房间类型
    protected double price; // 房间价格
    protected String status; // 房间状态
    protected Customer customer; // 顾客
    protected int bookDays; // 预订天数
    protected boolean checkedIn; // 是否入住
    protected String checkInTime; // 入住时间
    protected String checkOutTime; // 退房时间
    protected String[][] history; // 订单历史
    protected int historyCount; // 订单历史数量

    public Room(String roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.status = "空闲";
        this.customer = null;
        this.bookDays = 0;
        this.checkedIn = false;
        this.checkInTime = "";
        this.checkOutTime = "";
        this.history = new String[100][5];
        this.historyCount = 0;
    }

    public boolean book(Customer c, int days) {
        if (c == null) {
            System.out.println(Ansi.RED + "顾客不能为空" + Ansi.RESET);
            return false;
        }
        if (!c.validate())
            return false;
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

    public boolean maintain() {
        // 维护
        if (!status.equals("空闲")) {
            System.out.println(Ansi.RED + "房间" + roomId + "当前是" + status + "状态，不能维护" + Ansi.RESET);
            return false;
        }

        status = "维护";
        System.out.println(Ansi.YELLOW + "房间" + roomId + "已设为维护状态" + Ansi.RESET);
        return true;
    }

    public boolean restore() {
        // 恢复
        if (!status.equals("维护")) {
            System.out.println(Ansi.RED + "房间" + roomId + "没在维护，不用恢复" + Ansi.RESET);
            return false;
        }

        status = "空闲";
        System.out.println(Ansi.GREEN + "房间" + roomId + "恢复可用了" + Ansi.RESET);
        return true;
    }

    public boolean cancelBook() {
        // 取消预订
        if (!status.equals("已预订")) {
            System.out.println(Ansi.RED + "没法取消预订" + Ansi.RESET);
            return false;
        }
        if (checkedIn) {
            System.out.println(Ansi.RED + "已经入住了，不能取消预订" + Ansi.RESET);
            return false;
        }

        status = "空闲";
        customer = null;
        bookDays = 0;
        System.out.println(Ansi.GREEN + "房间" + roomId + "的预订取消了" + Ansi.RESET);
        return true;
    }

    public boolean checkin() {
        // 入住
        if (!status.equals("已预订")) {
            System.out.println(Ansi.RED + "没法办理入住" + Ansi.RESET);
            return false;
        }
        if (checkedIn) {
            System.out.println(Ansi.RED + "已经入住了" + Ansi.RESET);
            return false;
        }

        status = "入住";
        checkedIn = true;
        checkInTime = java.time.LocalDateTime.now().toString().substring(0, 19);
        System.out.println(Ansi.GREEN + "欢迎" + customer.getName() + "入住房间" + roomId + Ansi.RESET);
        System.out.println(Ansi.CYAN + "入住时间：" + checkInTime + Ansi.RESET);
        return true;
    }

    public double checkout() {
        // 退房
        if (!status.equals("入住")) {
            System.out.println(Ansi.RED + "没法退房" + Ansi.RESET);
            return 0;
        }

        double total = price * bookDays;
        if (customer != null && customer.isVip()) {
            total *= customer.getDiscount();
        }

        checkOutTime = java.time.LocalDateTime.now().toString().substring(0, 19);

        if (historyCount < history.length && customer != null) {
            history[historyCount][0] = customer.getName();
            history[historyCount][1] = customer.getPhone();
            history[historyCount][2] = checkInTime;
            history[historyCount][3] = checkOutTime;
            history[historyCount][4] = String.valueOf(total);
            historyCount++;
        }

        String vipInfo = customer != null && customer.isVip() ? Ansi.YELLOW + "(VIP折扣)" + Ansi.RESET : "";
        System.out.println(
                Ansi.GREEN + "退房成功！房间" + roomId + "，住了" + bookDays + "晚，共" + total + "元 " + vipInfo + Ansi.RESET);

        status = "空闲";
        customer = null;
        bookDays = 0;
        checkedIn = false;
        checkInTime = "";
        checkOutTime = "";

        return total;
    }

    public void show() {
        // 显示房间信息
        String custName = "无";
        String custPhone = "无";
        if (customer != null) {
            custName = customer.getName();
            custPhone = customer.getPhone();
        }

        String color = Ansi.GREEN;
        if (status.equals("已预订"))
            color = Ansi.YELLOW;
        if (status.equals("入住"))
            color = Ansi.BLUE;
        if (status.equals("维护"))
            color = Ansi.RED;

        String info = String.format("%s%s%s | %s | %s%.1f%s元/晚 | %s%s%s | 顾客:%s | 电话:%s | %d晚",
                Ansi.CYAN, roomId, Ansi.RESET, type,
                Ansi.MAGENTA, price, Ansi.RESET,
                color, status, Ansi.RESET,
                custName, custPhone, bookDays);

        System.out.println(info);
    }

    public String getRoomId() {
        return roomId;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getBookDays() {
        return bookDays;
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public int getHistoryCount() {
        return historyCount;
    }

    public String[][] getHistory() {
        return history;
    }
}