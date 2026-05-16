package service;

import entity.Room;
import entity.Customer;
import util.Ansi;

public class HotelService {
    private Room[] rooms;
    private int count;
    private double income;

    public HotelService() {
        rooms = new Room[50];
        count = 0;
        income = 0;
    }

    public void addRoom(Room room) {
        if (count >= rooms.length)
            return;
        rooms[count] = room;
        count++;
    }

    public void showAllRooms() {
        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    🏠 所有房间列表" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        if (count == 0) {
            System.out.println(Ansi.YELLOW + "  暂无房间数据" + Ansi.RESET);
            return;
        }
        for (int i = 0; i < count; i++) {
            rooms[i].show();
        }
    }

    public void showRoomsByStatus(String status) {
        // 显示指定状态的房间
        String icon = "🔘";
        String statusColor = Ansi.WHITE;
        if (status.equals("空闲")) {
            icon = "🟢";
            statusColor = Ansi.GREEN;
        }
        if (status.equals("已预订")) {
            icon = "🟡";
            statusColor = Ansi.YELLOW;
        }
        if (status.equals("入住")) {
            icon = "🔵";
            statusColor = Ansi.BLUE;
        }
        if (status.equals("维护")) {
            icon = "🔴";
            statusColor = Ansi.RED;
        }

        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    " + icon + " " + statusColor + status + "房间" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getStatus().equals(status))
                continue;
            rooms[i].show();
            found = true;
        }
        if (!found) {
            System.out.println(Ansi.YELLOW + "  暂无" + status + "状态的房间" + Ansi.RESET);
        }
    }

    public void showRoomsByType(String type) {
        // 房间类型
        String icon = "🏠";
        if (type.equals("VIP套房"))
            icon = "⭐";
        if (type.equals("豪华套房"))
            icon = "💎";

        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    " + icon + " " + type + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getType().equals(type))
                continue;
            rooms[i].show();
            found = true;
        }
        if (!found) {
            System.out.println(Ansi.YELLOW + "  暂无" + type + "类型的房间" + Ansi.RESET);
        }
    }

    public void maintainRoom(String roomId) {
        // 维护房间
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            rooms[i].maintain();
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void restoreRoom(String roomId) {
        // 恢复房间
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            rooms[i].restore();
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void bookRoom(String roomId, String name, String phone, int days) {
        // 预订房间
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            Customer c = new Customer(name, phone);
            rooms[i].book(c, days);
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void bookRoomVIP(String roomId, String name, String phone, int days) {
        // 预订VIP套房
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            Customer c = new Customer(name, phone, true, 0.85);
            rooms[i].book(c, days);
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void cancelBook(String roomId) {
        // 取消预订
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            rooms[i].cancelBook();
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void checkIn(String roomId) {
        // 入住
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            rooms[i].checkin();
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void checkOut(String roomId) {
        // 退房
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            double money = rooms[i].checkout();
            if (money > 0)
                income += money;
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void checkOutVIP(String roomId) {
        checkOut(roomId);
    }

    public void searchByCustomer(String name) {
        // 查询顾客
        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    🔍 查询顾客：" + name + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);

        boolean found = false;
        for (int i = 0; i < count; i++) {
            Customer c = rooms[i].getCustomer();
            if (c == null)
                continue;
            if (!c.getName().equals(name))
                continue;
            rooms[i].show();
            found = true;
        }
        if (!found) {
            System.out.println(Ansi.YELLOW + "  未找到顾客" + name + Ansi.RESET);
        }
    }

    public void showStats() {
        int free = 0, booked = 0, in = 0, maintain = 0, hist = 0;
        for (int i = 0; i < count; i++) {
            String s = rooms[i].getStatus();
            if (s.equals("空闲"))
                free++;
            if (s.equals("已预订"))
                booked++;
            if (s.equals("入住"))
                in++;
            if (s.equals("维护"))
                maintain++;
            hist += rooms[i].getHistoryCount();
        }
        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    📊 酒店运营统计" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println("  🏨 总房间数：" + count);
        System.out.println("  🟢空闲:" + free + "  🟡预订:" + booked + "  🔵入住:" + in + "  🔴维护:" + maintain);
        System.out.println("  💰 总营收：" + income + "元");
        System.out.println("  📜 历史记录：" + hist + "条");
    }

    public void showAllHistory() {
        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    📜 入住历史记录" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println("  房间号   姓名    电话      入住时间              退房时间              金额");

        boolean found = false;
        for (int i = 0; i < count; i++) {
            Room r = rooms[i];
            String[][] h = r.getHistory();
            int hc = r.getHistoryCount();
            for (int j = 0; j < hc; j++) {
                System.out.println("  " + r.getRoomId() + "    " + h[j][0] + "    " + h[j][1] + "    " + h[j][2]
                        + "    " + h[j][3] + "    " + Ansi.MAGENTA + h[j][4] + "元" + Ansi.RESET);
                found = true;
            }
        }
        if (!found) {
            System.out.println(Ansi.YELLOW + "  暂无历史记录" + Ansi.RESET);
        }
    }

    public void showRoomHistory(String roomId) {
        for (int i = 0; i < count; i++) {
            if (!rooms[i].getRoomId().equals(roomId))
                continue;
            Room r = rooms[i];
            String[][] h = r.getHistory(); // 入住记录
            int hc = r.getHistoryCount(); // 入住记录数

            System.out.println();
            System.out.println(Ansi.CYAN
                    + "─────────────────────────────────────────────────────────────────────────────" + Ansi.RESET);
            System.out.println(Ansi.CYAN + "                    🏠 房间" + roomId + "历史记录" + Ansi.RESET);
            System.out.println(Ansi.CYAN
                    + "─────────────────────────────────────────────────────────────────────────────" + Ansi.RESET);
            System.out.println("  姓名    电话      入住时间              退房时间              金额");

            if (hc == 0) {
                System.out.println(Ansi.YELLOW + "  暂无入住记录" + Ansi.RESET);
                return;
            }
            for (int j = 0; j < hc; j++) {
                System.out.println("  " + h[j][0] + "    " + h[j][1] + "    " + h[j][2] + "    " + h[j][3] + "    "
                        + Ansi.MAGENTA + h[j][4] + "元" + Ansi.RESET);
            }
            return;
        }
        System.out.println(Ansi.RED + "找不到房间" + roomId + Ansi.RESET);
    }

    public void autoAssign(String name, String phone, int days, String type) {
        // 自动分配房间
        Room selected = null;
        double minPrice = 9999;
        for (int i = 0; i < count; i++) {
            Room r = rooms[i];
            if (!r.getStatus().equals("空闲"))
                continue;
            if (!r.getType().equals(type))
                continue;
            if (r.getPrice() >= minPrice)
                continue;
            minPrice = r.getPrice();
            selected = r;
        }
        if (selected == null) {
            System.out.println(Ansi.RED + "没有可用的" + type + "了" + Ansi.RESET);
            return;
        }
        Customer c = new Customer(name, phone);
        selected.book(c, days);
    }

    public void autoAssignVIP(String name, String phone, int days, String type) {
        // 自动分配VIP房间
        Room selected = null;
        double minPrice = 9999;
        for (int i = 0; i < count; i++) {
            Room r = rooms[i];
            if (!r.getStatus().equals("空闲"))
                continue;
            if (!r.getType().equals(type))
                continue;
            if (r.getPrice() >= minPrice)
                continue;
            minPrice = r.getPrice();
            selected = r;
        }
        if (selected == null) {
            System.out.println(Ansi.RED + "没有可用的" + type + "了" + Ansi.RESET);
            return;
        }
        Customer c = new Customer(name, phone, true, 0.85);
        selected.book(c, days);
    }
}