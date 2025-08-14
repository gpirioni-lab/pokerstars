package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.urbanairship.remotedata.RemoteData;

@RequiresApi
final class n {

    /* renamed from: a  reason: collision with root package name */
    private final long f2459a;

    /* renamed from: b  reason: collision with root package name */
    private final long f2460b;

    n(long j10, long j11) {
        this.f2459a = j10;
        this.f2460b = j11;
    }

    /* access modifiers changed from: package-private */
    public long a() {
        return this.f2460b;
    }

    /* access modifiers changed from: package-private */
    public long b() {
        return this.f2459a;
    }

    @NonNull
    public String toString() {
        return this.f2459a + "/" + this.f2460b;
    }

    n(double d10) {
        this((long) (d10 * 10000.0d), RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
    }
}
