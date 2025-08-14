package com.urbanairship.analytics.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;

public class ProximityRegion {

    /* renamed from: a  reason: collision with root package name */
    private final String f36542a;

    /* renamed from: b  reason: collision with root package name */
    private final int f36543b;

    /* renamed from: c  reason: collision with root package name */
    private final int f36544c;

    /* renamed from: d  reason: collision with root package name */
    private Double f36545d;

    /* renamed from: e  reason: collision with root package name */
    private Double f36546e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f36547f;

    public ProximityRegion(@NonNull String str, int i10, int i11) {
        this.f36542a = str;
        this.f36543b = i10;
        this.f36544c = i11;
    }

    @Nullable
    public Double getLatitude() {
        return this.f36545d;
    }

    @Nullable
    public Double getLongitude() {
        return this.f36546e;
    }

    public int getMajor() {
        return this.f36543b;
    }

    public int getMinor() {
        return this.f36544c;
    }

    @NonNull
    public String getProximityId() {
        return this.f36542a;
    }

    @Nullable
    public Integer getRssi() {
        return this.f36547f;
    }

    public boolean isValid() {
        String str = this.f36542a;
        if (str == null) {
            UALog.e("The proximity ID must not be null.", new Object[0]);
            return false;
        } else if (!RegionEvent.d(str)) {
            UALog.e("The proximity ID must not be greater than %s or less than %s characters in length.", 255, 1);
            return false;
        } else {
            int i10 = this.f36543b;
            if (i10 > 65535 || i10 < 0) {
                UALog.e("The major must not be greater than 65535 or less than 0.", new Object[0]);
                return false;
            }
            int i11 = this.f36544c;
            if (i11 <= 65535 && i11 >= 0) {
                return true;
            }
            UALog.e("The minor must not be greater than %s or less than %s.", 65535, 0);
            return false;
        }
    }

    public void setCoordinates(@Nullable Double d10, @Nullable Double d11) {
        if (d10 == null || d11 == null) {
            this.f36545d = null;
            this.f36546e = null;
        } else if (!RegionEvent.e(d10)) {
            UALog.e("The latitude must be greater than or equal to %s and less than or equal to %s degrees.", Double.valueOf(-90.0d), Double.valueOf(90.0d));
            this.f36545d = null;
        } else if (!RegionEvent.f(d11)) {
            UALog.e("The longitude must be greater than or equal to %s and less than or equal to %s degrees.", Double.valueOf(-180.0d), Double.valueOf(180.0d));
            this.f36546e = null;
        } else {
            this.f36545d = d10;
            this.f36546e = d11;
        }
    }

    public void setRssi(@Nullable Integer num) {
        if (num == null) {
            this.f36547f = null;
        } else if (num.intValue() > 100 || num.intValue() < -100) {
            UALog.e("The rssi must be greater than or equal to %s and less than or equal to %s dBm.", -100, 100);
            this.f36547f = null;
        } else {
            this.f36547f = num;
        }
    }
}
