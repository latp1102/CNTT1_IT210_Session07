package org.example.session07.b5.model;

import java.util.List;

public class Combo {
    private String name;
    private List<String> itemList;
    private String banner;

    public Combo() {
    }

    public Combo(String banner, List<String> itemList, String name) {
        this.banner = banner;
        this.itemList = itemList;
        this.name = name;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
