package com.appsflyer.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class AFa1jSDK implements AFa1kSDK {
    @NotNull
    private Map<String, String> AFInAppEventParameterName = new LinkedHashMap();

    @NotNull
    public final Map<String, String> AFInAppEventType(@NotNull Context context) {
        if (this.AFInAppEventParameterName.isEmpty()) {
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.AFInAppEventParameterName.put("xdp", String.valueOf(displayMetrics.xdpi));
            this.AFInAppEventParameterName.put("ydp", String.valueOf(displayMetrics.ydpi));
            this.AFInAppEventParameterName.put("x_px", String.valueOf(displayMetrics.widthPixels));
            this.AFInAppEventParameterName.put("y_px", String.valueOf(displayMetrics.heightPixels));
            this.AFInAppEventParameterName.put("d_dpi", String.valueOf(displayMetrics.densityDpi));
            this.AFInAppEventParameterName.put("size", String.valueOf(resources.getConfiguration().screenLayout & 15));
        }
        return this.AFInAppEventParameterName;
    }
}
