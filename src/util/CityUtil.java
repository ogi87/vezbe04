/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.ArrayList;
import java.util.List;
import domain.City;

public class CityUtil {

    public static List<City> getCities() {
        List<City> cities = new ArrayList<>();
        cities.add(new City(11000l, "Beograd"));
        cities.add(new City(21000l, "Novi Sad"));
        cities.add(new City(34000l, "Kragujevac"));
        cities.add(new City(18000l, "Nis"));
        return cities;
    }
}
