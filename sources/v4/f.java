package v4;

import android.graphics.PointF;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import l4.k;
import r4.m;
import s4.b;
import w4.c;

class f {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15834a = c.a.a("nm", TtmlNode.TAG_P, CmcdHeadersFactory.STREAMING_FORMAT_SS, "hd", "d");

    static b a(c cVar, k kVar, int i10) throws IOException {
        boolean z10;
        if (i10 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        String str = null;
        m<PointF, PointF> mVar = null;
        r4.f fVar = null;
        boolean z12 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15834a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                mVar = a.b(cVar, kVar);
            } else if (D == 2) {
                fVar = d.i(cVar, kVar);
            } else if (D == 3) {
                z12 = cVar.nextBoolean();
            } else if (D != 4) {
                cVar.E();
                cVar.skipValue();
            } else if (cVar.nextInt() == 3) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        return new b(str, mVar, fVar, z11, z12);
    }
}
