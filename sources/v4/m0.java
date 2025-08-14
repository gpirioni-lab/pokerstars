package v4;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import l4.k;
import r4.b;
import s4.s;
import w4.c;

class m0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15863a = c.a.a(CmcdHeadersFactory.STREAMING_FORMAT_SS, "e", "o", "nm", "m", "hd");

    static s a(c cVar, k kVar) throws IOException {
        String str = null;
        s.a aVar = null;
        b bVar = null;
        b bVar2 = null;
        b bVar3 = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15863a);
            if (D == 0) {
                bVar = d.f(cVar, kVar, false);
            } else if (D == 1) {
                bVar2 = d.f(cVar, kVar, false);
            } else if (D == 2) {
                bVar3 = d.f(cVar, kVar, false);
            } else if (D == 3) {
                str = cVar.nextString();
            } else if (D == 4) {
                aVar = s.a.forId(cVar.nextInt());
            } else if (D != 5) {
                cVar.skipValue();
            } else {
                z10 = cVar.nextBoolean();
            }
        }
        return new s(str, aVar, bVar, bVar2, bVar3, z10);
    }
}
