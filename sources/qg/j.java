package qg;

import android.content.Context;
import android.net.NetworkInfo;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.remotedata.RemoteData;
import java.util.HashMap;
import java.util.Map;
import rg.a;
import rg.d;
import tg.b;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f39519a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f39520b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f39521c;

    /* renamed from: d  reason: collision with root package name */
    private long f39522d;

    /* renamed from: e  reason: collision with root package name */
    private long f39523e;

    /* renamed from: f  reason: collision with root package name */
    private final long f39524f;

    /* renamed from: g  reason: collision with root package name */
    private final long f39525g;

    j(long j10, long j11, @NonNull a aVar, @NonNull Context context) {
        this.f39519a = new HashMap();
        this.f39524f = j10;
        this.f39525g = j11;
        this.f39520b = aVar;
        this.f39521c = context;
        d();
    }

    private void b() {
        this.f39523e = System.currentTimeMillis();
        NetworkInfo h10 = this.f39520b.h(this.f39521c);
        d.a("networkTechnology", this.f39520b.i(h10), this.f39519a);
        d.a("networkType", this.f39520b.j(h10), this.f39519a);
    }

    private void c() {
        this.f39522d = System.currentTimeMillis();
        Object obj = this.f39519a.get("androidIdfa");
        if (obj == null || obj.toString().isEmpty()) {
            d.a("androidIdfa", this.f39520b.a(this.f39521c), this.f39519a);
        }
        Pair<String, Integer> c10 = this.f39520b.c(this.f39521c);
        if (c10 != null) {
            d.a("batteryState", c10.first, this.f39519a);
            d.a("batteryLevel", c10.second, this.f39519a);
        }
        d.a("systemAvailableMemory", Long.valueOf(this.f39520b.n(this.f39521c)), this.f39519a);
        d.a("availableStorage", Long.valueOf(this.f39520b.b()), this.f39519a);
    }

    private void d() {
        d.a("osType", this.f39520b.k(), this.f39519a);
        d.a("osVersion", this.f39520b.l(), this.f39519a);
        d.a("deviceModel", this.f39520b.e(), this.f39519a);
        d.a("deviceManufacturer", this.f39520b.f(), this.f39519a);
        d.a("carrier", this.f39520b.d(this.f39521c), this.f39519a);
        d.a("physicalMemory", Long.valueOf(this.f39520b.m(this.f39521c)), this.f39519a);
        d.a("totalStorage", Long.valueOf(this.f39520b.o()), this.f39519a);
        c();
        b();
    }

    private synchronized void e() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f39522d >= this.f39524f) {
            c();
        }
        if (currentTimeMillis - this.f39523e >= this.f39525g) {
            b();
        }
    }

    @Nullable
    public b a(boolean z10) {
        e();
        if (!d.m(this.f39519a, "osType", "osVersion", "deviceManufacturer", "deviceModel")) {
            return null;
        }
        if (!z10 || !this.f39519a.containsKey("androidIdfa")) {
            return new b("iglu:com.snowplowanalytics.snowplow/mobile_context/jsonschema/1-0-2", (Object) this.f39519a);
        }
        HashMap hashMap = new HashMap(this.f39519a);
        hashMap.remove("androidIdfa");
        return new b("iglu:com.snowplowanalytics.snowplow/mobile_context/jsonschema/1-0-2", (Object) hashMap);
    }

    j(@NonNull Context context) {
        this(100, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS, new a(), context);
    }
}
