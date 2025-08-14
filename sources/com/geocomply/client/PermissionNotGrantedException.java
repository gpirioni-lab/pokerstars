package com.geocomply.client;

public class PermissionNotGrantedException extends GeoComplyClientException {
    public PermissionNotGrantedException(Error error, String str) {
        super(error, str);
    }
}
