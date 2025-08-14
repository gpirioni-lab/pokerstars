package v4;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import l4.k;
import r4.b;
import r4.d;
import s4.f;
import s4.g;
import s4.r;
import w4.c;
import y4.a;

class q {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15868a = c.a.a("nm", "g", "o", "t", CmcdHeadersFactory.STREAMING_FORMAT_SS, "e", "w", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15869b = c.a.a(TtmlNode.TAG_P, "k");

    /* renamed from: c  reason: collision with root package name */
    private static final c.a f15870c = c.a.a("n", "v");

    static f a(c cVar, k kVar) throws IOException {
        r4.c cVar2;
        g gVar;
        c cVar3 = cVar;
        k kVar2 = kVar;
        ArrayList arrayList = new ArrayList();
        String str = null;
        g gVar2 = null;
        r4.c cVar4 = null;
        r4.f fVar = null;
        r4.f fVar2 = null;
        b bVar = null;
        r.b bVar2 = null;
        r.c cVar5 = null;
        float f10 = 0.0f;
        b bVar3 = null;
        boolean z10 = false;
        d dVar = null;
        while (cVar.hasNext()) {
            switch (cVar3.D(f15868a)) {
                case 0:
                    str = cVar.nextString();
                    break;
                case 1:
                    int i10 = -1;
                    cVar.d();
                    while (cVar.hasNext()) {
                        int D = cVar3.D(f15869b);
                        if (D != 0) {
                            cVar2 = cVar4;
                            if (D != 1) {
                                cVar.E();
                                cVar.skipValue();
                            } else {
                                cVar4 = d.g(cVar3, kVar2, i10);
                            }
                        } else {
                            cVar2 = cVar4;
                            i10 = cVar.nextInt();
                        }
                        cVar4 = cVar2;
                    }
                    r4.c cVar6 = cVar4;
                    cVar.m();
                    break;
                case 2:
                    dVar = d.h(cVar, kVar);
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
                    bVar = d.e(cVar, kVar);
                    break;
                case 7:
                    bVar2 = r.b.values()[cVar.nextInt() - 1];
                    break;
                case 8:
                    cVar5 = r.c.values()[cVar.nextInt() - 1];
                    break;
                case 9:
                    f10 = (float) cVar.nextDouble();
                    break;
                case 10:
                    z10 = cVar.nextBoolean();
                    break;
                case 11:
                    cVar.b();
                    while (cVar.hasNext()) {
                        cVar.d();
                        String str2 = null;
                        b bVar4 = null;
                        while (cVar.hasNext()) {
                            int D2 = cVar3.D(f15870c);
                            if (D2 != 0) {
                                b bVar5 = bVar3;
                                if (D2 != 1) {
                                    cVar.E();
                                    cVar.skipValue();
                                } else {
                                    bVar4 = d.e(cVar, kVar);
                                }
                                bVar3 = bVar5;
                            } else {
                                b bVar6 = bVar3;
                                str2 = cVar.nextString();
                            }
                        }
                        b bVar7 = bVar3;
                        cVar.m();
                        if (str2.equals("o")) {
                            bVar3 = bVar4;
                        } else {
                            if (str2.equals("d") || str2.equals("g")) {
                                kVar2.u(true);
                                arrayList.add(bVar4);
                            }
                            bVar3 = bVar7;
                        }
                    }
                    b bVar8 = bVar3;
                    cVar.g();
                    if (arrayList.size() == 1) {
                        arrayList.add((b) arrayList.get(0));
                    }
                    bVar3 = bVar8;
                    break;
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
        }
        if (dVar == null) {
            dVar = new d(Collections.singletonList(new a(100)));
        }
        return new f(str, gVar2, cVar4, dVar, fVar, fVar2, bVar, bVar2, cVar5, f10, arrayList, bVar3, z10);
    }
}
