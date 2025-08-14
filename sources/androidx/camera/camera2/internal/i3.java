package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import n0.f0;
import q0.f;

@RequiresApi
final class i3 {

    /* renamed from: a  reason: collision with root package name */
    private final t f1819a;

    /* renamed from: b  reason: collision with root package name */
    private final d0<Integer> f1820b = new d0<>(0);

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1821c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f1822d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1823e;

    /* renamed from: f  reason: collision with root package name */
    c.a<Void> f1824f;

    /* renamed from: g  reason: collision with root package name */
    boolean f1825g;

    i3(@NonNull t tVar, @NonNull f0 f0Var, @NonNull Executor executor) {
        this.f1819a = tVar;
        this.f1822d = executor;
        this.f1821c = f.c(f0Var);
        tVar.t(new g3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object h(boolean z10, c.a aVar) throws Exception {
        this.f1822d.execute(new h3(this, aVar, z10));
        return "enableTorch: " + z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        boolean z10;
        if (this.f1824f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if (num == null || num.intValue() != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 == this.f1825g) {
                this.f1824f.c(null);
                this.f1824f = null;
            }
        }
        return false;
    }

    private <T> void k(@NonNull d0<T> d0Var, T t10) {
        if (q.b()) {
            d0Var.setValue(t10);
        } else {
            d0Var.postValue(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public ListenableFuture<Void> d(boolean z10) {
        if (!this.f1821c) {
            e2.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            return u0.f.f(new IllegalStateException("No flash unit"));
        }
        k(this.f1820b, Integer.valueOf(z10 ? 1 : 0));
        return c.a(new f3(this, z10));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e */
    public void g(@Nullable c.a<Void> aVar, boolean z10) {
        if (!this.f1821c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else if (!this.f1823e) {
            k(this.f1820b, 0);
            if (aVar != null) {
                aVar.f(new n.a("Camera is not active."));
            }
        } else {
            this.f1825g = z10;
            this.f1819a.w(z10);
            k(this.f1820b, Integer.valueOf(z10 ? 1 : 0));
            c.a<Void> aVar2 = this.f1824f;
            if (aVar2 != null) {
                aVar2.f(new n.a("There is a new enableTorch being set"));
            }
            this.f1824f = aVar;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Integer> f() {
        return this.f1820b;
    }

    /* access modifiers changed from: package-private */
    public void j(boolean z10) {
        if (this.f1823e != z10) {
            this.f1823e = z10;
            if (!z10) {
                if (this.f1825g) {
                    this.f1825g = false;
                    this.f1819a.w(false);
                    k(this.f1820b, 0);
                }
                c.a<Void> aVar = this.f1824f;
                if (aVar != null) {
                    aVar.f(new n.a("Camera is not active."));
                    this.f1824f = null;
                }
            }
        }
    }
}
