package com.example.listycity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CityListTest {
    public City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    public CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(this.mockCity());
        return cityList;
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(regina));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    public void testGetCities() {
        CityList cl = mockCityList();
        assertEquals(0, mockCity().compareTo(cl.getCities().get(0)));
        City charlottetown = new City("Charlottetown", "Prince Edward Island");
        cl.add(charlottetown);
        assertEquals(0, charlottetown.compareTo(cl.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cl.getCities().get(1)));
    }

    @Test
    void testRemove() {
        CityList cityList = mockCityList();
        City vancouver = new City("Vancouver", "British Columbia");
        cityList.add(vancouver);
        assertEquals(2, cityList.getCities().size());
        cityList.remove(vancouver);
        assertEquals(1, cityList.getCities().size());
    }

    @Test
    void testRemoveException() {
        CityList cityList = mockCityList();
        City toronto = new City("Toronto", "Ontario");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.remove(toronto);
        });
    }

    @Test
    void testHas() {
        CityList cityList = mockCityList();
        City winnipeg = new City("Loserpeg", "Manitoba");
        cityList.add(winnipeg);
        assertTrue(cityList.hasCity(winnipeg));
    }
}
