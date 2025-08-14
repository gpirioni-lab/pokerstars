package com.geocomply.client;

public interface GeoComplyClientListener {
    void onGeolocationAvailable(String str);

    void onGeolocationFailed(Error error, String str);
}
