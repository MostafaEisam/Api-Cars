package com.example.mostafaeisam.apicars.classes;

import android.os.Parcel;
import android.os.Parcelable;

import com.example.mostafaeisam.apicars.responses.GetAuctionInfo;

public class Items  {
    private String makeEn;
    private GetAuctionInfo AuctionInfo;

    public Items(String makeEn,GetAuctionInfo AuctionInfo) {
        this.makeEn = makeEn;
        this.AuctionInfo = AuctionInfo;
    }

    public String getMakeEn() {
        return makeEn;
    }

    public void setMakeEn(String makeEn) {
        this.makeEn = makeEn;
    }

    public GetAuctionInfo getGetAuctionInfo() {
        return AuctionInfo;
    }

    public void setGetAuctionInfo(GetAuctionInfo AuctionInfo) {
        this.AuctionInfo = AuctionInfo;
    }

}