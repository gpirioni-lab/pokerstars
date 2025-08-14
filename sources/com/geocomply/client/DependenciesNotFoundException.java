package com.geocomply.client;

public class DependenciesNotFoundException extends GeoComplyClientException {
    public DependenciesNotFoundException(Error error, String str) {
        super(error, str);
    }
}
