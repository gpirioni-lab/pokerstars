package qo;

public final class d {

    /* renamed from: f  reason: collision with root package name */
    private static d f45912f;

    /* renamed from: a  reason: collision with root package name */
    private e f45913a;

    /* renamed from: b  reason: collision with root package name */
    private e f45914b;

    /* renamed from: c  reason: collision with root package name */
    private e f45915c;

    /* renamed from: d  reason: collision with root package name */
    private e f45916d;

    /* renamed from: e  reason: collision with root package name */
    private e f45917e;

    protected d() {
        k kVar = k.f45926a;
        o oVar = o.f45930a;
        b bVar = b.f45911a;
        f fVar = f.f45922a;
        h hVar = h.f45923a;
        i iVar = i.f45924a;
        this.f45913a = new e(new c[]{kVar, oVar, bVar, fVar, hVar, iVar});
        this.f45914b = new e(new c[]{m.f45928a, kVar, oVar, bVar, fVar, hVar, iVar});
        j jVar = j.f45925a;
        l lVar = l.f45927a;
        this.f45915c = new e(new c[]{jVar, lVar, oVar, hVar, iVar});
        this.f45916d = new e(new c[]{jVar, n.f45929a, lVar, oVar, iVar});
        this.f45917e = new e(new c[]{lVar, oVar, iVar});
    }

    public static d a() {
        if (f45912f == null) {
            f45912f = new d();
        }
        return f45912f;
    }

    public g b(Object obj) {
        Class<?> cls;
        String str;
        e eVar = this.f45913a;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        g gVar = (g) eVar.b(cls);
        if (gVar != null) {
            return gVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("No instant converter found for type: ");
        if (obj == null) {
            str = "null";
        } else {
            str = obj.getClass().getName();
        }
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }

    public String toString() {
        return "ConverterManager[" + this.f45913a.d() + " instant," + this.f45914b.d() + " partial," + this.f45915c.d() + " duration," + this.f45916d.d() + " period," + this.f45917e.d() + " interval]";
    }
}
