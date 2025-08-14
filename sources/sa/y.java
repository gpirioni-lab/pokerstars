package sa;

import com.liveperson.infra.i;
import gb.b;
import z6.a;

public class y implements a {

    /* renamed from: a  reason: collision with root package name */
    private a f28100a = new a.C0269a();

    y() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(b bVar) {
        this.f28100a.d(bVar);
        z6.b.a(i.instance.getApplicationContext(), bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(b bVar) {
        this.f28100a.c(bVar);
        z6.b.b(i.instance.getApplicationContext(), bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(boolean z10) {
        this.f28100a.x(z10);
        z6.b.c(i.instance.getApplicationContext(), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(boolean z10) {
        this.f28100a.f(z10);
        z6.b.d(i.instance.getApplicationContext(), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X() {
        this.f28100a.s();
        z6.b.e(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y() {
        this.f28100a.j();
        z6.b.f(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z() {
        this.f28100a.g();
        z6.b.g(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(g7.a aVar) {
        this.f28100a.r();
        this.f28100a.u(aVar.a());
        this.f28100a.h(aVar);
        z6.b.h(i.instance.getApplicationContext(), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(g7.a aVar) {
        this.f28100a.a();
        this.f28100a.p(aVar);
        z6.b.i(i.instance.getApplicationContext(), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0() {
        this.f28100a.q();
        z6.b.j(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0() {
        this.f28100a.l();
        z6.b.k(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0() {
        this.f28100a.b();
        z6.b.l(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(String str, int i10) {
        this.f28100a.m(str);
        this.f28100a.k(str, i10);
        z6.b.m(i.instance.getApplicationContext(), str, Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(r0 r0Var, String str) {
        this.f28100a.n(r0Var, str);
        z6.b.o(i.instance.getApplicationContext(), r0Var, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(z zVar, String str) {
        this.f28100a.t(zVar, str);
        z6.b.n(i.instance.getApplicationContext(), zVar, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(boolean z10) {
        this.f28100a.e(z10);
        z6.b.p(i.instance.getApplicationContext(), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(String str) {
        this.f28100a.o(str);
        z6.b.q(i.instance.getApplicationContext(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0() {
        this.f28100a.onTokenExpired();
        z6.b.r(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0() {
        this.f28100a.v();
        z6.b.u(i.instance.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(g7.b bVar) {
        this.f28100a.i(bVar);
        z6.b.s(i.instance.getApplicationContext(), bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(g7.b bVar, boolean z10) {
        this.f28100a.w(bVar, z10);
        z6.b.t(i.instance.getApplicationContext(), bVar, z10);
    }

    @Deprecated
    public void a() {
        this.f28100a.a();
    }

    public void b() {
        i.instance.postOnMainThread(new q(this));
    }

    public void c(b bVar) {
        i.instance.postOnMainThread(new m(this, bVar));
    }

    public void d(b bVar) {
        i.instance.postOnMainThread(new n(this, bVar));
    }

    public void e(boolean z10) {
        i.instance.postOnMainThread(new x(this, z10));
    }

    public void f(boolean z10) {
        i.instance.postOnMainThread(new v(this, z10));
    }

    public void g() {
        i.instance.postOnMainThread(new k(this));
    }

    public void h(g7.a aVar) {
        i.instance.postOnMainThread(new l(this, aVar));
    }

    public void i(g7.b bVar) {
        i.instance.postOnMainThread(new w(this, bVar));
    }

    public void j() {
        i.instance.postOnMainThread(new g(this));
    }

    public void k(String str, int i10) {
        i.instance.postOnMainThread(new f(this, str, i10));
    }

    public void l() {
        i.instance.postOnMainThread(new p(this));
    }

    @Deprecated
    public void m(String str) {
        this.f28100a.m(str);
    }

    @Deprecated
    public void n(r0 r0Var, String str) {
        i.instance.getApplicationHandler().post(new u(this, r0Var, str));
    }

    public void o(String str) {
        i.instance.postOnMainThread(new h(this, str));
    }

    public void o0(a aVar) {
        this.f28100a = aVar;
    }

    public void onTokenExpired() {
        i.instance.postOnMainThread(new s(this));
    }

    public void p(g7.a aVar) {
        i.instance.getApplicationHandler().post(new i(this, aVar));
    }

    public void q() {
        i.instance.postOnMainThread(new t(this));
    }

    @Deprecated
    public void r() {
        this.f28100a.r();
    }

    public void s() {
        i.instance.postOnMainThread(new r(this));
    }

    public void t(z zVar, String str) {
        i.instance.getApplicationHandler().post(new o(this, zVar, str));
    }

    @Deprecated
    public void u(f7.b bVar) {
        this.f28100a.u(bVar);
    }

    public void v() {
        i.instance.postOnMainThread(new d(this));
    }

    public void w(g7.b bVar, boolean z10) {
        i.instance.postOnMainThread(new j(this, bVar, z10));
    }

    public void x(boolean z10) {
        i.instance.postOnMainThread(new e(this, z10));
    }
}
