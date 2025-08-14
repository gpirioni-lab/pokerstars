package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.e;

class l {

    /* renamed from: a  reason: collision with root package name */
    private final c f1610a = new a();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private CancellationSignal f1611b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private e f1612c;

    class a implements c {
        a() {
        }

        @NonNull
        public e a() {
            return new e();
        }

        @RequiresApi
        @NonNull
        public CancellationSignal b() {
            return b.b();
        }
    }

    @RequiresApi
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    @VisibleForTesting
    interface c {
        @NonNull
        e a();

        @RequiresApi
        @NonNull
        CancellationSignal b();
    }

    l() {
    }

    /* access modifiers changed from: package-private */
    public void a() {
        CancellationSignal cancellationSignal = this.f1611b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f1611b = null;
        }
        e eVar = this.f1612c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f1612c = null;
        }
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    @NonNull
    public CancellationSignal b() {
        if (this.f1611b == null) {
            this.f1611b = this.f1610a.b();
        }
        return this.f1611b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e c() {
        if (this.f1612c == null) {
            this.f1612c = this.f1610a.a();
        }
        return this.f1612c;
    }
}
