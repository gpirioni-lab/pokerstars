package eb;

import i9.a;
import j9.b;
import p8.c;
import sa.r0;
import sa.z;

public class p extends a {

    /* renamed from: b  reason: collision with root package name */
    private final String f25198b;

    /* renamed from: c  reason: collision with root package name */
    private final r0 f25199c;

    /* renamed from: d  reason: collision with root package name */
    private final Exception f25200d;

    /* renamed from: e  reason: collision with root package name */
    private c f25201e;

    /* renamed from: f  reason: collision with root package name */
    private z f25202f;

    public p(String str, r0 r0Var, z zVar, Exception exc) {
        super("TaskFailedEvent");
        this.f25198b = str;
        this.f25199c = r0Var;
        this.f25200d = exc;
        this.f25202f = zVar;
    }

    public void a(b bVar) {
        ((db.a) bVar).t(this);
    }

    public Exception b() {
        return this.f25200d;
    }

    public c c() {
        return this.f25201e;
    }

    public z d() {
        return this.f25202f;
    }

    public String e() {
        return this.f25198b;
    }

    public r0 f() {
        return this.f25199c;
    }

    public p(String str, r0 r0Var, z zVar, c cVar, Exception exc) {
        super("TaskFailedEvent");
        this.f25198b = str;
        this.f25199c = r0Var;
        this.f25200d = exc;
        this.f25201e = cVar;
        this.f25202f = zVar;
    }
}
