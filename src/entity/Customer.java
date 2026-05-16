package entity;

public class Customer {
    private String name;
    private String phone;
    private boolean vip;
    private double discount;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.vip = false;
        this.discount = 1.0;
    }

    public Customer(String name, String phone, boolean vip, double discount) {
        this.name = name;
        this.phone = phone;
        this.vip = vip;
        this.discount = discount;
    }

    public boolean validate() {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("错误：顾客姓名不能为空");
            return false;
        }
        if (phone.length() != 11) {
            System.out.println("错误：手机号必须是11位");
            return false;
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isVip() {
        return vip;
    }

    public double getDiscount() {
        return discount;
    }
}