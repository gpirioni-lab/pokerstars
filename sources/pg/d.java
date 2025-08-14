package pg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.a;
import eg.f;
import ug.e;
import vg.c;

public class d extends f {
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public f f39450d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f39451e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f39452f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f39453g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d() {
        /*
            r5 = this;
            vg.c r0 = new vg.c
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MINUTES
            r2 = 30
            r0.<init>(r2, r1)
            vg.c r4 = new vg.c
            r4.<init>(r2, r1)
            r5.<init>(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pg.d.<init>():void");
    }

    @NonNull
    public c a() {
        f fVar = this.f39450d;
        return (fVar == null || this.f39453g) ? this.f38315b : fVar.f38315b;
    }

    @NonNull
    public c b() {
        f fVar = this.f39450d;
        return (fVar == null || this.f39452f) ? this.f38314a : fVar.f38314a;
    }

    @Nullable
    public a<e> c() {
        f fVar = this.f39450d;
        if (fVar == null) {
            return null;
        }
        return fVar.c();
    }

    public d(@NonNull c cVar, @NonNull c cVar2) {
        super(cVar, cVar2);
    }
}
