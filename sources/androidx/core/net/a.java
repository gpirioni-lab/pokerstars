package androidx.core.net;

import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class a {

    @RequiresApi
    /* renamed from: androidx.core.net.a$a  reason: collision with other inner class name */
    static class C0045a {
        static boolean a(ConnectivityManager connectivityManager) {
            return connectivityManager.isActiveNetworkMetered();
        }
    }

    public static boolean a(@NonNull ConnectivityManager connectivityManager) {
        return C0045a.a(connectivityManager);
    }
}
