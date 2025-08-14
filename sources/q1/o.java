package q1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import m1.d;
import p1.b;
import p1.e;
import p1.f;

public class o {

    /* renamed from: g  reason: collision with root package name */
    static int f13832g;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<e> f13833a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    int f13834b;

    /* renamed from: c  reason: collision with root package name */
    boolean f13835c = false;

    /* renamed from: d  reason: collision with root package name */
    int f13836d;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<a> f13837e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f13838f = -1;

    class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<e> f13839a;

        /* renamed from: b  reason: collision with root package name */
        int f13840b;

        /* renamed from: c  reason: collision with root package name */
        int f13841c;

        /* renamed from: d  reason: collision with root package name */
        int f13842d;

        /* renamed from: e  reason: collision with root package name */
        int f13843e;

        /* renamed from: f  reason: collision with root package name */
        int f13844f;

        /* renamed from: g  reason: collision with root package name */
        int f13845g;

        public a(e eVar, d dVar, int i10) {
            this.f13839a = new WeakReference<>(eVar);
            this.f13840b = dVar.y(eVar.O);
            this.f13841c = dVar.y(eVar.P);
            this.f13842d = dVar.y(eVar.Q);
            this.f13843e = dVar.y(eVar.R);
            this.f13844f = dVar.y(eVar.S);
            this.f13845g = i10;
        }
    }

    public o(int i10) {
        int i11 = f13832g;
        f13832g = i11 + 1;
        this.f13834b = i11;
        this.f13836d = i10;
    }

    private String e() {
        int i10 = this.f13836d;
        return i10 == 0 ? "Horizontal" : i10 == 1 ? "Vertical" : i10 == 2 ? "Both" : mpsrvConstants.PYRStatusUnknown;
    }

    private int j(d dVar, ArrayList<e> arrayList, int i10) {
        int y10;
        int y11;
        f fVar = (f) arrayList.get(0).K();
        dVar.E();
        fVar.g(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).g(dVar, false);
        }
        if (i10 == 0 && fVar.W0 > 0) {
            b.b(fVar, dVar, arrayList, 0);
        }
        if (i10 == 1 && fVar.X0 > 0) {
            b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.A();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f13837e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f13837e.add(new a(arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            y10 = dVar.y(fVar.O);
            y11 = dVar.y(fVar.Q);
            dVar.E();
        } else {
            y10 = dVar.y(fVar.P);
            y11 = dVar.y(fVar.R);
            dVar.E();
        }
        return y11 - y10;
    }

    public boolean a(e eVar) {
        if (this.f13833a.contains(eVar)) {
            return false;
        }
        this.f13833a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f13833a.size();
        if (this.f13838f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = arrayList.get(i10);
                if (this.f13838f == oVar.f13834b) {
                    g(this.f13836d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f13834b;
    }

    public int d() {
        return this.f13836d;
    }

    public int f(d dVar, int i10) {
        if (this.f13833a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f13833a, i10);
    }

    public void g(int i10, o oVar) {
        Iterator<e> it = this.f13833a.iterator();
        while (it.hasNext()) {
            e next = it.next();
            oVar.a(next);
            if (i10 == 0) {
                next.I0 = oVar.c();
            } else {
                next.J0 = oVar.c();
            }
        }
        this.f13838f = oVar.f13834b;
    }

    public void h(boolean z10) {
        this.f13835c = z10;
    }

    public void i(int i10) {
        this.f13836d = i10;
    }

    public String toString() {
        String str = e() + " [" + this.f13834b + "] <";
        Iterator<e> it = this.f13833a.iterator();
        while (it.hasNext()) {
            str = str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + it.next().t();
        }
        return str + " >";
    }
}
