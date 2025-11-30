package com.duc.dulichnote.viewmodel;

import com.duc.dulichnote.model.Place;

import java.util.List;

public class MainVM extends BaseViewModel {
    private List<Place> listPlace;

    public List<Place> getListPlace() {
        return listPlace;
    }

    public void setListPlace(List<Place> listPlace) {
        this.listPlace = listPlace;
    }
}
