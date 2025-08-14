package com.geocomply.client;

public class InvalidLicenseFormatException extends GeoComplyClientException {
    public InvalidLicenseFormatException(Error error, String str) {
        super(error, str);
    }
}
