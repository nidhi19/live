package com.showpass.live.catalog;


import com.showpass.live.utils.IDGenerator;

import java.util.Objects;

public class Venue {
    private final String id;
    private final String name;
    private final String city;
    private static final IDGenerator ID_GENERATOR = new IDGenerator();


    public Venue(String name, String city) {
        this.city = city;
        this.id = "VN-" + ID_GENERATOR.getNextId();
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Venue{" +
                "city='" + city + '\'' +
                ", id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Venue venue = (Venue) o;
        return Objects.equals(id, venue.id) && Objects.equals(name, venue.name) && Objects.equals(city, venue.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, city);
    }
}
