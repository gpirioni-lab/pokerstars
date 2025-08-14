package com.urbanairship;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.AirshipHandlerThread;

public class AirshipLoopers {

    /* renamed from: a  reason: collision with root package name */
    private static Looper f36213a;

    @NonNull
    public static Looper getBackgroundLooper() {
        if (f36213a == null) {
            synchronized (AirshipLoopers.class) {
                if (f36213a == null) {
                    AirshipHandlerThread airshipHandlerThread = new AirshipHandlerThread(StyleConstants.PropertyNames.BACKGROUND);
                    airshipHandlerThread.start();
                    f36213a = airshipHandlerThread.getLooper();
                }
            }
        }
        return f36213a;
    }
}
