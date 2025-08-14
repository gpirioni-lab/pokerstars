package com.pokerstars.mpsrv.impl;

import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;

public final /* synthetic */ class a {
    @NonNull
    public static ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        if (Build.VERSION.SDK_INT >= 31) {
            arrayList.add("android.permission.BLUETOOTH_CONNECT");
            arrayList.add("android.permission.BLUETOOTH_SCAN");
        }
        return arrayList;
    }
}
