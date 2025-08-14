package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.t;
import androidx.camera.core.k0;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import m0.a;
import n0.f0;
import u0.f;

@RequiresApi
public class c2 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final t f1676a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final d2 f1677b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f1678c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1679d = false;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c.a<Integer> f1680e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private t.c f1681f;

    c2(@NonNull t tVar, @NonNull f0 f0Var, @NonNull Executor executor) {
        this.f1676a = tVar;
        this.f1677b = new d2(f0Var, 0);
        this.f1678c = executor;
    }

    private void d() {
        c.a<Integer> aVar = this.f1680e;
        if (aVar != null) {
            aVar.f(new n.a("Cancelled by another setExposureCompensationIndex()"));
            this.f1680e = null;
        }
        t.c cVar = this.f1681f;
        if (cVar != null) {
            this.f1676a.Y(cVar);
            this.f1681f = null;
        }
    }

    static k0 e(f0 f0Var) {
        return new d2(f0Var, 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean g(int i10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num != null && num2 != null) {
            int intValue = num.intValue();
            if ((intValue != 2 && intValue != 3 && intValue != 4) || num2.intValue() != i10) {
                return false;
            }
            aVar.c(Integer.valueOf(i10));
            return true;
        } else if (num2 == null || num2.intValue() != i10) {
            return false;
        } else {
            aVar.c(Integer.valueOf(i10));
            return true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(c.a aVar, int i10) {
        boolean z10;
        boolean z11 = false;
        if (!this.f1679d) {
            this.f1677b.e(0);
            aVar.f(new n.a("Camera is not active."));
            return;
        }
        d();
        if (this.f1680e == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "mRunningCompleter should be null when starting set a new exposure compensation value");
        if (this.f1681f == null) {
            z11 = true;
        }
        i.j(z11, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        z1 z1Var = new z1(i10, aVar);
        this.f1681f = z1Var;
        this.f1680e = aVar;
        this.f1676a.t(z1Var);
        this.f1676a.i0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object i(int i10, c.a aVar) throws Exception {
        this.f1678c.execute(new b2(this, aVar, i10));
        return "setExposureCompensationIndex[" + i10 + "]";
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public k0 f() {
        return this.f1677b;
    }

    /* access modifiers changed from: package-private */
    public void j(boolean z10) {
        if (z10 != this.f1679d) {
            this.f1679d = z10;
            if (!z10) {
                this.f1677b.e(0);
                d();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull a.C0162a aVar) {
        aVar.e(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f1677b.a()));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Integer> l(int i10) {
        if (!this.f1677b.c()) {
            return f.f(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range<Integer> d10 = this.f1677b.d();
        if (!d10.contains(Integer.valueOf(i10))) {
            return f.f(new IllegalArgumentException("Requested ExposureCompensation " + i10 + " is not within valid range [" + d10.getUpper() + ".." + d10.getLower() + "]"));
        }
        this.f1677b.e(i10);
        return f.j(c.a(new a2(this, i10)));
    }
}
