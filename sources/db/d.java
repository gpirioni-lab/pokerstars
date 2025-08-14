package db;

import bb.a;
import bb.c;
import bb.c0;
import bb.e0;
import bb.g;
import bb.i0;
import bb.j;
import bb.k;
import bb.l;
import bb.m0;
import bb.n;
import bb.n0;
import bb.p0;
import com.liveperson.infra.i;
import j9.b;
import java.util.ArrayList;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final c f24903a;

    /* renamed from: b  reason: collision with root package name */
    private final c f24904b;

    /* renamed from: c  reason: collision with root package name */
    private final c f24905c;

    /* renamed from: d  reason: collision with root package name */
    private final c f24906d;

    /* renamed from: e  reason: collision with root package name */
    private final c f24907e;

    /* renamed from: f  reason: collision with root package name */
    private final c f24908f;

    /* renamed from: g  reason: collision with root package name */
    private final c f24909g;

    /* renamed from: h  reason: collision with root package name */
    private final c f24910h;

    /* renamed from: i  reason: collision with root package name */
    private final c f24911i;

    /* renamed from: j  reason: collision with root package name */
    private final c f24912j;

    /* renamed from: k  reason: collision with root package name */
    private final c f24913k;

    /* renamed from: l  reason: collision with root package name */
    private final c f24914l;

    /* renamed from: m  reason: collision with root package name */
    private final c f24915m;

    /* renamed from: n  reason: collision with root package name */
    private final i f24916n;

    /* renamed from: o  reason: collision with root package name */
    private List<c> f24917o = c();

    /* renamed from: p  reason: collision with root package name */
    private List<c> f24918p = e();

    /* renamed from: q  reason: collision with root package name */
    private List<c> f24919q = g();

    /* renamed from: r  reason: collision with root package name */
    private List<c> f24920r = b();

    public d(j9.c<b> cVar, i iVar, String str) {
        this.f24916n = iVar;
        i iVar2 = i.instance;
        String hostVersion = iVar2.getHostVersion();
        l lVar = new l(iVar2.getApplicationContext(), iVar.d(), str);
        this.f24903a = lVar;
        lVar.g(new e(cVar, lVar.getClass().getSimpleName()));
        this.f24904b = new e0(iVar.d());
        this.f24905c = new k(iVar.d());
        this.f24906d = new n0(iVar.d());
        a aVar = new a(iVar.d());
        this.f24907e = aVar;
        aVar.g(new e(cVar, aVar.getClass().getSimpleName()));
        this.f24908f = new c0(iVar.d(), iVar.b(), hostVersion);
        p0 p0Var = new p0(iVar.d());
        this.f24909g = p0Var;
        p0Var.g(new e(cVar, p0Var.getClass().getSimpleName()));
        this.f24910h = new m0(str);
        bb.i iVar3 = new bb.i();
        this.f24913k = iVar3;
        iVar3.g(new e(cVar, iVar3.getClass().getSimpleName()));
        this.f24911i = new n(iVar.b(), iVar.a(), iVar.e());
        i0 i0Var = new i0(iVar.d(), iVar.f());
        this.f24912j = i0Var;
        i0Var.g(new e(cVar, i0Var.getClass().getSimpleName()));
        g gVar = new g(iVar.d());
        this.f24914l = gVar;
        gVar.g(new e(cVar, gVar.getClass().getSimpleName()));
        j jVar = new j();
        this.f24915m = jVar;
        jVar.g(new e(cVar, jVar.getClass().getSimpleName()));
    }

    private void a() {
        this.f24915m.f();
        this.f24915m.a(this.f24904b);
        this.f24915m.a(this.f24905c);
        this.f24915m.a(this.f24906d);
        this.f24915m.a(this.f24911i);
        this.f24915m.a(this.f24908f);
        this.f24915m.a(this.f24910h);
    }

    private List<c> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24914l);
        return arrayList;
    }

    private void d() {
        this.f24915m.f();
        this.f24915m.a(this.f24911i);
        this.f24915m.a(this.f24908f);
    }

    private void f() {
        this.f24915m.f();
        this.f24915m.a(this.f24905c);
        this.f24915m.a(this.f24906d);
        this.f24915m.a(this.f24910h);
        this.f24915m.a(this.f24904b);
    }

    public List<c> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24903a);
        arrayList.add(this.f24909g);
        arrayList.add(this.f24907e);
        arrayList.add(this.f24915m);
        arrayList.add(this.f24912j);
        return arrayList;
    }

    public List<c> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24909g);
        arrayList.add(this.f24915m);
        arrayList.add(this.f24912j);
        return arrayList;
    }

    public List<c> g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24915m);
        arrayList.add(this.f24903a);
        return arrayList;
    }

    public List<c> h() {
        return this.f24920r;
    }

    public List<c> i() {
        a();
        return this.f24917o;
    }

    public List<c> j() {
        d();
        return this.f24918p;
    }

    public List<c> k() {
        f();
        return this.f24919q;
    }
}
