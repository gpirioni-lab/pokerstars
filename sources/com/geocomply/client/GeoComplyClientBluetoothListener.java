package com.geocomply.client;

public interface GeoComplyClientBluetoothListener {
    void onBluetoothDisable(String str);

    void onBluetoothPermissionNotGranted(String str);
}
