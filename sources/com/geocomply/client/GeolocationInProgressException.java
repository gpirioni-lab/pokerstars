package com.geocomply.client;

public class GeolocationInProgressException extends GeoComplyClientException {
    public GeolocationInProgressException(Error error, String str) {
        super(error, str);
    }
}
