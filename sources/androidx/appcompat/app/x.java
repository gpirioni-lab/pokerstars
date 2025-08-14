package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.l;
import java.util.Calendar;

class x {

    /* renamed from: d  reason: collision with root package name */
    private static x f707d;

    /* renamed from: a  reason: collision with root package name */
    private final Context f708a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f709b;

    /* renamed from: c  reason: collision with root package name */
    private final a f710c = new a();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f711a;

        /* renamed from: b  reason: collision with root package name */
        long f712b;

        a() {
        }
    }

    @VisibleForTesting
    x(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f708a = context;
        this.f709b = locationManager;
    }

    static x a(@NonNull Context context) {
        if (f707d == null) {
            Context applicationContext = context.getApplicationContext();
            f707d = new x(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f707d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location location;
        Location location2 = null;
        if (l.b(this.f708a, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            location = c("network");
        } else {
            location = null;
        }
        if (l.b(this.f708a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location2 = c("gps");
        }
        if (location2 == null || location == null) {
            if (location2 != null) {
                return location2;
            }
            return location;
        } else if (location2.getTime() > location.getTime()) {
            return location2;
        } else {
            return location;
        }
    }

    private Location c(String str) {
        try {
            if (this.f709b.isProviderEnabled(str)) {
                return this.f709b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f710c.f712b > System.currentTimeMillis();
    }

    private void f(@NonNull Location location) {
        boolean z10;
        long j10;
        long j11;
        a aVar = this.f710c;
        long currentTimeMillis = System.currentTimeMillis();
        w b10 = w.b();
        w wVar = b10;
        wVar.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        wVar.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        if (b10.f706c == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j12 = b10.f705b;
        long j13 = b10.f704a;
        long j14 = j13;
        double latitude = location.getLatitude();
        long j15 = j12;
        b10.a(currentTimeMillis + 86400000, latitude, location.getLongitude());
        long j16 = b10.f705b;
        if (j15 == -1 || j14 == -1) {
            j10 = 43200000 + currentTimeMillis;
        } else {
            if (currentTimeMillis > j14) {
                j11 = j16 + 0;
            } else if (currentTimeMillis > j15) {
                j11 = j14 + 0;
            } else {
                j11 = j15 + 0;
            }
            j10 = j11 + 60000;
        }
        aVar.f711a = z10;
        aVar.f712b = j10;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f710c;
        if (e()) {
            return aVar.f711a;
        }
        Location b10 = b();
        if (b10 != null) {
            f(b10);
            return aVar.f711a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        if (i10 < 6 || i10 >= 22) {
            return true;
        }
        return false;
    }
}
