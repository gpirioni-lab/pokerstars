package com.urbanairship.analytics.location;

import android.location.Location;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.DownloadService;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.analytics.Event;
import com.urbanairship.json.JsonMap;
import com.urbanairship.util.UAStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

public class LocationEvent extends Event {
    public static final int UPDATE_TYPE_CONTINUOUS = 0;
    public static final int UPDATE_TYPE_SINGLE = 1;

    /* renamed from: c  reason: collision with root package name */
    private final String f36534c;

    /* renamed from: d  reason: collision with root package name */
    private final String f36535d;

    /* renamed from: e  reason: collision with root package name */
    private final String f36536e;

    /* renamed from: f  reason: collision with root package name */
    private final String f36537f;

    /* renamed from: g  reason: collision with root package name */
    private final String f36538g;

    /* renamed from: h  reason: collision with root package name */
    private final String f36539h;

    /* renamed from: i  reason: collision with root package name */
    private final String f36540i;

    /* renamed from: j  reason: collision with root package name */
    private final int f36541j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface UpdateType {
    }

    public LocationEvent(@NonNull Location location, int i10, int i11, int i12, boolean z10) {
        String str;
        String str2;
        String str3;
        Locale locale = Locale.US;
        this.f36535d = String.format(locale, "%.6f", new Object[]{Double.valueOf(location.getLatitude())});
        this.f36536e = String.format(locale, "%.6f", new Object[]{Double.valueOf(location.getLongitude())});
        if (UAStringUtil.isEmpty(location.getProvider())) {
            str = "UNKNOWN";
        } else {
            str = location.getProvider();
        }
        this.f36534c = str;
        this.f36537f = String.valueOf(location.getAccuracy());
        String str4 = "NONE";
        if (i11 >= 0) {
            str2 = String.valueOf(i11);
        } else {
            str2 = str4;
        }
        this.f36538g = str2;
        this.f36539h = i12 >= 0 ? String.valueOf(i12) : str4;
        if (z10) {
            str3 = mpsrvConstants.PYRC2LTrue;
        } else {
            str3 = mpsrvConstants.PYRC2LFalse;
        }
        this.f36540i = str3;
        this.f36541j = i10;
    }

    @NonNull
    public final JsonMap getEventData() {
        String str;
        JsonMap.Builder put = JsonMap.newBuilder().put("lat", this.f36535d).put("long", this.f36536e).put("requested_accuracy", this.f36538g);
        if (this.f36541j == 0) {
            str = "CONTINUOUS";
        } else {
            str = "SINGLE";
        }
        return put.put("update_type", str).put("provider", this.f36534c).put("h_accuracy", this.f36537f).put("v_accuracy", "NONE").put(DownloadService.KEY_FOREGROUND, this.f36540i).put("update_dist", this.f36539h).build();
    }

    public int getPriority() {
        return 0;
    }

    @NonNull
    public String getType() {
        return "location";
    }
}
