package service;

import models.Car;

import java.util.List;

public interface CarService {

    String addCarByAvtoSalonId(Long avtoSalonId, Car newCar);
    List<Car> getAllCars();
    Car findByCarId(Long carId);
    Car findByCarName(String carName);
    String updateByCarId(Long carId,Car newCar);
    String deleteByCarId(Long carId);


}
