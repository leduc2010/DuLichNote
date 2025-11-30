package com.duc.dulichnote.model;

public class Place {
    public String desc;
    public String photoPath;
    public String name;
    public double lat, lgn;

    public Place(String name, String desc, String photoPath, double lat, double lgn) {
        this.name = name;
        this.desc = desc;
        this.photoPath = photoPath;
        this.lat = lat;
        this.lgn = lgn;
    }

    @Override
    public String   toString() {
        return "Place{" +
                "desc='" + desc + '\'' +
                ", photoPath='" + photoPath + '\'' +
                ", name='" + name + '\'' +
                ", lat=" + lat +
                ", lgn=" + lgn +
                '}';
    }
}
