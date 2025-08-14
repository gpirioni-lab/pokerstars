package com.geocomply.internal;

import com.geocomply.interfaces.ILogger;
import java.net.HttpURLConnection;
import javax.net.ssl.SSLException;

public interface GeoComplyClientBootBroadcastReceiver {
    void values(HttpURLConnection httpURLConnection, ILogger iLogger) throws SSLException;
}
