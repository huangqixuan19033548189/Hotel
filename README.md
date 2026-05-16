# 项目特点

## 用MVC

![77875299002](assets/1778752990025.png)

## ollama

配置了llama3.1:8b

![77875273284](assets/1778752732847.png)

在项目中实现了人工客服的功能，如果要用人工智能，想要开一下，或者改一下文件![77875284405](assets/1778752844050.png)http://localhost:11434/api/generate![77875290899](assets/1778752908996.png)

## 全部采用卫语句

![77875296492](assets/1778752964926.png)

# 具体实现

## main(){}

根据之前我个人的经验，main（）方法里面东西要求很少，所以我简化main

```java
import controller.HotelController;
import service.HotelService;

public class Main {
    public static void main(String[] args) {
        // 业务层
        HotelService service = new HotelService();
        // 控制层
        HotelController controller = new HotelController(service);
        controller.start();
    }
}
```

## Server类

酒店的功能、逻辑、规则、计算... 主要逻辑（干活的）[甚至数据都在里面]

addRoom() ，showAllRooms()...

### 核心

- 预订房间 `bookRoom()`
- VIP 预订 `bookRoomVIP()`
- 取消预订 `cancelBook()`
- 入住 `checkIn()`
- 退房、算钱、加营收 `checkOut()`

## Controller类

菜单，输入输出...，调用，程序主入口

## Entity 类

![77875377230](assets/1778753772306.png)

### customer

​	顾客

### room

​	房间父类

### standardroom

​	标准房间

### viproom

​	vip房间

### luxuryroom

​	豪华房间

```java
protected String roomId;    // 房间号（101、201...）
protected String type;      // 类型（标准间/VIP/豪华）
protected double price;     // 价格
protected String status;   // 状态（空闲/已预订/入住/维护）
protected Customer customer;// 住的顾客
protected int bookDays;     // 预订天数
protected String checkInTime; // 入住时间
protected String checkOutTime;// 退房时间
protected String[][] history; // 入住历史记录
```



## util类

​	工具类，ui，接口什么的

### ollama(扩展)

​	我借鉴了一下市面上的代码,配置好，提前加入问题，然后用户来问，我想想如何解决操作问题，这是一个问题其次是没有记忆，记忆怎么实现，怎么存。

#### 	启动

#### 	使用

​	

```java
import util.OllamaClient;

// 调用（直接传客户问题）
String answer = OllamaClient.askHotel("标准间多少钱？");

// 打印回答
System.out.println(answer);
```



### Ansi

Ansi.颜色 + "你要输出的文字" + Ansi.RESET

```java
System.out.println(Ansi.RED + "这段字是红色的" + Ansi.RESET);
System.out.println(Ansi.GREEN + "这段字是绿色的" + Ansi.RESET);
System.out.println(Ansi.YELLOW + "这段字是黄色的" + Ansi.RESET);
System.out.println(Ansi.CYAN + "这段字是青色的" + Ansi.RESET);
System.out.println(Ansi.BG_RED + "红色背景文字" + Ansi.RESET);
System.out.println(Ansi.BG_GREEN + "绿色背景文字" + Ansi.RESET);
System.out.println(Ansi.BOLD + "加粗文字" + Ansi.RESET);
System.out.println(Ansi.UNDERLINE + "下划线文字" + Ansi.RESET);
```



Ansi.颜色 + "你要输出的文字" + Ansi.RESET