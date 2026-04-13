package org.example.session07.b1.model;

public class RestaurantProfile {
    private String name;
    private String phone;
    private boolean active;

    public RestaurantProfile() {
    }

    public RestaurantProfile(boolean active, String name, String phone) {
        this.active = active;
        this.name = name;
        this.phone = phone;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
