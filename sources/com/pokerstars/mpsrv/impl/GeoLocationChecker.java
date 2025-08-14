package com.pokerstars.mpsrv.impl;

import androidx.annotation.NonNull;
import com.pokerstars.mpsrv.GeoComplyRequest;
import com.pokerstars.mpsrv.GeoLocateResponse;

public interface GeoLocationChecker {
    boolean canGeoLocate(@NonNull GeoLocateResponse geoLocateResponse, boolean z10);

    @NonNull
    GeoLocateResponse geoLocate(@NonNull GeoComplyRequest geoComplyRequest);
}
