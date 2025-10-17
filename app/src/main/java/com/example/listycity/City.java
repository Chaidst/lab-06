package com.example.listycity;

/**
 * This is a class that defines a City.
 * A city has a name and belongs to a province.
 */
public class City implements Comparable<City> {
    /**
     * The name of the city
     */
    private String city;

    /**
     * The province where the city is located
     */
    private String province;

    /**
     * Constructor for City
     * @param city The name of the city
     * @param province The province where the city is located
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return The name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name
     * @return The name of the province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city based on city names
     * @param o The object to compare with
     * @return A negative integer, zero, or a positive integer as this city name
     *         is less than, equal to, or greater than the specified city name
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Checks if two cities are equal based on city and province names
     * @param o The object to compare with
     * @return true if both cities have the same name and province, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City otherCity = (City) o;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }

    /**
     * Generates hash code for the city
     * @return The hash code based on city and province names
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}