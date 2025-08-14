package v4;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l4.k;
import r4.b;
import r4.j;
import r4.l;
import t4.e;
import w4.c;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private static final c.a f15879a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", CmcdConfiguration.KEY_STREAM_TYPE, "w", CmcdHeadersFactory.STREAMING_FORMAT_HLS, "ip", "op", "tm", "cl", "hd");

    /* renamed from: b  reason: collision with root package name */
    private static final c.a f15880b = c.a.a("d", CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);

    /* renamed from: c  reason: collision with root package name */
    private static final c.a f15881c = c.a.a("ty", "nm");

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15882a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                t4.e$b[] r0 = t4.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15882a = r0
                t4.e$b r1 = t4.e.b.LUMA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15882a     // Catch:{ NoSuchFieldError -> 0x001d }
                t4.e$b r1 = t4.e.b.LUMA_INVERTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: v4.v.a.<clinit>():void");
        }
    }

    public static e a(k kVar) {
        Rect b10 = kVar.b();
        List emptyList = Collections.emptyList();
        e.a aVar = e.a.PRE_COMP;
        List emptyList2 = Collections.emptyList();
        l lVar = r4;
        l lVar2 = new l();
        return new e(emptyList, kVar, "__container", -1, aVar, -1, (String) null, emptyList2, lVar, 0, 0, 0, 0.0f, 0.0f, (float) b10.width(), (float) b10.height(), (j) null, (r4.k) null, Collections.emptyList(), e.b.NONE, (b) null, false, (s4.a) null, (j) null);
    }

    public static e b(c cVar, k kVar) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        c cVar2 = cVar;
        k kVar2 = kVar;
        e.b bVar = e.b.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        cVar.d();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        e.b bVar2 = bVar;
        e.a aVar = null;
        String str = null;
        l lVar = null;
        j jVar = null;
        r4.k kVar3 = null;
        b bVar3 = null;
        s4.a aVar2 = null;
        j jVar2 = null;
        long j10 = -1;
        float f10 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        float f11 = 1.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        boolean z10 = false;
        float f15 = 0.0f;
        long j11 = 0;
        String str2 = null;
        String str3 = "UNSET";
        while (cVar.hasNext()) {
            switch (cVar2.D(f15879a)) {
                case 0:
                    str3 = cVar.nextString();
                    break;
                case 1:
                    j11 = (long) cVar.nextInt();
                    break;
                case 2:
                    str = cVar.nextString();
                    break;
                case 3:
                    int nextInt = cVar.nextInt();
                    aVar = e.a.UNKNOWN;
                    if (nextInt >= aVar.ordinal()) {
                        break;
                    } else {
                        aVar = e.a.values()[nextInt];
                        break;
                    }
                case 4:
                    j10 = (long) cVar.nextInt();
                    break;
                case 5:
                    i10 = (int) (((float) cVar.nextInt()) * x4.l.e());
                    break;
                case 6:
                    i11 = (int) (((float) cVar.nextInt()) * x4.l.e());
                    break;
                case 7:
                    i12 = Color.parseColor(cVar.nextString());
                    break;
                case 8:
                    lVar = c.g(cVar, kVar);
                    break;
                case 9:
                    int nextInt2 = cVar.nextInt();
                    if (nextInt2 < e.b.values().length) {
                        bVar2 = e.b.values()[nextInt2];
                        int i13 = a.f15882a[bVar2.ordinal()];
                        if (i13 == 1) {
                            kVar2.a("Unsupported matte type: Luma");
                        } else if (i13 == 2) {
                            kVar2.a("Unsupported matte type: Luma Inverted");
                        }
                        kVar2.r(1);
                        break;
                    } else {
                        kVar2.a("Unsupported matte type: " + nextInt2);
                        break;
                    }
                case 10:
                    cVar.b();
                    while (cVar.hasNext()) {
                        arrayList3.add(x.a(cVar, kVar));
                    }
                    kVar2.r(arrayList3.size());
                    cVar.g();
                    break;
                case 11:
                    cVar.b();
                    while (cVar.hasNext()) {
                        s4.c a10 = h.a(cVar, kVar);
                        if (a10 != null) {
                            arrayList4.add(a10);
                        }
                    }
                    cVar.g();
                    break;
                case 12:
                    cVar.d();
                    while (cVar.hasNext()) {
                        int D = cVar2.D(f15880b);
                        if (D == 0) {
                            jVar = d.d(cVar, kVar);
                        } else if (D != 1) {
                            cVar.E();
                            cVar.skipValue();
                        } else {
                            cVar.b();
                            if (cVar.hasNext()) {
                                kVar3 = b.a(cVar, kVar);
                            }
                            while (cVar.hasNext()) {
                                cVar.skipValue();
                            }
                            cVar.g();
                        }
                    }
                    cVar.m();
                    break;
                case 13:
                    cVar.b();
                    ArrayList arrayList5 = new ArrayList();
                    while (cVar.hasNext()) {
                        cVar.d();
                        while (cVar.hasNext()) {
                            int D2 = cVar2.D(f15881c);
                            if (D2 == 0) {
                                int nextInt3 = cVar.nextInt();
                                if (nextInt3 == 29) {
                                    aVar2 = e.b(cVar, kVar);
                                } else if (nextInt3 == 25) {
                                    jVar2 = new k().b(cVar2, kVar2);
                                }
                            } else if (D2 != 1) {
                                cVar.E();
                                cVar.skipValue();
                            } else {
                                arrayList5.add(cVar.nextString());
                            }
                        }
                        cVar.m();
                    }
                    cVar.g();
                    kVar2.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    f11 = (float) cVar.nextDouble();
                    break;
                case 15:
                    f12 = (float) cVar.nextDouble();
                    break;
                case 16:
                    f13 = (float) (cVar.nextDouble() * ((double) x4.l.e()));
                    break;
                case 17:
                    f14 = (float) (cVar.nextDouble() * ((double) x4.l.e()));
                    break;
                case 18:
                    f10 = (float) cVar.nextDouble();
                    break;
                case 19:
                    f15 = (float) cVar.nextDouble();
                    break;
                case 20:
                    bVar3 = d.f(cVar2, kVar2, false);
                    break;
                case 21:
                    str2 = cVar.nextString();
                    break;
                case 22:
                    z10 = cVar.nextBoolean();
                    break;
                default:
                    cVar.E();
                    cVar.skipValue();
                    break;
            }
        }
        cVar.m();
        ArrayList arrayList6 = new ArrayList();
        if (f10 > 0.0f) {
            y4.a aVar3 = r0;
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            y4.a aVar4 = new y4.a(kVar, valueOf2, valueOf2, (Interpolator) null, 0.0f, Float.valueOf(f10));
            arrayList2.add(aVar3);
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f15 <= 0.0f) {
            f15 = kVar.f();
        }
        k kVar4 = kVar;
        arrayList2.add(new y4.a(kVar4, valueOf, valueOf, (Interpolator) null, f10, Float.valueOf(f15)));
        arrayList2.add(new y4.a(kVar4, valueOf2, valueOf2, (Interpolator) null, f15, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str2)) {
            kVar2.a("Convert your Illustrator layers to shape layers.");
        }
        return new e(arrayList4, kVar, str3, j11, aVar, j10, str, arrayList, lVar, i10, i11, i12, f11, f12, f13, f14, jVar, kVar3, arrayList2, bVar2, bVar3, z10, aVar2, jVar2);
    }
}
