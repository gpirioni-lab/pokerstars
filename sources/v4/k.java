package v4;

import androidx.annotation.Nullable;
import java.io.IOException;
import r4.a;
import r4.b;
import w4.c;

public class k {

    /* renamed from: f  reason: collision with root package name */
    private static final c.a f15850f = c.a.a("ef");

    /* renamed from: g  reason: collision with root package name */
    private static final c.a f15851g = c.a.a("nm", "v");

    /* renamed from: a  reason: collision with root package name */
    private a f15852a;

    /* renamed from: b  reason: collision with root package name */
    private b f15853b;

    /* renamed from: c  reason: collision with root package name */
    private b f15854c;

    /* renamed from: d  reason: collision with root package name */
    private b f15855d;

    /* renamed from: e  reason: collision with root package name */
    private b f15856e;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r0.equals("Opacity") == false) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(w4.c r6, l4.k r7) throws java.io.IOException {
        /*
            r5 = this;
            r6.d()
            java.lang.String r0 = ""
        L_0x0005:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0090
            w4.c$a r1 = f15851g
            int r1 = r6.D(r1)
            if (r1 == 0) goto L_0x008a
            r2 = 1
            if (r1 == r2) goto L_0x001d
            r6.E()
            r6.skipValue()
            goto L_0x0005
        L_0x001d:
            r0.hashCode()
            r1 = -1
            int r3 = r0.hashCode()
            r4 = 0
            switch(r3) {
                case 353103893: goto L_0x0055;
                case 397447147: goto L_0x004c;
                case 1041377119: goto L_0x0041;
                case 1379387491: goto L_0x0036;
                case 1383710113: goto L_0x002b;
                default: goto L_0x0029;
            }
        L_0x0029:
            r2 = -1
            goto L_0x005f
        L_0x002b:
            java.lang.String r2 = "Softness"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x0034
            goto L_0x0029
        L_0x0034:
            r2 = 4
            goto L_0x005f
        L_0x0036:
            java.lang.String r2 = "Shadow Color"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x003f
            goto L_0x0029
        L_0x003f:
            r2 = 3
            goto L_0x005f
        L_0x0041:
            java.lang.String r2 = "Direction"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x004a
            goto L_0x0029
        L_0x004a:
            r2 = 2
            goto L_0x005f
        L_0x004c:
            java.lang.String r3 = "Opacity"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x005f
            goto L_0x0029
        L_0x0055:
            java.lang.String r2 = "Distance"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L_0x005e
            goto L_0x0029
        L_0x005e:
            r2 = 0
        L_0x005f:
            switch(r2) {
                case 0: goto L_0x0082;
                case 1: goto L_0x007b;
                case 2: goto L_0x0074;
                case 3: goto L_0x006d;
                case 4: goto L_0x0066;
                default: goto L_0x0062;
            }
        L_0x0062:
            r6.skipValue()
            goto L_0x0005
        L_0x0066:
            r4.b r1 = v4.d.e(r6, r7)
            r5.f15856e = r1
            goto L_0x0005
        L_0x006d:
            r4.a r1 = v4.d.c(r6, r7)
            r5.f15852a = r1
            goto L_0x0005
        L_0x0074:
            r4.b r1 = v4.d.f(r6, r7, r4)
            r5.f15854c = r1
            goto L_0x0005
        L_0x007b:
            r4.b r1 = v4.d.f(r6, r7, r4)
            r5.f15853b = r1
            goto L_0x0005
        L_0x0082:
            r4.b r1 = v4.d.e(r6, r7)
            r5.f15855d = r1
            goto L_0x0005
        L_0x008a:
            java.lang.String r0 = r6.nextString()
            goto L_0x0005
        L_0x0090:
            r6.m()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v4.k.a(w4.c, l4.k):void");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public j b(c cVar, l4.k kVar) throws IOException {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        while (cVar.hasNext()) {
            if (cVar.D(f15850f) != 0) {
                cVar.E();
                cVar.skipValue();
            } else {
                cVar.b();
                while (cVar.hasNext()) {
                    a(cVar, kVar);
                }
                cVar.g();
            }
        }
        a aVar = this.f15852a;
        if (aVar == null || (bVar = this.f15853b) == null || (bVar2 = this.f15854c) == null || (bVar3 = this.f15855d) == null || (bVar4 = this.f15856e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
