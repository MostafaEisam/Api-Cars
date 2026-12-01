package com.example.mostafaeisam.apicars.utilities;

import android.content.Context;

import com.example.mostafaeisam.apicars.classes.Items;
import com.example.mostafaeisam.apicars.responses.GetCarsListResponse;
import com.example.mostafaeisam.apicars.utilities.SavePrefs;


import java.util.ArrayList;

public class ManageFavorite {

    public static void addCarsIdtoFivorite(Context context, Items car){
        ArrayList<Items> mCarsList = getFavoriteCars(context);
        mCarsList.add(car);

        SavePrefs<GetCarsListResponse> mCarsListResponseSavePrefs = new SavePrefs<>(context,GetCarsListResponse.class);

        GetCarsListResponse mCarsListResponse = new GetCarsListResponse();
        mCarsListResponse.setCarsList(mCarsList);
        mCarsListResponseSavePrefs.save(mCarsListResponse);
    }

    public static ArrayList<Items> getFavoriteCars(Context context){

        if (context==null)
            return new ArrayList<>();
        // 1- First Step
        SavePrefs<GetCarsListResponse> mCarsListResponseSavePrefs = new SavePrefs<>(context,GetCarsListResponse.class);
        GetCarsListResponse mCarsListResponse = mCarsListResponseSavePrefs.load();
        if (mCarsListResponse==null)
        {
            return new ArrayList<>();
        }
        else
        {
            return mCarsListResponse.getCarsList();
        }
    }

    public static void removeCarsIdtoFivorite(Context context,Items car){
        ArrayList<Items> mCarsList = getFavoriteCars(context);
        for (int i = 0 ; i< mCarsList.size(); i++ ){
            if (car.getCarID() == (mCarsList.get(i).getCarID())){
                mCarsList.remove(i);
                break;
            }
        }

        SavePrefs<GetCarsListResponse> mCarsListResponseSavePrefs = new SavePrefs<>(context,GetCarsListResponse.class);

        GetCarsListResponse mCarsListResponse = new GetCarsListResponse();
        mCarsListResponse.setCarsList(mCarsList);
        mCarsListResponseSavePrefs.save(mCarsListResponse);
    }
}
