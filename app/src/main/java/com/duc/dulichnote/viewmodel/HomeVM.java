package com.duc.dulichnote.viewmodel;

import android.util.Log;

import com.duc.dulichnote.model.Place;
import com.duc.dulichnote.view.fragment.HomeFrg;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HomeVM extends BaseViewModel {
    private static final String TAG = HomeFrg.class.getName();
    private List<Place> listPlace;


    public void setListPlace(List<Place> listPlace) {
        this.listPlace = listPlace;
    }

    public List<Place> getListPlace() {
        return listPlace;
    }

    public void loadListPlace(InputStream in) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String place;
        String name = null;
        String photoPath = null;
        String location = null;
        double lat = 0;
        double lgn = 0;
        StringBuilder desc = new StringBuilder();
        listPlace = new ArrayList<>();
        while ((place = br.readLine()) != null) {
            if (place.isEmpty()) continue;
            if (name == null) {
                name = place;
            } else if (location == null) {
                location = place;
                lat = Double.parseDouble(location.split(",")[0]);
                lgn = Double.parseDouble(location.split(",")[1]);
            } else if (photoPath == null) {
                photoPath = place;
            } else if (!place.startsWith("0-0-0-0-0")) {
                desc.append(place).append("\n");
            } else {
                listPlace.add(new Place(name, desc.toString(), photoPath, lat, lgn));
                name = null;
                photoPath = null;
                location = null;
            }
        }
        br.close();
        in.close();
        Log.i(TAG, "loadListPlace: " + listPlace.size());
    }
}
