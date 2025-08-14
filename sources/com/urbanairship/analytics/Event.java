package com.urbanairship.analytics;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.util.Network;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

public abstract class Event {
    public static final int HIGH_PRIORITY = 2;
    public static final int LOW_PRIORITY = 0;
    public static final int NORMAL_PRIORITY = 1;

    /* renamed from: a  reason: collision with root package name */
    private final String f36453a;

    /* renamed from: b  reason: collision with root package name */
    private final String f36454b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Priority {
    }

    public Event(long j10) {
        this.f36453a = UUID.randomUUID().toString();
        this.f36454b = millisecondsToSecondsString(j10);
    }

    @NonNull
    public static String millisecondsToSecondsString(long j10) {
        return String.format(Locale.US, "%.3f", new Object[]{Double.valueOf(((double) j10) / 1000.0d)});
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String a() {
        return Network.getCarrier();
    }

    /* access modifiers changed from: protected */
    public long b() {
        return (long) (Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        return Calendar.getInstance().getTimeZone().inDaylightTime(new Date());
    }

    @NonNull
    public String createEventPayload(@NonNull String str) {
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        newBuilder.put(SessionDescription.ATTR_TYPE, getType()).put("event_id", this.f36453a).put("time", this.f36454b).put("data", (JsonSerializable) JsonMap.newBuilder().putAll(getEventData()).put("session_id", str).build());
        return newBuilder.build().toString();
    }

    @NonNull
    public String getConnectionSubType() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) UAirship.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "";
            }
            return activeNetworkInfo.getSubtypeName();
        } catch (ClassCastException e10) {
            UALog.e("Connection subtype lookup failed", e10);
            return "";
        }
    }

    @NonNull
    public String getConnectionType() {
        int i10;
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) UAirship.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            i10 = -1;
        } else {
            i10 = activeNetworkInfo.getType();
        }
        if (i10 == 0) {
            return "cell";
        }
        if (i10 == 1) {
            return "wifi";
        }
        if (i10 != 6) {
            return "none";
        }
        return "wimax";
    }

    @VisibleForTesting
    @NonNull
    public abstract JsonMap getEventData();

    @NonNull
    public String getEventId() {
        return this.f36453a;
    }

    public int getPriority() {
        return 1;
    }

    @NonNull
    public String getTime() {
        return this.f36454b;
    }

    @NonNull
    public abstract String getType();

    public boolean isValid() {
        return true;
    }

    public Event() {
        this(System.currentTimeMillis());
    }
}
