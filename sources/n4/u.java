package n4;

import java.util.ArrayList;
import java.util.List;
import o4.a;
import s4.s;
import t4.b;

public class u implements c, a.b {

    /* renamed from: a  reason: collision with root package name */
    private final String f12781a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12782b;

    /* renamed from: c  reason: collision with root package name */
    private final List<a.b> f12783c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final s.a f12784d;

    /* renamed from: e  reason: collision with root package name */
    private final a<?, Float> f12785e;

    /* renamed from: f  reason: collision with root package name */
    private final a<?, Float> f12786f;

    /* renamed from: g  reason: collision with root package name */
    private final a<?, Float> f12787g;

    public u(b bVar, s sVar) {
        this.f12781a = sVar.c();
        this.f12782b = sVar.g();
        this.f12784d = sVar.f();
        a<Float, Float> a10 = sVar.e().a();
        this.f12785e = a10;
        a<Float, Float> a11 = sVar.b().a();
        this.f12786f = a11;
        a<Float, Float> a12 = sVar.d().a();
        this.f12787g = a12;
        bVar.i(a10);
        bVar.i(a11);
        bVar.i(a12);
        a10.a(this);
        a11.a(this);
        a12.a(this);
    }

    public void a() {
        for (int i10 = 0; i10 < this.f12783c.size(); i10++) {
            this.f12783c.get(i10).a();
        }
    }

    public void b(List<c> list, List<c> list2) {
    }

    /* access modifiers changed from: package-private */
    public void c(a.b bVar) {
        this.f12783c.add(bVar);
    }

    public a<?, Float> d() {
        return this.f12786f;
    }

    public a<?, Float> f() {
        return this.f12787g;
    }

    public a<?, Float> i() {
        return this.f12785e;
    }

    /* access modifiers changed from: package-private */
    public s.a j() {
        return this.f12784d;
    }

    public boolean k() {
        return this.f12782b;
    }
}
