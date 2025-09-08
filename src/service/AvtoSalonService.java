package service;

import models.AvtoSalon;

import java.util.List;

public interface AvtoSalonService {

    // todo  create   addAvtoSalon
    String addAvtoSalon(AvtoSalon newAvtoSalon);

    // todo get all
    List<AvtoSalon> getAllAvtoSalons();

    AvtoSalon findByAvtoSalonId(Long avtoSalonId);

    AvtoSalon findByAvtoSalonName(String avtoSalonName);

     String update (Long avtoSalonId,AvtoSalon newAvtoSalon);

     String delete (Long avtoSalonId);


}
