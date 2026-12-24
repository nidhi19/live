package com.showpass.live.catalog;


import com.showpass.live.utils.IDGenerator;

import java.util.Objects;

public class Venue {
    private final Long id;
    private final String name;
    private final String city;
    private static final IDGenerator ID_GENERATOR = new IDGenerator();


    public Venue(String city, String name) {
        this.city = city;
        this.id = ID_GENERATOR.getNextId();
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public Long getId() {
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
