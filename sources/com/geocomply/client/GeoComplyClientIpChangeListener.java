package com.geocomply.client;

public interface GeoComplyClientIpChangeListener {
    void onMyIpFailure(int i10, String str, long j10);

    void onMyIpSuccess(String str);
}
