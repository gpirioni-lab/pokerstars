package s0;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n;
import androidx.camera.core.n1;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi
@AutoValue
public abstract class p0 {
    /* access modifiers changed from: private */
    public /* synthetic */ void n(r1 r1Var) {
        boolean z10;
        boolean z11 = true;
        if (g() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i() == null) {
            z11 = false;
        }
        if (z10 && !z11) {
            n1.m g10 = g();
            Objects.requireNonNull(g10);
            g10.b(r1Var);
        } else if (!z11 || z10) {
            throw new IllegalStateException("One and only one callback is allowed.");
        } else {
            n1.n i10 = i();
            Objects.requireNonNull(i10);
            i10.onError(r1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(n1.p pVar) {
        n1.n i10 = i();
        Objects.requireNonNull(i10);
        Objects.requireNonNull(pVar);
        i10.onImageSaved(pVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(v1 v1Var) {
        n1.m g10 = g();
        Objects.requireNonNull(g10);
        Objects.requireNonNull(v1Var);
        g10.a(v1Var);
    }

    @NonNull
    public static p0 q(@NonNull Executor executor, @Nullable n1.m mVar, @Nullable n1.n nVar, @Nullable n1.o oVar, @NonNull Rect rect, @NonNull Matrix matrix, int i10, int i11, int i12, @NonNull List<n> list) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = true;
        if (nVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (oVar == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 == z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        i.b(z12, "onDiskCallback and outputFileOptions should be both null or both non-null.");
        if (nVar == null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (mVar != null) {
            z14 = false;
        }
        i.b(z14 ^ z13, "One and only one on-disk or in-memory callback should be present.");
        return new h(executor, mVar, nVar, oVar, rect, matrix, i10, i11, i12, list);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Executor d();

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Rect f();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract n1.m g();

    /* access modifiers changed from: package-private */
    public abstract int h();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract n1.n i();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract n1.o j();

    /* access modifiers changed from: package-private */
    public abstract int k();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Matrix l();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract List<n> m();

    /* access modifiers changed from: package-private */
    public void r(@NonNull r1 r1Var) {
        d().execute(new m0(this, r1Var));
    }

    /* access modifiers changed from: package-private */
    public void s(@Nullable n1.p pVar) {
        d().execute(new n0(this, pVar));
    }

    /* access modifiers changed from: package-private */
    public void t(@Nullable v1 v1Var) {
        d().execute(new o0(this, v1Var));
    }
}
