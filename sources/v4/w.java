package v4;

import android.graphics.Rect;
import androidx.collection.d;
import androidx.collection.h;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l4.k;
import l4.k0;
import t4.e;
import w4.c;
import x4.f;
import x4.l;

public class w {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15883a = c.a.a("w", CmcdHeadersFactory.STREAMING_FORMAT_HLS, "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b  reason: collision with root package name */
    static c.a f15884b = c.a.a(TtmlNode.ATTR_ID, "layers", "w", CmcdHeadersFactory.STREAMING_FORMAT_HLS, TtmlNode.TAG_P, "u");

    /* renamed from: c  reason: collision with root package name */
    private static final c.a f15885c = c.a.a("list");

    /* renamed from: d  reason: collision with root package name */
    private static final c.a f15886d = c.a.a("cm", "tm", "dr");

    public static k a(c cVar) throws IOException {
        ArrayList arrayList;
        HashMap hashMap;
        c cVar2 = cVar;
        float e10 = l.e();
        d dVar = new d();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        h hVar = new h();
        k kVar = new k();
        cVar.d();
        int i10 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i11 = 0;
        while (cVar.hasNext()) {
            switch (cVar2.D(f15883a)) {
                case 0:
                    HashMap hashMap5 = hashMap4;
                    ArrayList arrayList4 = arrayList3;
                    i10 = cVar.nextInt();
                    continue;
                case 1:
                    HashMap hashMap6 = hashMap4;
                    ArrayList arrayList5 = arrayList3;
                    i11 = cVar.nextInt();
                    continue;
                case 2:
                    HashMap hashMap7 = hashMap4;
                    ArrayList arrayList6 = arrayList3;
                    f10 = (float) cVar.nextDouble();
                    continue;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f11 = ((float) cVar.nextDouble()) - 0.01f;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f12 = (float) cVar.nextDouble();
                    break;
                case 5:
                    String[] split = cVar.nextString().split("\\.");
                    if (!l.j(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        kVar.a("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    }
                    break;
                case 6:
                    e(cVar2, kVar, arrayList2, dVar);
                    break;
                case 7:
                    b(cVar2, kVar, hashMap2, hashMap3);
                    break;
                case 8:
                    d(cVar2, hashMap4);
                    break;
                case 9:
                    c(cVar2, kVar, hVar);
                    break;
                case 10:
                    f(cVar2, arrayList3);
                    break;
                default:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
            hashMap = hashMap4;
            arrayList = arrayList3;
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            cVar2 = cVar;
        }
        ArrayList arrayList7 = arrayList3;
        kVar.s(new Rect(0, 0, (int) (((float) i10) * e10), (int) (((float) i11) * e10)), f10, f11, f12, arrayList2, dVar, hashMap2, hashMap3, hVar, hashMap4, arrayList3);
        return kVar;
    }

    private static void b(c cVar, k kVar, Map<String, List<e>> map, Map<String, k0> map2) throws IOException {
        cVar.b();
        while (cVar.hasNext()) {
            ArrayList arrayList = new ArrayList();
            d dVar = new d();
            cVar.d();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i10 = 0;
            int i11 = 0;
            while (cVar.hasNext()) {
                int D = cVar.D(f15884b);
                if (D == 0) {
                    str = cVar.nextString();
                } else if (D == 1) {
                    cVar.b();
                    while (cVar.hasNext()) {
                        e b10 = v.b(cVar, kVar);
                        dVar.m(b10.d(), b10);
                        arrayList.add(b10);
                    }
                    cVar.g();
                } else if (D == 2) {
                    i10 = cVar.nextInt();
                } else if (D == 3) {
                    i11 = cVar.nextInt();
                } else if (D == 4) {
                    str2 = cVar.nextString();
                } else if (D != 5) {
                    cVar.E();
                    cVar.skipValue();
                } else {
                    str3 = cVar.nextString();
                }
            }
            cVar.m();
            if (str2 != null) {
                k0 k0Var = new k0(i10, i11, str, str2, str3);
                map2.put(k0Var.d(), k0Var);
            } else {
                map.put(str, arrayList);
            }
        }
        cVar.g();
    }

    private static void c(c cVar, k kVar, h<q4.d> hVar) throws IOException {
        cVar.b();
        while (cVar.hasNext()) {
            q4.d a10 = m.a(cVar, kVar);
            hVar.k(a10.hashCode(), a10);
        }
        cVar.g();
    }

    private static void d(c cVar, Map<String, q4.c> map) throws IOException {
        cVar.d();
        while (cVar.hasNext()) {
            if (cVar.D(f15885c) != 0) {
                cVar.E();
                cVar.skipValue();
            } else {
                cVar.b();
                while (cVar.hasNext()) {
                    q4.c a10 = n.a(cVar);
                    map.put(a10.b(), a10);
                }
                cVar.g();
            }
        }
        cVar.m();
    }

    private static void e(c cVar, k kVar, List<e> list, d<e> dVar) throws IOException {
        cVar.b();
        int i10 = 0;
        while (cVar.hasNext()) {
            e b10 = v.b(cVar, kVar);
            if (b10.f() == e.a.IMAGE) {
                i10++;
            }
            list.add(b10);
            dVar.m(b10.d(), b10);
            if (i10 > 4) {
                f.c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.g();
    }

    private static void f(c cVar, List<q4.h> list) throws IOException {
        cVar.b();
        while (cVar.hasNext()) {
            String str = null;
            cVar.d();
            float f10 = 0.0f;
            float f11 = 0.0f;
            while (cVar.hasNext()) {
                int D = cVar.D(f15886d);
                if (D == 0) {
                    str = cVar.nextString();
                } else if (D == 1) {
                    f10 = (float) cVar.nextDouble();
                } else if (D != 2) {
                    cVar.E();
                    cVar.skipValue();
                } else {
                    f11 = (float) cVar.nextDouble();
                }
            }
            cVar.m();
            list.add(new q4.h(str, f10, f11));
        }
        cVar.g();
    }
}
