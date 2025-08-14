package com.urbanairship.util;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.urbanairship.UALog;
import com.urbanairship.google.NetworkProviderInstaller;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

public class ConnectionUtils {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f38012a = false;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f38013b = false;

    private static synchronized boolean a(@NonNull Context context) {
        synchronized (ConnectionUtils.class) {
            if (f38012a) {
                boolean z10 = f38013b;
                return z10;
            } else if (!ManifestUtils.shouldInstallNetworkSecurityProvider()) {
                f38012a = true;
                boolean z11 = f38013b;
                return z11;
            } else {
                int installSecurityProvider = NetworkProviderInstaller.installSecurityProvider(context);
                if (installSecurityProvider == 0) {
                    UALog.i("Network Security Provider installed.", new Object[0]);
                    f38012a = true;
                    f38013b = true;
                } else if (installSecurityProvider == 1) {
                    UALog.i("Network Security Provider failed to install with a recoverable error.", new Object[0]);
                } else if (installSecurityProvider == 2) {
                    UALog.i("Network Security Provider failed to install.", new Object[0]);
                    f38012a = true;
                }
                boolean z12 = f38013b;
                return z12;
            }
        }
    }

    @NonNull
    public static URLConnection openSecureConnection(@NonNull Context context, @NonNull URL url) throws IOException {
        a(context);
        return (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
    }
}
