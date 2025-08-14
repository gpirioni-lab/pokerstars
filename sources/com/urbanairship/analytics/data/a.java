package com.urbanairship.analytics.data;

import androidx.annotation.NonNull;
import com.google.android.gms.gcm.Task;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import com.urbanairship.util.UAMathUtil;
import java.util.Map;

class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f36526a;

    public a(@NonNull Map<String, String> map) {
        this.f36526a = map;
    }

    /* access modifiers changed from: package-private */
    public int a() {
        String str = this.f36526a.get("X-UA-Max-Batch");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str) * 1024, Task.EXTRAS_LIMIT_BYTES, 512000);
        }
        return Task.EXTRAS_LIMIT_BYTES;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        String str = this.f36526a.get("X-UA-Max-Total");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str) * 1024, Task.EXTRAS_LIMIT_BYTES, 5242880);
        }
        return Task.EXTRAS_LIMIT_BYTES;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        String str = this.f36526a.get("X-UA-Min-Batch-Interval");
        if (str != null) {
            return UAMathUtil.constrain(Integer.parseInt(str), SrvAppDelegateImpl.MILLIS_IN_MINUTE, 604800000);
        }
        return SrvAppDelegateImpl.MILLIS_IN_MINUTE;
    }
}
