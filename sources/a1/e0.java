package a1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e3;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.o3;
import androidx.core.util.i;
import java.util.Collections;
import u0.c;
import u0.f;

@RequiresApi
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    private final e3.b f45a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final b0 f46b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final j0 f47c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private x f48d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private x f49e;

    class a implements c<e3> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o3 f50a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ u f51b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ u f52c;

        a(o3 o3Var, u uVar, u uVar2) {
            this.f50a = o3Var;
            this.f51b = uVar;
            this.f52c = uVar2;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable e3 e3Var) {
            i.g(e3Var);
            e0.this.f46b.b(e3Var);
            e0.this.f46b.a(this.f50a);
            e0.this.h(this.f51b, this.f50a, this.f52c, e3Var);
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f50a.z();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f54a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.e3$b[] r0 = androidx.camera.core.e3.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f54a = r0
                androidx.camera.core.e3$b r1 = androidx.camera.core.e3.b.APPLY_CROP_ROTATE_AND_MIRRORING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f54a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.e3$b r1 = androidx.camera.core.e3.b.USE_SURFACE_TEXTURE_TRANSFORM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.e0.b.<clinit>():void");
        }
    }

    public e0(@NonNull j0 j0Var, @NonNull e3.b bVar, @NonNull b0 b0Var) {
        this.f47c = j0Var;
        this.f45a = bVar;
        this.f46b = b0Var;
    }

    @NonNull
    private u c(@NonNull u uVar) {
        Size size;
        int i10 = b.f54a[this.f45a.ordinal()];
        if (i10 == 1) {
            Size B = uVar.B();
            Rect w10 = uVar.w();
            int z10 = uVar.z();
            boolean y10 = uVar.y();
            if (r.f(z10)) {
                size = new Size(w10.height(), w10.width());
            } else {
                size = r.h(w10);
            }
            Size size2 = size;
            Matrix matrix = new Matrix(uVar.A());
            matrix.postConcat(r.d(r.n(B), new RectF(w10), z10, y10));
            return new u(uVar.C(), size2, uVar.x(), matrix, false, r.l(size2), 0, false);
        } else if (i10 == 2) {
            return new u(uVar.C(), uVar.B(), uVar.x(), uVar.A(), false, uVar.w(), uVar.z(), uVar.y());
        } else {
            throw new AssertionError("Unknown GlTransformOptions: " + this.f45a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        x xVar = this.f48d;
        if (xVar != null) {
            for (u c10 : xVar.b()) {
                c10.c();
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(e3 e3Var, u uVar, u uVar2, o3.g gVar) {
        int b10 = gVar.b() - e3Var.c();
        if (uVar.y()) {
            b10 = -b10;
        }
        uVar2.K(r.q(b10));
    }

    private void g(@NonNull u uVar, @NonNull u uVar2) {
        u uVar3 = uVar2;
        f.b(uVar3.t(this.f45a, uVar.B(), uVar.w(), uVar.z(), uVar.y()), new a(uVar.u(this.f47c), uVar, uVar2), t0.a.d());
    }

    public void f() {
        this.f46b.release();
        t0.a.d().execute(new d0(this));
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull u uVar, @NonNull o3 o3Var, @NonNull u uVar2, @NonNull e3 e3Var) {
        o3Var.x(t0.a.d(), new c0(e3Var, uVar, uVar2));
    }

    @NonNull
    public x i(@NonNull x xVar) {
        q.a();
        boolean z10 = true;
        if (xVar.b().size() != 1) {
            z10 = false;
        }
        i.b(z10, "Multiple input stream not supported yet.");
        this.f49e = xVar;
        u uVar = xVar.b().get(0);
        u c10 = c(uVar);
        g(uVar, c10);
        x a10 = x.a(Collections.singletonList(c10));
        this.f48d = a10;
        return a10;
    }
}
