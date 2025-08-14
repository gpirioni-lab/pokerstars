package s0;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.n1;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RequiresApi
class b0 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final n1.o f14599a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Rect f14600b;

    /* renamed from: c  reason: collision with root package name */
    private final int f14601c;

    /* renamed from: d  reason: collision with root package name */
    private final int f14602d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f14603e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final h0 f14604f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final String f14605g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final List<Integer> f14606h = new ArrayList();

    b0(@NonNull p0 p0Var, @Nullable n1.o oVar, @NonNull Rect rect, int i10, int i11, @NonNull Matrix matrix, @NonNull h0 h0Var) {
        this.f14599a = oVar;
        this.f14602d = i11;
        this.f14601c = i10;
        this.f14600b = rect;
        this.f14603e = matrix;
        this.f14604f = h0Var;
        this.f14605g = String.valueOf(p0Var.hashCode());
        List<s0> a10 = p0Var.a();
        Objects.requireNonNull(a10);
        for (s0 id2 : a10) {
            this.f14606h.add(Integer.valueOf(id2.getId()));
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect a() {
        return this.f14600b;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f14602d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n1.o c() {
        return this.f14599a;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f14601c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Matrix e() {
        return this.f14603e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Integer> f() {
        return this.f14606h;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String g() {
        return this.f14605g;
    }

    /* access modifiers changed from: package-private */
    public boolean h() {
        return this.f14604f.isAborted();
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return c() == null;
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull n1.p pVar) {
        this.f14604f.a(pVar);
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull v1 v1Var) {
        this.f14604f.c(v1Var);
    }

    /* access modifiers changed from: package-private */
    public void l() {
        this.f14604f.e();
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull r1 r1Var) {
        this.f14604f.b(r1Var);
    }
}
