package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mppoker.GameManager;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import vf.b;
import vf.k0;

public abstract class MfTableServiceDelegate implements k0.a {
    public MfTableServiceDelegate() {
        f0.M.post(new b8(this));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfTableServiceDelegate mfTableServiceDelegate) {
        k0.h(mfTableServiceDelegate);
    }

    public void C(int i10, @NotNull b bVar, boolean z10) {
    }

    public void D(int i10, int i11, boolean z10) {
    }

    public void G() {
        k0.a.C0702a.b(this);
    }

    public void J(long j10) {
        k0.a.C0702a.g(this, j10);
    }

    public void K(long j10) {
    }

    public void L() {
        k0.a.C0702a.p(this);
    }

    public void S() {
    }

    public void T(long j10, @NotNull GameManager.Message message) {
    }

    public void V(int i10) {
        k0.a.C0702a.v(this, i10);
    }

    public void W() {
    }

    public void X() {
        k0.a.C0702a.c(this);
    }

    public void Z(int i10, boolean z10) {
    }

    public final void b() {
        k0.T(this);
    }

    public void d0(@NotNull b bVar, int i10) {
    }

    public void h0(long j10) {
        k0.a.C0702a.r(this, j10);
    }

    public void j0(@NotNull b bVar) {
    }

    public void k0() {
    }

    public void n0(@NotNull String str) {
        k0.a.C0702a.k(this, str);
    }

    public void o0() {
        k0.a.C0702a.a(this);
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        k0.a.C0702a.d(this, fragment, z10);
    }

    public void p0(long j10, @NotNull GameManager.Message message) {
    }

    public void s0() {
        k0.a.C0702a.x(this);
    }

    public void t0(boolean z10) {
        k0.a.C0702a.u(this, z10);
    }

    public void w0() {
        k0.a.C0702a.s(this);
    }

    public void x() {
        k0.a.C0702a.l(this);
    }

    public void z(int i10) {
    }
}
