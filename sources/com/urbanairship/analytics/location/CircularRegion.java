package com.urbanairship.analytics.location;

import com.urbanairship.UALog;

public class CircularRegion {
    public static final int MAX_RADIUS = 100000;

    /* renamed from: a  reason: collision with root package name */
    private final double f36531a;

    /* renamed from: b  reason: collision with root package name */
    private final double f36532b;

    /* renamed from: c  reason: collision with root package name */
    private final double f36533c;

    public CircularRegion(double d10, double d11, double d12) {
        this.f36531a = d10;
        this.f36532b = d11;
        this.f36533c = d12;
    }

    public double getLatitude() {
        return this.f36532b;
    }

    public double getLongitude() {
        return this.f36533c;
    }

    public double getRadius() {
        return this.f36531a;
    }

    public boolean isValid() {
        double d10 = this.f36531a;
        if (d10 > 100000.0d || d10 <= 0.0d) {
            UALog.e("The radius must be greater than %s and less than or equal to %s meters.", 0, 100000);
            return false;
        } else if (!RegionEvent.e(Double.valueOf(this.f36532b))) {
            UALog.e("The latitude must be greater than or equal to %s and less than or equal to %s degrees.", Double.valueOf(-90.0d), Double.valueOf(90.0d));
            return false;
        } else if (RegionEvent.f(Double.valueOf(this.f36533c))) {
            return true;
        } else {
            UALog.e("The longitude must be greater than or equal to %s and less than or equal to %s degrees.", Double.valueOf(-180.0d), Double.valueOf(180.0d));
            return false;
        }
    }
}
