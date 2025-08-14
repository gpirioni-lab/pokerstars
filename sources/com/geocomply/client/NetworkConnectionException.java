package com.geocomply.client;

public class NetworkConnectionException extends GeoComplyClientException {
    public NetworkConnectionException(Error error, String str) {
        super(error, str);
    }
}
