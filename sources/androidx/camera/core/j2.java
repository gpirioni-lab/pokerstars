package androidx.camera.core;

import android.graphics.Matrix;
import android.media.ImageReader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.v2;

@RequiresApi
class j2 extends d {

    /* renamed from: d  reason: collision with root package name */
    private volatile v2 f2519d = null;

    /* renamed from: e  reason: collision with root package name */
    private volatile Long f2520e = null;

    /* renamed from: f  reason: collision with root package name */
    private volatile Integer f2521f = null;

    /* renamed from: g  reason: collision with root package name */
    private volatile Matrix f2522g = null;

    j2(@NonNull ImageReader imageReader) {
        super(imageReader);
    }

    private v1 l(v1 v1Var) {
        v2 v2Var;
        long j10;
        int i10;
        Matrix matrix;
        s1 G0 = v1Var.G0();
        if (this.f2519d != null) {
            v2Var = this.f2519d;
        } else {
            v2Var = G0.b();
        }
        if (this.f2520e != null) {
            j10 = this.f2520e.longValue();
        } else {
            j10 = G0.getTimestamp();
        }
        if (this.f2521f != null) {
            i10 = this.f2521f.intValue();
        } else {
            i10 = G0.c();
        }
        if (this.f2522g != null) {
            matrix = this.f2522g;
        } else {
            matrix = G0.d();
        }
        return new b3(v1Var, c2.e(v2Var, j10, i10, matrix));
    }

    @Nullable
    public v1 b() {
        return l(super.g());
    }

    @Nullable
    public v1 g() {
        return l(super.g());
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull v2 v2Var) {
        this.f2519d = v2Var;
    }
}
