package v4;

import android.graphics.PointF;
import com.sumsub.sentry.q;
import com.urbanairship.json.JsonPredicate;
import java.io.IOException;
import l4.k;
import r4.b;
import r4.m;
import s4.j;
import w4.c;

class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15829a = c.a.a("nm", "sy", "pt", TtmlNode.TAG_P, "r", JsonPredicate.OR_PREDICATE_TYPE, q.f32953g, "ir", "is", "hd", "d");

    static j a(c cVar, k kVar, int i10) throws IOException {
        boolean z10;
        c cVar2 = cVar;
        k kVar2 = kVar;
        if (i10 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        String str = null;
        j.a aVar = null;
        b bVar = null;
        m<PointF, PointF> mVar = null;
        b bVar2 = null;
        b bVar3 = null;
        b bVar4 = null;
        b bVar5 = null;
        b bVar6 = null;
        boolean z12 = false;
        while (cVar.hasNext()) {
            switch (cVar2.D(f15829a)) {
                case 0:
                    str = cVar.nextString();
                    break;
                case 1:
                    aVar = j.a.forValue(cVar.nextInt());
                    break;
                case 2:
                    bVar = d.f(cVar2, kVar2, false);
                    break;
                case 3:
                    mVar = a.b(cVar, kVar);
                    break;
                case 4:
                    bVar2 = d.f(cVar2, kVar2, false);
                    break;
                case 5:
                    bVar4 = d.e(cVar, kVar);
                    break;
                case 6:
                    bVar6 = d.f(cVar2, kVar2, false);
                    break;
                case 7:
                    bVar3 = d.e(cVar, kVar);
                    break;
                case 8:
                    bVar5 = d.f(cVar2, kVar2, false);
                    break;
                case 9:
                    z12 = cVar.nextBoolean();
                    break;
                case 10:
                    if (cVar.nextInt() != 3) {
                        z11 = false;
                        break;
                    } else {
                        z11 = true;
                        break;
                    }
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
        }
        return new j(str, aVar, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6, z12, z11);
    }
}
