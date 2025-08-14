package v4;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import r4.a;
import r4.k;
import w4.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15824a = c.a.a(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15825b = c.a.a("fc", "sc", "sw", "t");

    public static k a(c cVar, l4.k kVar) throws IOException {
        cVar.d();
        k kVar2 = null;
        while (cVar.hasNext()) {
            if (cVar.D(f15824a) != 0) {
                cVar.E();
                cVar.skipValue();
            } else {
                kVar2 = b(cVar, kVar);
            }
        }
        cVar.m();
        if (kVar2 == null) {
            return new k((a) null, (a) null, (r4.b) null, (r4.b) null);
        }
        return kVar2;
    }

    private static k b(c cVar, l4.k kVar) throws IOException {
        cVar.d();
        a aVar = null;
        a aVar2 = null;
        r4.b bVar = null;
        r4.b bVar2 = null;
        while (cVar.hasNext()) {
            int D = cVar.D(f15825b);
            if (D == 0) {
                aVar = d.c(cVar, kVar);
            } else if (D == 1) {
                aVar2 = d.c(cVar, kVar);
            } else if (D == 2) {
                bVar = d.e(cVar, kVar);
            } else if (D != 3) {
                cVar.E();
                cVar.skipValue();
            } else {
                bVar2 = d.e(cVar, kVar);
            }
        }
        cVar.m();
        return new k(aVar, aVar2, bVar, bVar2);
    }
}
