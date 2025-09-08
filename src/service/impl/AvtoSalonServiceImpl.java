package service.impl;

import dataBase.DataBase;
import models.AvtoSalon;
import service.AvtoSalonService;

import java.util.List;

public class AvtoSalonServiceImpl implements AvtoSalonService {

    // todo  create avto salon
    @Override
    public String addAvtoSalon(AvtoSalon newAvtoSalon) {
        AvtoSalon avtoSalon = new AvtoSalon();
        avtoSalon.setId(newAvtoSalon.getId());
        avtoSalon.setName(newAvtoSalon.getName());
        avtoSalon.setAddress(newAvtoSalon.getAddress());
        avtoSalon.setPhoneNumber(newAvtoSalon.getPhoneNumber());
        avtoSalon.setWorkingHouse(newAvtoSalon.getWorkingHouse());
        DataBase.avtoSalonArrayList.add(avtoSalon);
        return "susses  !! ";
    }

    @Override
    public List<AvtoSalon> getAllAvtoSalons() {
        return DataBase.avtoSalonArrayList;
    }

    @Override
    public AvtoSalon findByAvtoSalonId(Long avtoSalonId) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                if (avtoSalon.getId().equals(avtoSalonId)) {
                    return avtoSalon;
                } else {
                    throw new RuntimeException("not found  avto salon id " + avtoSalonId);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public AvtoSalon findByAvtoSalonName(String avtoSalonName) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                if (avtoSalon.getName().equals(avtoSalonName)) {
                    return avtoSalon;
                } else {
                    throw new RuntimeException("not found  avto salon  name " + avtoSalonName);
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


    @Override
    public String update(Long  avtoSalonId, AvtoSalon newAvtoSalon) {

        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                if (avtoSalon.getId().equals(avtoSalonId)) {
                    avtoSalon.setName(newAvtoSalon.getName());
                    avtoSalon.setAddress(newAvtoSalon.getAddress());
                    avtoSalon.setPhoneNumber(newAvtoSalon.getPhoneNumber());
                    avtoSalon.setWorkingHouse(newAvtoSalon.getWorkingHouse());
                    return " updated !! ";
                }else {
                    throw new RuntimeException("not found avto salon id");
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public String delete(Long avtoSalonId) {
        try {
            for (AvtoSalon avtoSalon : DataBase.avtoSalonArrayList) {
                if (avtoSalon.getId().equals(avtoSalonId)) {
                    DataBase.avtoSalonArrayList.remove(avtoSalon);
                    return "susses !";
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }
}
