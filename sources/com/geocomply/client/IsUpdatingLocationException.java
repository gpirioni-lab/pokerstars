package com.geocomply.client;

public class IsUpdatingLocationException extends GeoComplyClientException {
    public IsUpdatingLocationException(Error error, String str) {
        super(error, str);
    }
}
