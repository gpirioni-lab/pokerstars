package v4;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import l4.k;
import r4.b;
import r4.e;
import r4.g;
import r4.i;
import r4.l;
import r4.m;
import w4.c;
import y4.a;
import y4.d;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15827a = c.a.a(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY, TtmlNode.TAG_P, CmcdHeadersFactory.STREAMING_FORMAT_SS, "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15828b = c.a.a("k");

    private static boolean a(e eVar) {
        return eVar == null || (eVar.d() && ((PointF) eVar.b().get(0).f16220b).equals(0.0f, 0.0f));
    }

    private static boolean b(m<PointF, PointF> mVar) {
        if (mVar == null || (!(mVar instanceof i) && mVar.d() && ((PointF) mVar.b().get(0).f16220b).equals(0.0f, 0.0f))) {
            return true;
        }
        return false;
    }

    private static boolean c(b bVar) {
        return bVar == null || (bVar.d() && ((Float) ((a) bVar.b().get(0)).f16220b).floatValue() == 0.0f);
    }

    private static boolean d(g gVar) {
        return gVar == null || (gVar.d() && ((d) ((a) gVar.b().get(0)).f16220b).a(1.0f, 1.0f));
    }

    private static boolean e(b bVar) {
        return bVar == null || (bVar.d() && ((Float) ((a) bVar.b().get(0)).f16220b).floatValue() == 0.0f);
    }

    private static boolean f(b bVar) {
        return bVar == null || (bVar.d() && ((Float) ((a) bVar.b().get(0)).f16220b).floatValue() == 0.0f);
    }

    public static l g(w4.c cVar, k kVar) throws IOException {
        boolean z10;
        e eVar;
        m<PointF, PointF> mVar;
        b bVar;
        b bVar2;
        b bVar3;
        w4.c cVar2 = cVar;
        k kVar2 = kVar;
        boolean z11 = false;
        if (cVar.u() == c.b.BEGIN_OBJECT) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.d();
        }
        b bVar4 = null;
        e eVar2 = null;
        m<PointF, PointF> mVar2 = null;
        g gVar = null;
        b bVar5 = null;
        b bVar6 = null;
        r4.d dVar = null;
        b bVar7 = null;
        b bVar8 = null;
        while (cVar.hasNext()) {
            switch (cVar2.D(f15827a)) {
                case 0:
                    cVar.d();
                    while (cVar.hasNext()) {
                        if (cVar2.D(f15828b) != 0) {
                            cVar.E();
                            cVar.skipValue();
                        } else {
                            eVar2 = a.a(cVar, kVar);
                        }
                    }
                    cVar.m();
                    break;
                case 1:
                    mVar2 = a.b(cVar, kVar);
                    break;
                case 2:
                    gVar = d.j(cVar, kVar);
                    break;
                case 3:
                    kVar2.a("Lottie doesn't support 3D layers.");
                    break;
                case 4:
                    break;
                case 5:
                    dVar = d.h(cVar, kVar);
                    continue;
                case 6:
                    bVar7 = d.f(cVar2, kVar2, z11);
                    continue;
                case 7:
                    bVar8 = d.f(cVar2, kVar2, z11);
                    continue;
                case 8:
                    bVar5 = d.f(cVar2, kVar2, z11);
                    continue;
                case 9:
                    bVar6 = d.f(cVar2, kVar2, z11);
                    continue;
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
            b f10 = d.f(cVar2, kVar2, z11);
            if (f10.b().isEmpty()) {
                a aVar = r1;
                a aVar2 = new a(kVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(kVar.f()));
                f10.b().add(aVar);
            } else if (((a) f10.b().get(0)).f16220b == null) {
                f10.b().set(0, new a(kVar, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(kVar.f())));
                bVar4 = f10;
                z11 = false;
            }
            bVar4 = f10;
            z11 = false;
        }
        if (z10) {
            cVar.m();
        }
        if (a(eVar2)) {
            eVar = null;
        } else {
            eVar = eVar2;
        }
        if (b(mVar2)) {
            mVar = null;
        } else {
            mVar = mVar2;
        }
        if (c(bVar4)) {
            bVar = null;
        } else {
            bVar = bVar4;
        }
        if (d(gVar)) {
            gVar = null;
        }
        if (f(bVar5)) {
            bVar2 = null;
        } else {
            bVar2 = bVar5;
        }
        if (e(bVar6)) {
            bVar3 = null;
        } else {
            bVar3 = bVar6;
        }
        return new l(eVar, mVar, gVar, bVar, dVar, bVar7, bVar8, bVar2, bVar3);
    }
}
