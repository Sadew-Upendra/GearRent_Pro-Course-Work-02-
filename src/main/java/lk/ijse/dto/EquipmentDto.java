package lk.ijse.dto;

public class EquipmentDto {
    private String id;
    private String code;
    private String brand;
    private String model;
    private int year;
    private String status;
    private double dailyPrice;
    private double deposit;
    private String category;
    private String branch;

    public EquipmentDto() {
    }

    public EquipmentDto(String id, String code, String category, String branch, String brand, String model, int year, double dailyPrice, double deposit, String status) {
        this.id = id;
        this.code = code;
        this.category = category;
        this.branch = branch;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.status = status;
        this.dailyPrice = dailyPrice;
        this.deposit = deposit;
        this.category = category;
        this.branch = branch;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public double getDeposit() {
        return deposit;
    }

    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "EquipmentDto{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", status='" + status + '\'' +
                ", dailyPrice=" + dailyPrice +
                ", deposit=" + deposit +
                ", category='" + category + '\'' +
                ", branch='" + branch + '\'' +
                '}';
    }
}
