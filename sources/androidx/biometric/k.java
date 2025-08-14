package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

public class k extends u0 {
    @Nullable
    private Executor B;
    @Nullable
    private BiometricPrompt.a C;
    @Nullable
    private BiometricPrompt.d I;
    @Nullable
    private BiometricPrompt.c K;
    @Nullable
    private a L;
    @Nullable
    private l O;
    @Nullable
    private DialogInterface.OnClickListener P;
    @Nullable
    private CharSequence Q;
    private int R = 0;
    private boolean S;
    private boolean T;
    private boolean X;
    private boolean Y;
    private boolean Z;
    @Nullable

    /* renamed from: a0  reason: collision with root package name */
    private d0<BiometricPrompt.b> f1596a0;
    @Nullable

    /* renamed from: f0  reason: collision with root package name */
    private d0<d> f1597f0;
    @Nullable

    /* renamed from: g0  reason: collision with root package name */
    private d0<CharSequence> f1598g0;
    @Nullable

    /* renamed from: h0  reason: collision with root package name */
    private d0<Boolean> f1599h0;
    @Nullable

    /* renamed from: i0  reason: collision with root package name */
    private d0<Boolean> f1600i0;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f1601j0 = true;
    @Nullable

    /* renamed from: k0  reason: collision with root package name */
    private d0<Boolean> f1602k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f1603l0 = 0;
    @Nullable

    /* renamed from: m0  reason: collision with root package name */
    private d0<Integer> f1604m0;
    @Nullable

    /* renamed from: n0  reason: collision with root package name */
    private d0<CharSequence> f1605n0;

    class a extends BiometricPrompt.a {
        a() {
        }
    }

    private static final class b extends a.d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1607a;

        b(@Nullable k kVar) {
            this.f1607a = new WeakReference<>(kVar);
        }

        /* access modifiers changed from: package-private */
        public void a(int i10, @Nullable CharSequence charSequence) {
            if (this.f1607a.get() != null && !this.f1607a.get().X() && this.f1607a.get().V()) {
                this.f1607a.get().f0(new d(i10, charSequence));
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (this.f1607a.get() != null && this.f1607a.get().V()) {
                this.f1607a.get().g0(true);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable CharSequence charSequence) {
            if (this.f1607a.get() != null) {
                this.f1607a.get().h0(charSequence);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull BiometricPrompt.b bVar) {
            if (this.f1607a.get() != null && this.f1607a.get().V()) {
                if (bVar.a() == -1) {
                    bVar = new BiometricPrompt.b(bVar.b(), this.f1607a.get().P());
                }
                this.f1607a.get().i0(bVar);
            }
        }
    }

    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f1608a = new Handler(Looper.getMainLooper());

        c() {
        }

        public void execute(Runnable runnable) {
            this.f1608a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<k> f1609a;

        d(@Nullable k kVar) {
            this.f1609a = new WeakReference<>(kVar);
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f1609a.get() != null) {
                this.f1609a.get().w0(true);
            }
        }
    }

    private static <T> void A0(d0<T> d0Var, T t10) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            d0Var.setValue(t10);
        } else {
            d0Var.postValue(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public int B() {
        BiometricPrompt.d dVar = this.I;
        if (dVar != null) {
            return c.b(dVar, this.K);
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a C() {
        if (this.L == null) {
            this.L = new a(new b(this));
        }
        return this.L;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public d0<d> D() {
        if (this.f1597f0 == null) {
            this.f1597f0 = new d0<>();
        }
        return this.f1597f0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<CharSequence> E() {
        if (this.f1598g0 == null) {
            this.f1598g0 = new d0<>();
        }
        return this.f1598g0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<BiometricPrompt.b> F() {
        if (this.f1596a0 == null) {
            this.f1596a0 = new d0<>();
        }
        return this.f1596a0;
    }

    /* access modifiers changed from: package-private */
    public int G() {
        return this.R;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public l H() {
        if (this.O == null) {
            this.O = new l();
        }
        return this.O;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public BiometricPrompt.a I() {
        if (this.C == null) {
            this.C = new a();
        }
        return this.C;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Executor J() {
        Executor executor = this.B;
        return executor != null ? executor : new c();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public BiometricPrompt.c K() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence L() {
        BiometricPrompt.d dVar = this.I;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<CharSequence> M() {
        if (this.f1605n0 == null) {
            this.f1605n0 = new d0<>();
        }
        return this.f1605n0;
    }

    /* access modifiers changed from: package-private */
    public int N() {
        return this.f1603l0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Integer> O() {
        if (this.f1604m0 == null) {
            this.f1604m0 = new d0<>();
        }
        return this.f1604m0;
    }

    /* access modifiers changed from: package-private */
    public int P() {
        int B2 = B();
        if (!c.d(B2) || c.c(B2)) {
            return -1;
        }
        return 2;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public DialogInterface.OnClickListener Q() {
        if (this.P == null) {
            this.P = new d(this);
        }
        return this.P;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence R() {
        CharSequence charSequence = this.Q;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.I;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence S() {
        BiometricPrompt.d dVar = this.I;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence T() {
        BiometricPrompt.d dVar = this.I;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> U() {
        if (this.f1599h0 == null) {
            this.f1599h0 = new d0<>();
        }
        return this.f1599h0;
    }

    /* access modifiers changed from: package-private */
    public boolean V() {
        return this.T;
    }

    /* access modifiers changed from: package-private */
    public boolean W() {
        BiometricPrompt.d dVar = this.I;
        return dVar == null || dVar.f();
    }

    /* access modifiers changed from: package-private */
    public boolean X() {
        return this.X;
    }

    /* access modifiers changed from: package-private */
    public boolean Y() {
        return this.Y;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> Z() {
        if (this.f1602k0 == null) {
            this.f1602k0 = new d0<>();
        }
        return this.f1602k0;
    }

    /* access modifiers changed from: package-private */
    public boolean a0() {
        return this.f1601j0;
    }

    /* access modifiers changed from: package-private */
    public boolean b0() {
        return this.Z;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> c0() {
        if (this.f1600i0 == null) {
            this.f1600i0 = new d0<>();
        }
        return this.f1600i0;
    }

    /* access modifiers changed from: package-private */
    public boolean d0() {
        return this.S;
    }

    /* access modifiers changed from: package-private */
    public void e0() {
        this.C = null;
    }

    /* access modifiers changed from: package-private */
    public void f0(@Nullable d dVar) {
        if (this.f1597f0 == null) {
            this.f1597f0 = new d0<>();
        }
        A0(this.f1597f0, dVar);
    }

    /* access modifiers changed from: package-private */
    public void g0(boolean z10) {
        if (this.f1599h0 == null) {
            this.f1599h0 = new d0<>();
        }
        A0(this.f1599h0, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void h0(@Nullable CharSequence charSequence) {
        if (this.f1598g0 == null) {
            this.f1598g0 = new d0<>();
        }
        A0(this.f1598g0, charSequence);
    }

    /* access modifiers changed from: package-private */
    public void i0(@Nullable BiometricPrompt.b bVar) {
        if (this.f1596a0 == null) {
            this.f1596a0 = new d0<>();
        }
        A0(this.f1596a0, bVar);
    }

    /* access modifiers changed from: package-private */
    public void j0(boolean z10) {
        this.T = z10;
    }

    /* access modifiers changed from: package-private */
    public void k0(int i10) {
        this.R = i10;
    }

    /* access modifiers changed from: package-private */
    public void l0(@NonNull BiometricPrompt.a aVar) {
        this.C = aVar;
    }

    /* access modifiers changed from: package-private */
    public void m0(@NonNull Executor executor) {
        this.B = executor;
    }

    /* access modifiers changed from: package-private */
    public void n0(boolean z10) {
        this.X = z10;
    }

    /* access modifiers changed from: package-private */
    public void o0(@Nullable BiometricPrompt.c cVar) {
        this.K = cVar;
    }

    /* access modifiers changed from: package-private */
    public void p0(boolean z10) {
        this.Y = z10;
    }

    /* access modifiers changed from: package-private */
    public void q0(boolean z10) {
        if (this.f1602k0 == null) {
            this.f1602k0 = new d0<>();
        }
        A0(this.f1602k0, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void r0(boolean z10) {
        this.f1601j0 = z10;
    }

    /* access modifiers changed from: package-private */
    public void s0(@NonNull CharSequence charSequence) {
        if (this.f1605n0 == null) {
            this.f1605n0 = new d0<>();
        }
        A0(this.f1605n0, charSequence);
    }

    /* access modifiers changed from: package-private */
    public void t0(int i10) {
        this.f1603l0 = i10;
    }

    /* access modifiers changed from: package-private */
    public void u0(int i10) {
        if (this.f1604m0 == null) {
            this.f1604m0 = new d0<>();
        }
        A0(this.f1604m0, Integer.valueOf(i10));
    }

    /* access modifiers changed from: package-private */
    public void v0(boolean z10) {
        this.Z = z10;
    }

    /* access modifiers changed from: package-private */
    public void w0(boolean z10) {
        if (this.f1600i0 == null) {
            this.f1600i0 = new d0<>();
        }
        A0(this.f1600i0, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void x0(@Nullable CharSequence charSequence) {
        this.Q = charSequence;
    }

    /* access modifiers changed from: package-private */
    public void y0(@Nullable BiometricPrompt.d dVar) {
        this.I = dVar;
    }

    /* access modifiers changed from: package-private */
    public void z0(boolean z10) {
        this.S = z10;
    }
}
