package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;

public abstract class AFf1jSDK extends Observable {
    final Runnable AFInAppEventParameterName;
    long AFLogger;
    public AFa1vSDK afDebugLog = AFa1vSDK.NOT_STARTED;
    public final String afInfoLog;
    public final Map<String, Object> valueOf = new HashMap();
    public final String values;

    public enum AFa1vSDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public AFf1jSDK(String str, String str2, Runnable runnable) {
        this.AFInAppEventParameterName = runnable;
        this.values = str2;
        this.afInfoLog = str;
    }

    public final void AFKeystoreWrapper() {
        this.valueOf.put("source", this.values);
        this.valueOf.put(SessionDescription.ATTR_TYPE, this.afInfoLog);
        this.valueOf.put("latency", Long.valueOf(System.currentTimeMillis() - this.AFLogger));
        this.afDebugLog = AFa1vSDK.FINISHED;
        setChanged();
        notifyObservers();
    }

    public abstract void valueOf(Context context);
}
