package s4;

import android.graphics.PointF;
import l4.j0;
import l4.k;
import n4.c;
import n4.n;
import r4.b;
import r4.m;

public class j implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14826a;

    /* renamed from: b  reason: collision with root package name */
    private final a f14827b;

    /* renamed from: c  reason: collision with root package name */
    private final b f14828c;

    /* renamed from: d  reason: collision with root package name */
    private final m<PointF, PointF> f14829d;

    /* renamed from: e  reason: collision with root package name */
    private final b f14830e;

    /* renamed from: f  reason: collision with root package name */
    private final b f14831f;

    /* renamed from: g  reason: collision with root package name */
    private final b f14832g;

    /* renamed from: h  reason: collision with root package name */
    private final b f14833h;

    /* renamed from: i  reason: collision with root package name */
    private final b f14834i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f14835j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f14836k;

    public enum a {
        STAR(1),
        POLYGON(2);
        
        private final int value;

        private a(int i10) {
            this.value = i10;
        }

        public static a forValue(int i10) {
            for (a aVar : values()) {
                if (aVar.value == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public j(String str, a aVar, b bVar, m<PointF, PointF> mVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, boolean z10, boolean z11) {
        this.f14826a = str;
        this.f14827b = aVar;
        this.f14828c = bVar;
        this.f14829d = mVar;
        this.f14830e = bVar2;
        this.f14831f = bVar3;
        this.f14832g = bVar4;
        this.f14833h = bVar5;
        this.f14834i = bVar6;
        this.f14835j = z10;
        this.f14836k = z11;
    }

    public c a(j0 j0Var, k kVar, t4.b bVar) {
        return new n(j0Var, bVar, this);
    }

    public b b() {
        return this.f14831f;
    }

    public b c() {
        return this.f14833h;
    }

    public String d() {
        return this.f14826a;
    }

    public b e() {
        return this.f14832g;
    }

    public b f() {
        return this.f14834i;
    }

    public b g() {
        return this.f14828c;
    }

    public m<PointF, PointF> h() {
        return this.f14829d;
    }

    public b i() {
        return this.f14830e;
    }

    public a j() {
        return this.f14827b;
    }

    public boolean k() {
        return this.f14835j;
    }

    public boolean l() {
        return this.f14836k;
    }
}
