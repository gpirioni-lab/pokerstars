package com.urbanairship;

import android.content.Context;
import androidx.annotation.NonNull;
import com.urbanairship.app.GlobalActivityMonitor;

class a {
    public static void a(@NonNull Context context) {
        GlobalActivityMonitor.shared(context);
    }
}
