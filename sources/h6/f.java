package h6;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.a;
import h6.c;

public class f implements d {
    @NonNull
    public c a(@NonNull Context context, @NonNull c.a aVar) {
        boolean z10;
        String str;
        if (a.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            if (z10) {
                str = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
            } else {
                str = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
            }
            Log.d("ConnectivityMonitor", str);
        }
        if (z10) {
            return new e(context, aVar);
        }
        return new j();
    }
}
