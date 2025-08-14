package n4;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import l4.j0;
import o4.a;
import o4.m;
import s4.q;
import s4.s;
import t4.b;

public class r implements m, a.b {

    /* renamed from: a  reason: collision with root package name */
    private final Path f12769a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final String f12770b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12771c;

    /* renamed from: d  reason: collision with root package name */
    private final j0 f12772d;

    /* renamed from: e  reason: collision with root package name */
    private final m f12773e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12774f;

    /* renamed from: g  reason: collision with root package name */
    private final b f12775g = new b();

    public r(j0 j0Var, b bVar, q qVar) {
        this.f12770b = qVar.b();
        this.f12771c = qVar.d();
        this.f12772d = j0Var;
        m c10 = qVar.c().a();
        this.f12773e = c10;
        bVar.i(c10);
        c10.a(this);
    }

    private void c() {
        this.f12774f = false;
        this.f12772d.invalidateSelf();
    }

    public void a() {
        c();
    }

    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f12775g.a(uVar);
                    uVar.c(this);
                }
            }
            if (cVar instanceof s) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((s) cVar);
            }
        }
        this.f12773e.q(arrayList);
    }

    public Path getPath() {
        if (this.f12774f) {
            return this.f12769a;
        }
        this.f12769a.reset();
        if (this.f12771c) {
            this.f12774f = true;
            return this.f12769a;
        }
        Path path = (Path) this.f12773e.h();
        if (path == null) {
            return this.f12769a;
        }
        this.f12769a.set(path);
        this.f12769a.setFillType(Path.FillType.EVEN_ODD);
        this.f12775g.b(this.f12769a);
        this.f12774f = true;
        return this.f12769a;
    }
}
