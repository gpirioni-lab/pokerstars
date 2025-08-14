package com.pokerstars.mf;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Configuration;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.List;
import ld.f0;
import ld.r1;
import ld.s1;

public class x8 extends v {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final List<URL> f31830a;

    /* renamed from: b  reason: collision with root package name */
    private q8 f31831b;

    /* renamed from: c  reason: collision with root package name */
    private Intent f31832c;

    private static class a extends q8 {

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<x8> f31833b;

        /* renamed from: c  reason: collision with root package name */
        long f31834c = -1;

        a(@NonNull x8 x8Var) {
            this.f31833b = new WeakReference<>(x8Var);
        }

        /* access modifiers changed from: protected */
        public void k() {
            if (w.u()) {
                sd.a.e("PYR_179327_app_update", "required_app_update_displayed", Configuration.getCurrentNetworkConnectionType());
            }
            this.f31834c = System.currentTimeMillis();
        }

        /* access modifiers changed from: protected */
        public void l(int i10, int i11) {
            x8 x8Var = this.f31833b.get();
            if (x8Var != null) {
                x8Var.setProgressNumberFormat("%1d/%2d kB");
                x8Var.r(i10, i11);
            }
        }

        /* access modifiers changed from: protected */
        public void m() {
            this.f31834c = -1;
            x8 x8Var = this.f31833b.get();
            if (x8Var != null) {
                x8Var.i();
            }
        }

        /* access modifiers changed from: protected */
        public void p(@NonNull Intent intent) {
            if (w.u()) {
                sd.a.f("PYR_179327_app_update", "required_app_update_downloaded", Configuration.getCurrentNetworkConnectionType(), System.currentTimeMillis() - this.f31834c);
            }
            x8 x8Var = this.f31833b.get();
            if (x8Var != null) {
                x8Var.p(intent);
                x8Var.j();
            }
        }
    }

    public static abstract class b {
        public abstract void a(@NonNull v vVar);

        public void b(@NonNull v vVar) {
        }
    }

    public x8(@NonNull Context context, boolean z10, @NonNull List<URL> list, @Nullable b bVar) {
        super(context, s1.AppCompatAlertDialogStyle);
        this.f31830a = list;
        setCancelable(false);
        setTitle(r1.update_is_available);
        setProgressStyle(1);
        setProgressNumberFormat((String) null);
        if (z10) {
            setButton(-2, context.getString(r1.cancel), (DialogInterface.OnClickListener) null);
        }
        setButton(-3, context.getString(r1.retry), (DialogInterface.OnClickListener) null);
        setButton(-1, context.getString(r1.install), (DialogInterface.OnClickListener) null);
        setOnShowListener(new t8(this, bVar));
        setOnDismissListener(new u8(this, bVar));
    }

    /* access modifiers changed from: private */
    public void i() {
        f0.N1(f0.A0().getApplicationContext().getString(r1.error), 0);
        o(-3, true);
    }

    /* access modifiers changed from: private */
    public void j() {
        if (this.f31832c != null) {
            try {
                getContext().startActivity(this.f31832c);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        s();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(b bVar, DialogInterface dialogInterface) {
        o(-3, false);
        o(-1, false);
        q(-3, new v8(this));
        q(-1, new w8(this));
        if (bVar != null) {
            bVar.b(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar, DialogInterface dialogInterface) {
        q8 q8Var = this.f31831b;
        if (q8Var != null) {
            q8Var.f();
        }
        if (bVar != null) {
            bVar.a(this);
        }
    }

    private void o(int i10, boolean z10) {
        Button button = getButton(i10);
        if (button != null) {
            button.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public void p(@NonNull Intent intent) {
        this.f31832c = intent;
        o(-3, true);
        o(-1, true);
    }

    private void q(int i10, @Nullable View.OnClickListener onClickListener) {
        Button button = getButton(i10);
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    /* access modifiers changed from: private */
    public void r(int i10, int i11) {
        setProgress(t(i10));
        setMax(t(i11));
    }

    private static int t(int i10) {
        return i10 / 1024;
    }

    public void s() {
        o(-3, false);
        o(-1, false);
        a aVar = new a(this);
        this.f31831b = aVar;
        List<URL> list = this.f31830a;
        aVar.i((URL[]) list.toArray(new URL[list.size()]));
    }
}
