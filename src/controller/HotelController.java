package controller;

import entity.LuxuryRoom;
import entity.StandardRoom;
import entity.VIPRoom;
import service.HotelService;
import util.Ansi;
import util.OllamaClient;

import java.util.Scanner;

public class HotelController {
    private HotelService service;
    private Scanner sc;

    public HotelController(HotelService service) {
        this.service = service;
        this.sc = new Scanner(System.in);
        initRooms();
    }

    private void initRooms() {
        service.addRoom(new StandardRoom("101"));
        service.addRoom(new StandardRoom("102"));
        service.addRoom(new StandardRoom("103"));
        service.addRoom(new StandardRoom("104"));
        service.addRoom(new StandardRoom("105"));

        service.addRoom(new VIPRoom("201"));
        service.addRoom(new VIPRoom("202"));
        service.addRoom(new VIPRoom("203"));
        service.addRoom(new VIPRoom("204"));

        service.addRoom(new LuxuryRoom("301"));
        service.addRoom(new LuxuryRoom("302"));
    }

    public void start() {
        System.out.println();
        System.out.println(Ansi.CYAN + "──────────────────────────────────────────────" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "     欢迎来到酒店管理系统  ^_^" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "──────────────────────────────────────────────" + Ansi.RESET);
        System.out.println();

        while (true) {
            showMenu();
            String choice = sc.next();

            if (choice.equals("19")) {
                System.out.println();
                System.out.println(Ansi.CYAN + "──────────────────────────────────────────────" + Ansi.RESET);
                System.out.println(Ansi.CYAN + "     感谢使用，期待下次光临！  ^_^" + Ansi.RESET);
                System.out.println(Ansi.CYAN + "──────────────────────────────────────────────" + Ansi.RESET);
                System.out.println();
                break;
            }

            doChoice(choice);
        }

        sc.close();
    }

    public void showLine() {
        System.out.println(Ansi.BG_BLUE
                + "════════════════════════════════════════════════════════════════════════════════════════════════════════"
                + Ansi.RESET);
    }

    private void showMenu() {
        System.out.println();
        showLine();
        System.out.println("                    🏨 酒店管理系统 🏨");
        showLine();
        System.out.println();
        System.out.println(Ansi.BG_GREEN + "【房间管理】" + Ansi.RESET + "  1.查看房间   2.状态筛选   3.类型筛选   4.房间维护   5.恢复可用");
        System.out.println(Ansi.BG_GREEN + "【预订管理】" + Ansi.RESET + "  6.预订房间   7.取消预订   8.入住登记   9.退房结算");
        System.out.println(Ansi.BG_YELLOW + "【智能服务】" + Ansi.RESET + " 10.自动分配  11.VIP预订   12.VIP退房   13.智能客服");
        System.out.println(Ansi.BG_BLUE + "【查询统计】" + Ansi.RESET + " 14.顾客查询  15.运营统计  16.入住历史  17.房间历史");
        System.out.println(Ansi.BG_RED + "【系统操作】" + Ansi.RESET + " 18.日期预订  19.退出系统");
        System.out.println();
        showLine();
        System.out.print(Ansi.GREEN + "请输入操作序号：" + Ansi.RESET);
    }

    private void doChoice(String choice) {
        if (choice.equals("1")) {
            // 查看所有房间
            service.showAllRooms();
            return;
        }
        if (choice.equals("2")) {
            // 状态筛选
            System.out.print(Ansi.YELLOW + "选状态（1空闲 2预订 3入住 4维护）：" + Ansi.RESET);
            service.showRoomsByStatus(getStatus(sc.next()));
            return;
        }
        if (choice.equals("3")) {
            // 类型筛选
            System.out.print(Ansi.YELLOW + "选类型（1标准间 2VIP 3豪华）：" + Ansi.RESET);
            service.showRoomsByType(getType(sc.next()));
            return;
        }
        if (choice.equals("4")) {
            // 房间维护
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.maintainRoom(sc.next());
            return;
        }
        if (choice.equals("5")) {
            // 恢复可用
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.restoreRoom(sc.next());
            return;
        }
        if (choice.equals("6")) {
            // 预订房间
            System.out.print(Ansi.YELLOW + "房间号：" + Ansi.RESET);
            String rid = sc.next();
            System.out.print(Ansi.YELLOW + "姓名：" + Ansi.RESET);
            String name = sc.next();
            System.out.print(Ansi.YELLOW + "手机号：" + Ansi.RESET);
            String phone = sc.next();
            System.out.print(Ansi.YELLOW + "天数：" + Ansi.RESET);
            service.bookRoom(rid, name, phone, sc.nextInt());
            return;
        }
        if (choice.equals("7")) {
            // 取消预订
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.cancelBook(sc.next());
            return;
        }
        if (choice.equals("8")) {
            // 入住登记
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.checkIn(sc.next());
            return;
        }
        if (choice.equals("9")) {
            // 退房结算
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.checkOut(sc.next());
            return;
        }
        if (choice.equals("10")) {
            // 自动分配房间
            System.out.print(Ansi.YELLOW + "姓名：" + Ansi.RESET);
            String aname = sc.next();
            System.out.print(Ansi.YELLOW + "手机号：" + Ansi.RESET);
            String aphone = sc.next();
            System.out.print(Ansi.YELLOW + "天数：" + Ansi.RESET);
            int adays = sc.nextInt();
            System.out.print(Ansi.YELLOW + "类型（1标准间 2VIP 3豪华）：" + Ansi.RESET);
            service.autoAssign(aname, aphone, adays, getType(sc.next()));
            return;
        }
        if (choice.equals("11")) {
            // VIP预订
            System.out.print(Ansi.YELLOW + "姓名：" + Ansi.RESET);
            String vname = sc.next();
            System.out.print(Ansi.YELLOW + "手机号：" + Ansi.RESET);
            String vphone = sc.next();
            System.out.print(Ansi.YELLOW + "天数：" + Ansi.RESET);
            int vdays = sc.nextInt();
            System.out.print(Ansi.YELLOW + "类型（1标准间 2VIP 3豪华）：" + Ansi.RESET);
            service.autoAssignVIP(vname, vphone, vdays, getType(sc.next()));
            return;
        }
        if (choice.equals("12")) {
            // VIP退房
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.checkOutVIP(sc.next());
            return;
        }
        if (choice.equals("13")) {
            // 智能客服
            chatWithAI();
            return;
        }
        if (choice.equals("14")) {
            // 搜索顾客
            System.out.print(Ansi.YELLOW + "输入顾客姓名：" + Ansi.RESET);
            service.searchByCustomer(sc.next());
            return;
        }
        if (choice.equals("15")) {
            // 显示统计信息
            service.showStats();
            return;
        }
        if (choice.equals("16")) {
            // 显示所有订单
            service.showAllHistory();
            return;
        }
        if (choice.equals("17")) {
            // 显示房间订单
            System.out.print(Ansi.YELLOW + "输入房间号：" + Ansi.RESET);
            service.showRoomHistory(sc.next());
            return;
        }
        if (choice.equals("18")) {
            // 按日期预订
            bookByDates();
            return;
        }

        System.out.println(Ansi.RED + "输入错了，请输1-19的数字" + Ansi.RESET);
    }

    private void chatWithAI() {
        System.out.println();
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.CYAN + "                    🤖 酒店智能客服" + Ansi.RESET);
        System.out.println(Ansi.CYAN + "─────────────────────────────────────────────────────────────────────────────"
                + Ansi.RESET);
        System.out.println(Ansi.YELLOW + "  您好！我是酒店的智能客服，请问有什么可以帮您的？" + Ansi.RESET);
        System.out.println(Ansi.YELLOW + "  输入 'exit' 退出对话" + Ansi.RESET);
        System.out.println();

        while (true) {
            System.out.print(Ansi.GREEN + "您: " + Ansi.RESET);

            String input = sc.nextLine();
            if (input.trim().isEmpty()) {
                input = sc.nextLine();
            }

            if (input.equals("exit")) {
                System.out.println(Ansi.CYAN + "  感谢您的咨询，祝您入住愉快！" + Ansi.RESET);
                return;
            }

            System.out.println(Ansi.YELLOW + "  客服: 正在思考..." + Ansi.RESET);
            String response = OllamaClient.askHotel(input);
            System.out.println(Ansi.YELLOW + "  客服: " + Ansi.RESET + response);
            System.out.println();
        }
    }

    private String getStatus(String input) {
        // 状态
        if (input.equals("1"))
            return "空闲";
        if (input.equals("2"))
            return "已预订";
        if (input.equals("3"))
            return "入住";
        if (input.equals("4"))
            return "维护";
        return "";
    }

    private String getType(String input) {
        if (input.equals("1"))
            return "标准间";
        if (input.equals("2"))
            return "VIP套房";
        if (input.equals("3"))
            return "豪华套房";
        return "";
    }

    private void bookByDates() {
        // 按日期预订
        System.out.print(Ansi.YELLOW + "房间号：" + Ansi.RESET);
        String rid = sc.next();

        System.out.print(Ansi.YELLOW + "姓名：" + Ansi.RESET);
        String name = sc.next();

        System.out.print(Ansi.YELLOW + "手机号：" + Ansi.RESET);
        String phone = sc.next();

        if (phone.length() != 11) {
            System.out.println(Ansi.RED + "手机号要11位" + Ansi.RESET);
            return;
        }

        System.out.print(Ansi.YELLOW + "日期数量：" + Ansi.RESET);
        int cnt = sc.nextInt();

        if (cnt <= 0) {
            System.out.println(Ansi.RED + "日期数量要大于0" + Ansi.RESET);
            return;
        }

        int[] dates = new int[cnt];
        for (int i = 0; i < cnt; i++) {
            System.out.print(Ansi.YELLOW + "第" + (i + 1) + "个日期（1-365）：" + Ansi.RESET);
            dates[i] = sc.nextInt();

            if (dates[i] < 1 || dates[i] > 365) {
                System.out.println(Ansi.RED + "日期要在1-365之间" + Ansi.RESET);
                return;
            }
        }

        System.out.println(Ansi.CYAN + "日期预订：房间" + rid + "，顾客" + name + "，共" + cnt + "天" + Ansi.RESET);
        service.bookRoom(rid, name, phone, cnt);
    }
}