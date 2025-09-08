import models.AvtoSalon;
import models.Car;
import service.AvtoSalonService;
import service.CarService;
import service.impl.AvtoSalonServiceImpl;
import service.impl.CarServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        AvtoSalonService avtoSalonService = new AvtoSalonServiceImpl();
        CarService carService = new CarServiceImpl();
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("""
                    
                          avto salon                             // Car
                    
                     1. add AvtoSallon                       7. add car by avto salon id
                     2. get All avto salon                   8. get all cars 
                     3. findByAvtoSalonId                    9. find by car id
                     4. findByAvtoSalonName                 10. find by car name
                     5. updateByAvtoSalonId                 11. update  by car id
                     6. deleteByAvtoSalonId                 12. delete by car id
                    
                    """);

            System.out.print("number tandanyz :  ");
            int number = scanner.nextInt();

            // bol case   AvtoSalondun methodtorun jazabyz
            switch (number) {
                case 1:
                    // todo  add avto salon
                    System.out.println(avtoSalonService.addAvtoSalon(new AvtoSalon(1L, "BMW", "chyi 199",
                            "+996500400900", "ot : 09:00 do 21:00")));
                    System.out.println(avtoSalonService.addAvtoSalon(new AvtoSalon(1L, "Bek", "chyi 111",
                            "+996500400900", "ot : 09:00 do 21:00")));
                    break;
                case 2:
                    System.out.println(avtoSalonService.getAllAvtoSalons());
                    break;
                case 3:
                    System.out.println(avtoSalonService.findByAvtoSalonId(1L));
                    break;
                case 4:
                    System.out.println(avtoSalonService.findByAvtoSalonName("BMW"));
                    break;
                case 5:
                    System.out.println(avtoSalonService.update(1L, new AvtoSalon(1L, "BMW", "chyi 199",
                            "+996500400900", "ot : 09:00 do 21:00")));
                    break;
                case 6:
                    System.out.println(avtoSalonService.delete(1L));
                    break;
                case 7:
                    // add car
                    // todo 1
                    carService.addCarByAvtoSalonId(1L, new Car(1L, "Proda", "Taiota", "proda 55",
                            LocalDate.of(2022, 10, 1), "blac", "2000$"));
                    // todo 2
                    carService.addCarByAvtoSalonId(1L, new Car(2L, "Mers", "mers", "mers 124",
                            LocalDate.of(2019, 10, 1), "blac", "25000$"));
                    // todo 3
                    carService.addCarByAvtoSalonId(1L, new Car(3L, "lada", "Taiota", "lada 15",
                            LocalDate.of(2022, 10, 1), "blac", "12000$"));
                    // todo 4
                    carService.addCarByAvtoSalonId(1L, new Car(4L, "bye", "bye", "bye e2",
                            LocalDate.of(2021, 10, 1), "blac", "18000$"));
                    break;
                case 8:
                    // get all cars
                    System.out.println(carService.getAllCars());
                    break;
                case 9:
                    // find by car id
                    System.out.println(carService.findByCarId(5L));
                    break;
                case 10:
                    //  find by car name
                    carService.findByCarName("Proda");
                    break;
                case 11:
                    // update by car id
                    carService.updateByCarId(1L, new Car(1L, "mers ", "mers", "mers 55",
                            LocalDate.of(2024, 10, 1), "blac", "7000$"));
                    break;
                case 12:
                    System.out.println(carService.deleteByCarId(1L));
            }


        }


    }
}