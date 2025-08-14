package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import android.net.http.HttpResponseCache;
import java.io.File;
import java.io.IOException;

public class NetworkHandler {
    public static final long DISK_CACHE_SIZE = 10485760;

    public static void initHttpCache(Context context) {
        try {
            HttpResponseCache.install(new File(context.getCacheDir(), "http"), DISK_CACHE_SIZE);
        } catch (IOException e10) {
            LogUtils.logExceptionWithMessage(false, "Could not install cache", e10);
        }
    }
}
