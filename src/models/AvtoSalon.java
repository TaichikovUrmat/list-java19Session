package models;

import java.util.ArrayList;
import java.util.List;

public class AvtoSalon {

    private Long Id;
    private String name;
    private String address;
    private String phoneNumber;
    private String workingHouse;
    private List<Car> carList = new ArrayList<>();

    public AvtoSalon() {
    }

    public AvtoSalon(Long id, String name, String address, String phoneNumber, String workingHouse, List<Car> carList) {
        Id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.workingHouse = workingHouse;
        this.carList = carList;
    }

    public AvtoSalon(Long id, String name, String address, String phoneNumber, String workingHouse) {
        Id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.workingHouse = workingHouse;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getWorkingHouse() {
        return workingHouse;
    }

    public void setWorkingHouse(String workingHouse) {
        this.workingHouse = workingHouse;
    }

    public List<Car> getCarList() {
        return carList;
    }

    public void setCarList(List<Car> carList) {
        this.carList = carList;
    }

    @Override
    public String toString() {
        return "AvtoSalon{" +
                "Id=" + Id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", workingHouse='" + workingHouse + '\'' +
                ", carList=" + carList +
                '}';
    }
}
