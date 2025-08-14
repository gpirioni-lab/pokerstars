package o4;

import java.util.List;
import q4.b;
import y4.c;

public class o extends g<b> {

    class a extends c<b> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y4.b f13218d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f13219e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ b f13220f;

        a(y4.b bVar, c cVar, b bVar2) {
            this.f13218d = bVar;
            this.f13219e = cVar;
            this.f13220f = bVar2;
        }

        /* JADX WARNING: type inference failed for: r17v0, types: [y4.b<q4.b>, y4.b] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* renamed from: d */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public q4.b a(y4.b<q4.b> r17) {
            /*
                r16 = this;
                r0 = r16
                y4.b r1 = r0.f13218d
                float r2 = r17.f()
                float r3 = r17.a()
                java.lang.Object r4 = r17.g()
                q4.b r4 = (q4.b) r4
                java.lang.String r4 = r4.f13885a
                java.lang.Object r5 = r17.b()
                q4.b r5 = (q4.b) r5
                java.lang.String r5 = r5.f13885a
                float r6 = r17.d()
                float r7 = r17.c()
                float r8 = r17.e()
                r1.h(r2, r3, r4, r5, r6, r7, r8)
                y4.c r1 = r0.f13219e
                y4.b r2 = r0.f13218d
                java.lang.Object r1 = r1.a(r2)
                r3 = r1
                java.lang.String r3 = (java.lang.String) r3
                float r1 = r17.c()
                r2 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 != 0) goto L_0x0045
                java.lang.Object r1 = r17.b()
                goto L_0x0049
            L_0x0045:
                java.lang.Object r1 = r17.g()
            L_0x0049:
                q4.b r1 = (q4.b) r1
                q4.b r2 = r0.f13220f
                java.lang.String r4 = r1.f13886b
                float r5 = r1.f13887c
                q4.b$a r6 = r1.f13888d
                int r7 = r1.f13889e
                float r8 = r1.f13890f
                float r9 = r1.f13891g
                int r10 = r1.f13892h
                int r11 = r1.f13893i
                float r12 = r1.f13894j
                boolean r13 = r1.f13895k
                android.graphics.PointF r14 = r1.f13896l
                android.graphics.PointF r15 = r1.f13897m
                r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                q4.b r1 = r0.f13220f
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: o4.o.a.a(y4.b):q4.b");
        }
    }

    public o(List<y4.a<b>> list) {
        super(list);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public b i(y4.a<b> aVar, float f10) {
        T t10;
        float f11;
        b bVar;
        c<A> cVar = this.f13178e;
        if (cVar != null) {
            float f12 = aVar.f16225g;
            Float f13 = aVar.f16226h;
            if (f13 == null) {
                f11 = Float.MAX_VALUE;
            } else {
                f11 = f13.floatValue();
            }
            T t11 = aVar.f16220b;
            b bVar2 = (b) t11;
            T t12 = aVar.f16221c;
            if (t12 == null) {
                bVar = (b) t11;
            } else {
                bVar = (b) t12;
            }
            return (b) cVar.b(f12, f11, bVar2, bVar, f10, d(), f());
        } else if (f10 != 1.0f || (t10 = aVar.f16221c) == null) {
            return (b) aVar.f16220b;
        } else {
            return (b) t10;
        }
    }

    public void q(c<String> cVar) {
        super.n(new a(new y4.b(), cVar, new b()));
    }
}
