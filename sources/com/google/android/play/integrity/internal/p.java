package com.google.android.play.integrity.internal;

final class p extends l {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ v f17592a;

    p(v vVar) {
        this.f17592a = vVar;
    }

    public final void b() {
        v vVar = this.f17592a;
        if (vVar.f17610n != null) {
            vVar.f17599c.d("Unbind from service.", new Object[0]);
            v vVar2 = this.f17592a;
            vVar2.f17598b.unbindService(vVar2.f17609m);
            this.f17592a.f17604h = false;
            this.f17592a.f17610n = null;
            this.f17592a.f17609m = null;
        }
        this.f17592a.t();
    }
}
