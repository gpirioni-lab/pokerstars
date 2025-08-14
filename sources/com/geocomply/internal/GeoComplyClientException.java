package com.geocomply.internal;

import javax.net.ssl.SSLException;

public final class GeoComplyClientException extends SSLException {
    public GeoComplyClientException(String str) {
        super(str);
    }
}
