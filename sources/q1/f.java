package q1;

import java.util.ArrayList;
import java.util.List;

public class f implements d {

    /* renamed from: a  reason: collision with root package name */
    public d f13803a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13804b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13805c = false;

    /* renamed from: d  reason: collision with root package name */
    p f13806d;

    /* renamed from: e  reason: collision with root package name */
    a f13807e = a.UNKNOWN;

    /* renamed from: f  reason: collision with root package name */
    int f13808f;

    /* renamed from: g  reason: collision with root package name */
    public int f13809g;

    /* renamed from: h  reason: collision with root package name */
    int f13810h = 1;

    /* renamed from: i  reason: collision with root package name */
    g f13811i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f13812j = false;

    /* renamed from: k  reason: collision with root package name */
    List<d> f13813k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    List<f> f13814l = new ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f13806d = pVar;
    }

    public void a(d dVar) {
        for (f fVar : this.f13814l) {
            if (!fVar.f13812j) {
                return;
            }
        }
        this.f13805c = true;
        d dVar2 = this.f13803a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f13804b) {
            this.f13806d.a(this);
            return;
        }
        f fVar2 = null;
        int i10 = 0;
        for (f next : this.f13814l) {
            if (!(next instanceof g)) {
                i10++;
                fVar2 = next;
            }
        }
        if (fVar2 != null && i10 == 1 && fVar2.f13812j) {
            g gVar = this.f13811i;
            if (gVar != null) {
                if (gVar.f13812j) {
                    this.f13808f = this.f13810h * gVar.f13809g;
                } else {
                    return;
                }
            }
            d(fVar2.f13809g + this.f13808f);
        }
        d dVar3 = this.f13803a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f13813k.add(dVar);
        if (this.f13812j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f13814l.clear();
        this.f13813k.clear();
        this.f13812j = false;
        this.f13809g = 0;
        this.f13805c = false;
        this.f13804b = false;
    }

    public void d(int i10) {
        if (!this.f13812j) {
            this.f13812j = true;
            this.f13809g = i10;
            for (d next : this.f13813k) {
                next.a(next);
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f13806d.f13848b.t());
        sb2.append(":");
        sb2.append(this.f13807e);
        sb2.append("(");
        if (this.f13812j) {
            obj = Integer.valueOf(this.f13809g);
        } else {
            obj = "unresolved";
        }
        sb2.append(obj);
        sb2.append(") <t=");
        sb2.append(this.f13814l.size());
        sb2.append(":d=");
        sb2.append(this.f13813k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
