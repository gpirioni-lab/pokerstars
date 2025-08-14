package v4;

import android.graphics.PointF;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q4.a;
import s4.n;
import w4.c;
import x4.k;

public class h0 implements n0<n> {

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f15839a = new h0();

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15840b = c.a.a(p9.c.f27618a, "v", CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT, "o");

    private h0() {
    }

    /* renamed from: b */
    public n a(c cVar, float f10) throws IOException {
        if (cVar.u() == c.b.BEGIN_ARRAY) {
            cVar.b();
        }
        cVar.d();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z10 = false;
        while (cVar.hasNext()) {
            int D = cVar.D(f15840b);
            if (D == 0) {
                z10 = cVar.nextBoolean();
            } else if (D == 1) {
                list = s.f(cVar, f10);
            } else if (D == 2) {
                list2 = s.f(cVar, f10);
            } else if (D != 3) {
                cVar.E();
                cVar.skipValue();
            } else {
                list3 = s.f(cVar, f10);
            }
        }
        cVar.m();
        if (cVar.u() == c.b.END_ARRAY) {
            cVar.g();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty()) {
            return new n(new PointF(), false, Collections.emptyList());
        } else {
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 1; i10 < size; i10++) {
                PointF pointF2 = list.get(i10);
                int i11 = i10 - 1;
                arrayList.add(new a(k.a(list.get(i11), list3.get(i11)), k.a(pointF2, list2.get(i10)), pointF2));
            }
            if (z10) {
                PointF pointF3 = list.get(0);
                int i12 = size - 1;
                arrayList.add(new a(k.a(list.get(i12), list3.get(i12)), k.a(pointF3, list2.get(0)), pointF3));
            }
            return new n(pointF, z10, arrayList);
        }
    }
}
