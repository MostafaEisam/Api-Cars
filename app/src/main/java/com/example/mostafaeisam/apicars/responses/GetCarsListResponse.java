package com.example.mostafaeisam.apicars.responses;

import com.example.mostafaeisam.apicars.classes.Items;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class GetCarsListResponse {
    @SerializedName("Cars")
    private ArrayList<Items> carsList;

    public ArrayList<Items> getCarsList() {
        return carsList;
    }

    public void setCarsList(ArrayList<Items> carsList) {
        this.carsList = carsList;
    }
}
