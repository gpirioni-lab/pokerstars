package v4;

import android.graphics.Path;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.util.Collections;
import l4.k;
import r4.b;
import r4.d;
import r4.f;
import s4.e;
import s4.g;
import w4.c;
import y4.a;

class p {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15866a = c.a.a("nm", "g", "o", "t", CmcdHeadersFactory.STREAMING_FORMAT_SS, "e", "r", "hd");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15867b = c.a.a(TtmlNode.TAG_P, "k");

    static e a(c cVar, k kVar) throws IOException {
        d dVar;
        g gVar;
        Path.FillType fillType;
        d dVar2 = null;
        Path.FillType fillType2 = Path.FillType.WINDING;
        String str = null;
        g gVar2 = null;
        r4.c cVar2 = null;
        f fVar = null;
        f fVar2 = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            switch (cVar.D(f15866a)) {
                case 0:
                    str = cVar.nextString();
                    break;
                case 1:
                    int i10 = -1;
                    cVar.d();
                    while (cVar.hasNext()) {
                        int D = cVar.D(f15867b);
                        if (D == 0) {
                            i10 = cVar.nextInt();
                        } else if (D != 1) {
                            cVar.E();
                            cVar.skipValue();
                        } else {
                            cVar2 = d.g(cVar, kVar, i10);
                        }
                    }
                    cVar.m();
                    break;
                case 2:
                    dVar2 = d.h(cVar, kVar);
                    break;
                case 3:
                    if (cVar.nextInt() == 1) {
                        gVar = g.LINEAR;
                    } else {
                        gVar = g.RADIAL;
                    }
                    gVar2 = gVar;
                    break;
                case 4:
                    fVar = d.i(cVar, kVar);
                    break;
                case 5:
                    fVar2 = d.i(cVar, kVar);
                    break;
                case 6:
                    if (cVar.nextInt() == 1) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    fillType2 = fillType;
                    break;
                case 7:
                    z10 = cVar.nextBoolean();
                    break;
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
        }
        if (dVar2 == null) {
            dVar = new d(Collections.singletonList(new a(100)));
        } else {
            dVar = dVar2;
        }
        return new e(str, gVar2, fillType2, cVar2, dVar, fVar, fVar2, (b) null, (b) null, z10);
    }
}
