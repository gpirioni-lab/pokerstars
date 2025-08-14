package com.geocomply.client;

public class GeorequestXMLOmittedException extends GeoComplyClientException {
    private String valueOf;

    public GeorequestXMLOmittedException(Throwable th2, String str, String str2) {
        super(Error.UNEXPECTED, str2);
        initCause(th2);
        this.valueOf = str;
    }
}
