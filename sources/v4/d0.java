package v4;

import android.graphics.PointF;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import r4.b;
import r4.f;
import r4.m;
import s4.k;
import w4.c;

class d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15830a = c.a.a("nm", TtmlNode.TAG_P, CmcdHeadersFactory.STREAMING_FORMAT_SS, "r", "hd");

    static k a(c cVar, l4.k kVar) throws IOException {
        String str = null;
        m<PointF, PointF> mVar = null;
        f fVar = null;
        b bVar = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15830a);
            if (D == 0) {
                str = cVar.nextString();
            } else if (D == 1) {
                mVar = a.b(cVar, kVar);
            } else if (D == 2) {
                fVar = d.i(cVar, kVar);
            } else if (D == 3) {
                bVar = d.e(cVar, kVar);
            } else if (D != 4) {
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        return new k(str, mVar, fVar, bVar, z10);
    }
}
