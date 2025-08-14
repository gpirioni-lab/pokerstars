package com.urbanairship.google;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.security.ProviderInstaller;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class NetworkProviderInstaller {
    public static final int PROVIDER_ERROR = 2;
    public static final int PROVIDER_INSTALLED = 0;
    public static final int PROVIDER_RECOVERABLE_ERROR = 1;

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f37292a;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    private static boolean a() {
        if (f37292a == null) {
            if (!PlayServicesUtils.isGooglePlayServicesDependencyAvailable()) {
                f37292a = Boolean.FALSE;
            } else {
                try {
                    String str = ProviderInstaller.PROVIDER_NAME;
                    f37292a = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f37292a = Boolean.FALSE;
                }
            }
        }
        return f37292a.booleanValue();
    }

    public static int installSecurityProvider(@NonNull Context context) {
        if (!a()) {
            return 2;
        }
        return a.a(context);
    }
}
