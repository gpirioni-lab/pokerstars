package i1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.m1;

@RequiresApi
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final m1 f11647a;

    /* renamed from: b  reason: collision with root package name */
    private long f11648b = -1;

    /* renamed from: c  reason: collision with root package name */
    private w2 f11649c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11650a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.impl.w2[] r0 = androidx.camera.core.impl.w2.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11650a = r0
                androidx.camera.core.impl.w2 r1 = androidx.camera.core.impl.w2.REALTIME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11650a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.impl.w2 r1 = androidx.camera.core.impl.w2.UPTIME     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: i1.d.a.<clinit>():void");
        }
    }

    public d(@NonNull m1 m1Var, @Nullable w2 w2Var) {
        this.f11647a = m1Var;
        this.f11649c = w2Var;
    }

    private long a() {
        long j10 = Long.MAX_VALUE;
        long j11 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            long b10 = this.f11647a.b();
            long a10 = this.f11647a.a();
            long b11 = this.f11647a.b();
            long j12 = b11 - b10;
            if (i10 == 0 || j12 < j10) {
                j11 = a10 - ((b10 + b11) >> 1);
                j10 = j12;
            }
        }
        return Math.max(0, j11);
    }

    private boolean c(long j10) {
        if (Math.abs(j10 - this.f11647a.a()) < Math.abs(j10 - this.f11647a.b())) {
            return true;
        }
        return false;
    }

    public long b(long j10) {
        if (this.f11649c == null) {
            if (c(j10)) {
                e2.l("VideoTimebaseConverter", "Detected video buffer timestamp is close to realtime.");
                this.f11649c = w2.REALTIME;
            } else {
                this.f11649c = w2.UPTIME;
            }
        }
        int i10 = a.f11650a[this.f11649c.ordinal()];
        if (i10 == 1) {
            if (this.f11648b == -1) {
                this.f11648b = a();
            }
            return j10 - this.f11648b;
        } else if (i10 == 2) {
            return j10;
        } else {
            throw new AssertionError("Unknown timebase: " + this.f11649c);
        }
    }
}
