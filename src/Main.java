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