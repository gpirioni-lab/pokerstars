package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

public final class AFg1ySDK {
    public final WeakReference<Context> AFInAppEventType;
    public String values;

    public AFg1ySDK(@NonNull Context context) {
        this.AFInAppEventType = new WeakReference<>(context);
    }
}
