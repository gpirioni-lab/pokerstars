package o4;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import o4.a;
import t4.b;
import v4.j;

public class c implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final a.b f13188a;

    /* renamed from: b  reason: collision with root package name */
    private final a<Integer, Integer> f13189b;

    /* renamed from: c  reason: collision with root package name */
    private final a<Float, Float> f13190c;

    /* renamed from: d  reason: collision with root package name */
    private final a<Float, Float> f13191d;

    /* renamed from: e  reason: collision with root package name */
    private final a<Float, Float> f13192e;

    /* renamed from: f  reason: collision with root package name */
    private final a<Float, Float> f13193f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13194g = true;

    class a extends y4.c<Float> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y4.c f13195d;

        a(y4.c cVar) {
            this.f13195d = cVar;
        }

        /* JADX WARNING: type inference failed for: r2v0, types: [y4.b, y4.b<java.lang.Float>] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @androidx.annotation.Nullable
        /* renamed from: d */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Float a(y4.b<java.lang.Float> r2) {
            /*
                r1 = this;
                y4.c r0 = r1.f13195d
                java.lang.Object r2 = r0.a(r2)
                java.lang.Float r2 = (java.lang.Float) r2
                if (r2 != 0) goto L_0x000c
                r2 = 0
                return r2
            L_0x000c:
                float r2 = r2.floatValue()
                r0 = 1076048691(0x40233333, float:2.55)
                float r2 = r2 * r0
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: o4.c.a.a(y4.b):java.lang.Float");
        }
    }

    public c(a.b bVar, b bVar2, j jVar) {
        this.f13188a = bVar;
        a<Integer, Integer> a10 = jVar.a().a();
        this.f13189b = a10;
        a10.a(this);
        bVar2.i(a10);
        a<Float, Float> a11 = jVar.d().a();
        this.f13190c = a11;
        a11.a(this);
        bVar2.i(a11);
        a<Float, Float> a12 = jVar.b().a();
        this.f13191d = a12;
        a12.a(this);
        bVar2.i(a12);
        a<Float, Float> a13 = jVar.c().a();
        this.f13192e = a13;
        a13.a(this);
        bVar2.i(a13);
        a<Float, Float> a14 = jVar.e().a();
        this.f13193f = a14;
        a14.a(this);
        bVar2.i(a14);
    }

    public void a() {
        this.f13194g = true;
        this.f13188a.a();
    }

    public void b(Paint paint) {
        if (this.f13194g) {
            this.f13194g = false;
            double floatValue = ((double) this.f13191d.h().floatValue()) * 0.017453292519943295d;
            float floatValue2 = this.f13192e.h().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.f13189b.h().intValue();
            paint.setShadowLayer(this.f13193f.h().floatValue(), sin, cos, Color.argb(Math.round(this.f13190c.h().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }

    public void c(@Nullable y4.c<Integer> cVar) {
        this.f13189b.n(cVar);
    }

    public void d(@Nullable y4.c<Float> cVar) {
        this.f13191d.n(cVar);
    }

    public void e(@Nullable y4.c<Float> cVar) {
        this.f13192e.n(cVar);
    }

    public void f(@Nullable y4.c<Float> cVar) {
        if (cVar == null) {
            this.f13190c.n((y4.c) null);
        } else {
            this.f13190c.n(new a(cVar));
        }
    }

    public void g(@Nullable y4.c<Float> cVar) {
        this.f13193f.n(cVar);
    }
}
