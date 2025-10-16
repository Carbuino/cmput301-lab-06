package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getName(){
        return this.city;
    }
    String getProvince(){
        return this.province;
    }

    /**
     * This method compares city objects based on their name
     * @param o City being compared
     * @return less than 0 if a less than b, 1 if a equal to b, greater than 1 if a greater than b
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getName()); // this.city refers to the city name
    }
}