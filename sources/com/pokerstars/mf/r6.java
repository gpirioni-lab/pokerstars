package com.pokerstars.mf;

import android.content.SharedPreferences;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRPinAction;
import java.lang.ref.WeakReference;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class r6 {

    /* renamed from: a  reason: collision with root package name */
    private Authentication.Listener f31620a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public WeakReference<r9> f31621b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public String f31622c = "";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f31623d = "rsaPin";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f31624e = "MfRSAPreference";

    public static final class a extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r6 f31625a;

        a(r6 r6Var) {
            this.f31625a = r6Var;
        }

        public void onActivateRsa(long j10) {
            r9 r9Var;
            super.onActivateRsa(j10);
            if (!r.E(this.f31625a.f31622c)) {
                r6 r6Var = this.f31625a;
                r6Var.l(r6Var.f31622c);
            }
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.g();
            }
            this.f31625a.j();
        }

        public void onActivateRsaError(@NotNull Error error) {
            r9 r9Var;
            super.onActivateRsaError(error);
            this.f31625a.l("");
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.onError(error.getErrStr());
            }
            this.f31625a.j();
        }

        public void onChangeRsaState(long j10) {
            r9 r9Var;
            super.onChangeRsaState(j10);
            if (!r.E(this.f31625a.f31622c)) {
                r6 r6Var = this.f31625a;
                r6Var.l(r6Var.f31622c);
            }
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.l();
            }
            this.f31625a.j();
        }

        public void onChangeRsaStateError(@NotNull Error error) {
            r9 r9Var;
            super.onChangeRsaStateError(error);
            this.f31625a.l("");
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.onError(error.getErrStr());
            }
            this.f31625a.j();
        }

        public void onValidateRsaSerialNumber(long j10) {
            r9 r9Var;
            super.onValidateRsaSerialNumber(j10);
            if (!r.E(this.f31625a.f31622c)) {
                r6 r6Var = this.f31625a;
                r6Var.l(r6Var.f31622c);
            }
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.b();
            }
            this.f31625a.j();
        }

        public void onValidateRsaSerialNumberError(@NotNull Error error) {
            r9 r9Var;
            super.onValidateRsaSerialNumberError(error);
            this.f31625a.l("");
            WeakReference b10 = this.f31625a.f31621b;
            if (!(b10 == null || (r9Var = (r9) b10.get()) == null)) {
                r9Var.onError(error.getErrStr());
            }
            this.f31625a.j();
        }
    }

    public r6(@NotNull r9 r9Var) {
        this.f31621b = new WeakReference<>(r9Var);
    }

    private final void g() {
        this.f31620a = new a(this);
    }

    private final void h() {
        Authentication.Listener listener = this.f31620a;
        if (listener != null) {
            listener.delete();
        }
        this.f31620a = null;
    }

    private final SharedPreferences i() {
        return f0.y0().getSharedPreferences(this.f31624e, 0);
    }

    /* access modifiers changed from: private */
    public final void j() {
        h();
    }

    /* access modifiers changed from: private */
    public final void l(String str) {
        i().edit().putString(this.f31623d, str).apply();
    }

    public final void e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f31622c = str;
        g();
        Authentication.activateRsa(str, str2, str3);
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull PYRPinAction pYRPinAction, @NotNull String str3) {
        this.f31622c = str;
        g();
        Authentication.changeRsaState(str, str2, pYRPinAction, str3);
    }

    public final void k(@NotNull String str, @NotNull String str2) {
        Authentication.reconnectRSA(str, str2);
    }

    public final void m(@NotNull String str) {
        g();
        Authentication.validateRsaSerialNumber(str);
    }
}
