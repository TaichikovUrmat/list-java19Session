package service.impl;

import dataBase.DataBase;
import models.AvtoSalon;
import models.Car;
import service.CarService;

import java.util.List;

public class CarServiceImpl implements CarService {


    @Override
    public String addCarByAvtoSalonId(Long avtoSalonId, Car newCar) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                if (avtoSalon.getId().equals(avtoSalonId)) {
                    Car car = new Car();
                    car.setId(newCar.getId());
                    car.setCarName(newCar.getCarName());
                    car.setBrand(newCar.getBrand());
                    car.setModel(newCar.getModel());
                    car.setColor(newCar.getColor());
                    car.setPrice(newCar.getPrice());
                    car.setYear(newCar.getYear());

                    avtoSalon.getCarList().add(car);
                } else {
                    throw new RuntimeException(" not found avtoSalon id   " + avtoSalonId);
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "susses ! ";
    }

    @Override
    public List<Car> getAllCars() {
        for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
            return avtoSalon.getCarList();
        }
        return null;
    }

    @Override
    public Car findByCarId(Long carId) {
        // todo 1 variant
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                for (Car car : avtoSalon.getCarList()) {
                    if (car.getId().equals(carId)) {
                        return car;
                    } else {
                        throw new RuntimeException(" not found car id " + carId);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;

    }

    @Override
    public Car findByCarName(String carName) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                for (Car car : avtoSalon.getCarList()) {
                    if (car.getCarName().equals(carName)) {
                        return car;
                    } else {
                        throw new RuntimeException(" not fund car name " + carName);
                    }
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override                               // String model
    public String updateByCarId(Long carId, Car newCar) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                for (Car car : avtoSalon.getCarList()) {
                    if (car.getId().equals(carId)) {
                        car.setCarName(newCar.getCarName());
                        car.setBrand(newCar.getBrand());
                        car.setModel(newCar.getModel());
                        car.setColor(newCar.getColor());
                        car.setPrice(newCar.getPrice());
                        car.setYear(newCar.getYear());
                        return " updated  ! ";
                    }else {
                        throw new RuntimeException(" not found  car Id"  +carId);
                    }
                }
            }
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public String deleteByCarId(Long carId) {
        for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
            for (Car car : avtoSalon.getCarList()) {
                if (car.getId().equals(carId)){
                    avtoSalon.getCarList().remove(car);
                    return "deleted !! ";
                }
            }
        }
        throw new RuntimeException("not found  car id " + carId);
    }

}
