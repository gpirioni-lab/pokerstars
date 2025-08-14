package t4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l4.j0;
import l4.k;
import l4.o0;
import o4.o;
import o4.q;
import s4.p;
import x4.l;

public class i extends b {
    private final StringBuilder D = new StringBuilder(2);
    private final RectF E = new RectF();
    private final Matrix F = new Matrix();
    private final Paint G = new a(1);
    private final Paint H = new b(1);
    private final Map<q4.d, List<n4.d>> I = new HashMap();
    private final androidx.collection.d<String> J = new androidx.collection.d<>();
    private final List<d> K = new ArrayList();
    private final o L;
    private final j0 M;
    private final k N;
    @Nullable
    private o4.a<Integer, Integer> O;
    @Nullable
    private o4.a<Integer, Integer> P;
    @Nullable
    private o4.a<Integer, Integer> Q;
    @Nullable
    private o4.a<Integer, Integer> R;
    @Nullable
    private o4.a<Float, Float> S;
    @Nullable
    private o4.a<Float, Float> T;
    @Nullable
    private o4.a<Float, Float> U;
    @Nullable
    private o4.a<Float, Float> V;
    @Nullable
    private o4.a<Float, Float> W;
    @Nullable
    private o4.a<Typeface, Typeface> X;

    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15076a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                q4.b$a[] r0 = q4.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15076a = r0
                q4.b$a r1 = q4.b.a.LEFT_ALIGN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f15076a     // Catch:{ NoSuchFieldError -> 0x001d }
                q4.b$a r1 = q4.b.a.RIGHT_ALIGN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f15076a     // Catch:{ NoSuchFieldError -> 0x0028 }
                q4.b$a r1 = q4.b.a.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t4.i.c.<clinit>():void");
        }
    }

    i(j0 j0Var, e eVar) {
        super(j0Var, eVar);
        r4.b bVar;
        r4.b bVar2;
        r4.a aVar;
        r4.a aVar2;
        this.M = j0Var;
        this.N = eVar.b();
        o c10 = eVar.s().a();
        this.L = c10;
        c10.a(this);
        i(c10);
        r4.k t10 = eVar.t();
        if (!(t10 == null || (aVar2 = t10.f14255a) == null)) {
            o4.a<Integer, Integer> a10 = aVar2.a();
            this.O = a10;
            a10.a(this);
            i(this.O);
        }
        if (!(t10 == null || (aVar = t10.f14256b) == null)) {
            o4.a<Integer, Integer> a11 = aVar.a();
            this.Q = a11;
            a11.a(this);
            i(this.Q);
        }
        if (!(t10 == null || (bVar2 = t10.f14257c) == null)) {
            o4.a<Float, Float> a12 = bVar2.a();
            this.S = a12;
            a12.a(this);
            i(this.S);
        }
        if (t10 != null && (bVar = t10.f14258d) != null) {
            o4.a<Float, Float> a13 = bVar.a();
            this.U = a13;
            a13.a(this);
            i(this.U);
        }
    }

    private String O(String str, int i10) {
        int codePointAt = str.codePointAt(i10);
        int charCount = Character.charCount(codePointAt) + i10;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!c0(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j10 = (long) codePointAt;
        if (this.J.e(j10)) {
            return this.J.h(j10);
        }
        this.D.setLength(0);
        while (i10 < charCount) {
            int codePointAt3 = str.codePointAt(i10);
            this.D.appendCodePoint(codePointAt3);
            i10 += Character.charCount(codePointAt3);
        }
        String sb2 = this.D.toString();
        this.J.m(j10, sb2);
        return sb2;
    }

    private void P(q4.b bVar, int i10) {
        int i11;
        o4.a<Integer, Integer> aVar = this.P;
        if (aVar != null) {
            this.G.setColor(aVar.h().intValue());
        } else {
            o4.a<Integer, Integer> aVar2 = this.O;
            if (aVar2 != null) {
                this.G.setColor(aVar2.h().intValue());
            } else {
                this.G.setColor(bVar.f13892h);
            }
        }
        o4.a<Integer, Integer> aVar3 = this.R;
        if (aVar3 != null) {
            this.H.setColor(aVar3.h().intValue());
        } else {
            o4.a<Integer, Integer> aVar4 = this.Q;
            if (aVar4 != null) {
                this.H.setColor(aVar4.h().intValue());
            } else {
                this.H.setColor(bVar.f13893i);
            }
        }
        if (this.f15044x.h() == null) {
            i11 = 100;
        } else {
            i11 = this.f15044x.h().h().intValue();
        }
        int i12 = (((i11 * 255) / 100) * i10) / 255;
        this.G.setAlpha(i12);
        this.H.setAlpha(i12);
        o4.a<Float, Float> aVar5 = this.T;
        if (aVar5 != null) {
            this.H.setStrokeWidth(aVar5.h().floatValue());
            return;
        }
        o4.a<Float, Float> aVar6 = this.S;
        if (aVar6 != null) {
            this.H.setStrokeWidth(aVar6.h().floatValue());
        } else {
            this.H.setStrokeWidth(bVar.f13894j * l.e());
        }
    }

    private void Q(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    private void R(q4.d dVar, float f10, q4.b bVar, Canvas canvas) {
        List<n4.d> Z = Z(dVar);
        for (int i10 = 0; i10 < Z.size(); i10++) {
            Path path = Z.get(i10).getPath();
            path.computeBounds(this.E, false);
            this.F.reset();
            this.F.preTranslate(0.0f, (-bVar.f13891g) * l.e());
            this.F.preScale(f10, f10);
            path.transform(this.F);
            if (bVar.f13895k) {
                U(path, this.G, canvas);
                U(path, this.H, canvas);
            } else {
                U(path, this.H, canvas);
                U(path, this.G, canvas);
            }
        }
    }

    private void S(String str, q4.b bVar, Canvas canvas) {
        if (bVar.f13895k) {
            Q(str, this.G, canvas);
            Q(str, this.H, canvas);
            return;
        }
        Q(str, this.H, canvas);
        Q(str, this.G, canvas);
    }

    private void T(String str, q4.b bVar, Canvas canvas, float f10) {
        int i10 = 0;
        while (i10 < str.length()) {
            String O2 = O(str, i10);
            i10 += O2.length();
            S(O2, bVar, canvas);
            canvas.translate(this.G.measureText(O2) + f10, 0.0f);
        }
    }

    private void U(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    private void V(String str, q4.b bVar, q4.c cVar, Canvas canvas, float f10, float f11, float f12) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            q4.d f13 = this.N.c().f(q4.d.c(str.charAt(i10), cVar.a(), cVar.c()));
            if (f13 != null) {
                R(f13, f11, bVar, canvas);
                canvas.translate((((float) f13.b()) * f11 * l.e()) + f12, 0.0f);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void W(q4.b r19, q4.c r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.b0(r9)
            if (r0 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.String r1 = r8.f13885a
            l4.j0 r2 = r7.M
            r2.Y()
            android.graphics.Paint r2 = r7.G
            r2.setTypeface(r0)
            o4.a<java.lang.Float, java.lang.Float> r0 = r7.W
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r0.h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x002c
        L_0x002a:
            float r0 = r8.f13887c
        L_0x002c:
            android.graphics.Paint r2 = r7.G
            float r3 = x4.l.e()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.H
            android.graphics.Paint r3 = r7.G
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.H
            android.graphics.Paint r3 = r7.G
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.f13889e
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            o4.a<java.lang.Float, java.lang.Float> r3 = r7.V
            if (r3 == 0) goto L_0x0063
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L_0x0061:
            float r2 = r2 + r3
            goto L_0x0072
        L_0x0063:
            o4.a<java.lang.Float, java.lang.Float> r3 = r7.U
            if (r3 == 0) goto L_0x0072
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L_0x0061
        L_0x0072:
            float r3 = x4.l.e()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r2 / r0
            java.util.List r12 = r7.a0(r1)
            int r13 = r12.size()
            r0 = -1
            r14 = 0
            r6 = 0
            r15 = -1
        L_0x008a:
            if (r6 >= r13) goto L_0x00d6
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.f13897m
            if (r0 != 0) goto L_0x009a
            r0 = 0
            r2 = 0
            goto L_0x009d
        L_0x009a:
            float r0 = r0.x
            r2 = r0
        L_0x009d:
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.e0(r1, r2, r3, r4, r5, r6)
            r1 = 0
        L_0x00ae:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x00d3
            java.lang.Object r2 = r0.get(r1)
            t4.i$d r2 = (t4.i.d) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = r2.f15078b
            r7.d0(r10, r8, r15, r3)
            java.lang.String r2 = r2.f15077a
            r7.T(r2, r8, r10, r11)
            r21.restore()
            int r1 = r1 + 1
            goto L_0x00ae
        L_0x00d3:
            int r6 = r17 + 1
            goto L_0x008a
        L_0x00d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.i.W(q4.b, q4.c, android.graphics.Canvas):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void X(q4.b r21, android.graphics.Matrix r22, q4.c r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            o4.a<java.lang.Float, java.lang.Float> r0 = r8.W
            if (r0 == 0) goto L_0x0013
            java.lang.Object r0 = r0.h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0015
        L_0x0013:
            float r0 = r9.f13887c
        L_0x0015:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = x4.l.g(r22)
            java.lang.String r0 = r9.f13885a
            java.util.List r12 = r8.a0(r0)
            int r13 = r12.size()
            int r0 = r9.f13889e
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            o4.a<java.lang.Float, java.lang.Float> r1 = r8.V
            if (r1 == 0) goto L_0x003d
            java.lang.Object r1 = r1.h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L_0x003b:
            float r0 = r0 + r1
            goto L_0x004c
        L_0x003d:
            o4.a<java.lang.Float, java.lang.Float> r1 = r8.U
            if (r1 == 0) goto L_0x004c
            java.lang.Object r1 = r1.h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L_0x003b
        L_0x004c:
            r14 = r0
            r0 = -1
            r15 = 0
            r6 = 0
            r7 = -1
        L_0x0051:
            if (r6 >= r13) goto L_0x00b2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.f13897m
            if (r0 != 0) goto L_0x0061
            r0 = 0
            r2 = 0
            goto L_0x0064
        L_0x0061:
            float r0 = r0.x
            r2 = r0
        L_0x0064:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.e0(r1, r2, r3, r4, r5, r6)
            r5 = 0
        L_0x0075:
            int r0 = r6.size()
            if (r5 >= r0) goto L_0x00af
            java.lang.Object r0 = r6.get(r5)
            t4.i$d r0 = (t4.i.d) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = r0.f15078b
            r4 = r24
            r8.d0(r4, r9, r7, r1)
            java.lang.String r1 = r0.f15077a
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.V(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L_0x0075
        L_0x00af:
            int r6 = r17 + 1
            goto L_0x0051
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.i.X(q4.b, android.graphics.Matrix, q4.c, android.graphics.Canvas):void");
    }

    private d Y(int i10) {
        for (int size = this.K.size(); size < i10; size++) {
            this.K.add(new d((a) null));
        }
        return this.K.get(i10 - 1);
    }

    private List<n4.d> Z(q4.d dVar) {
        if (this.I.containsKey(dVar)) {
            return this.I.get(dVar);
        }
        List<p> a10 = dVar.a();
        int size = a10.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new n4.d(this.M, this, a10.get(i10), this.N));
        }
        this.I.put(dVar, arrayList);
        return arrayList;
    }

    private List<String> a0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    private Typeface b0(q4.c cVar) {
        Typeface h10;
        o4.a<Typeface, Typeface> aVar = this.X;
        if (aVar != null && (h10 = aVar.h()) != null) {
            return h10;
        }
        Typeface Z = this.M.Z(cVar);
        if (Z != null) {
            return Z;
        }
        return cVar.d();
    }

    private boolean c0(int i10) {
        if (Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19) {
            return true;
        }
        return false;
    }

    private void d0(Canvas canvas, q4.b bVar, int i10, float f10) {
        float f11;
        float f12;
        PointF pointF = bVar.f13896l;
        PointF pointF2 = bVar.f13897m;
        float e10 = l.e();
        float f13 = 0.0f;
        if (pointF == null) {
            f11 = 0.0f;
        } else {
            f11 = (bVar.f13890f * e10) + pointF.y;
        }
        float f14 = (((float) i10) * bVar.f13890f * e10) + f11;
        if (pointF == null) {
            f12 = 0.0f;
        } else {
            f12 = pointF.x;
        }
        if (pointF2 != null) {
            f13 = pointF2.x;
        }
        int i11 = c.f15076a[bVar.f13888d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f14);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f14);
        } else if (i11 == 3) {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f14);
        }
    }

    private List<d> e0(String str, float f10, q4.c cVar, float f11, float f12, boolean z10) {
        float f13;
        String str2 = str;
        float f14 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        float f15 = 0.0f;
        int i12 = 0;
        float f16 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char charAt = str2.charAt(i13);
            if (z10) {
                q4.d f17 = this.N.c().f(q4.d.c(charAt, cVar.a(), cVar.c()));
                if (f17 == null) {
                } else {
                    f13 = ((float) f17.b()) * f11 * l.e();
                }
            } else {
                f13 = this.G.measureText(str2.substring(i13, i13 + 1));
            }
            float f18 = f13 + f12;
            if (charAt == ' ') {
                z11 = true;
                f16 = f18;
            } else if (z11) {
                i12 = i13;
                f15 = f18;
                z11 = false;
            } else {
                f15 += f18;
            }
            f14 += f18;
            if (f10 > 0.0f && f14 >= f10 && charAt != ' ') {
                i10++;
                d Y = Y(i10);
                if (i12 == i11) {
                    String substring = str2.substring(i11, i13);
                    String trim = substring.trim();
                    Y.c(trim, (f14 - f18) - (((float) (trim.length() - substring.length())) * f16));
                    i11 = i13;
                    i12 = i11;
                    f14 = f18;
                    f15 = f14;
                } else {
                    String substring2 = str2.substring(i11, i12 - 1);
                    String trim2 = substring2.trim();
                    Y.c(trim2, ((f14 - f15) - (((float) (substring2.length() - trim2.length())) * f16)) - f16);
                    f14 = f15;
                    i11 = i12;
                }
            }
        }
        if (f14 > 0.0f) {
            i10++;
            Y(i10).c(str2.substring(i11), f14);
        }
        return this.K.subList(0, i10);
    }

    public <T> void d(T t10, @Nullable y4.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == o0.f12028a) {
            o4.a<Integer, Integer> aVar = this.P;
            if (aVar != null) {
                G(aVar);
            }
            if (cVar == null) {
                this.P = null;
                return;
            }
            q qVar = new q(cVar);
            this.P = qVar;
            qVar.a(this);
            i(this.P);
        } else if (t10 == o0.f12029b) {
            o4.a<Integer, Integer> aVar2 = this.R;
            if (aVar2 != null) {
                G(aVar2);
            }
            if (cVar == null) {
                this.R = null;
                return;
            }
            q qVar2 = new q(cVar);
            this.R = qVar2;
            qVar2.a(this);
            i(this.R);
        } else if (t10 == o0.f12046s) {
            o4.a<Float, Float> aVar3 = this.T;
            if (aVar3 != null) {
                G(aVar3);
            }
            if (cVar == null) {
                this.T = null;
                return;
            }
            q qVar3 = new q(cVar);
            this.T = qVar3;
            qVar3.a(this);
            i(this.T);
        } else if (t10 == o0.f12047t) {
            o4.a<Float, Float> aVar4 = this.V;
            if (aVar4 != null) {
                G(aVar4);
            }
            if (cVar == null) {
                this.V = null;
                return;
            }
            q qVar4 = new q(cVar);
            this.V = qVar4;
            qVar4.a(this);
            i(this.V);
        } else if (t10 == o0.F) {
            o4.a<Float, Float> aVar5 = this.W;
            if (aVar5 != null) {
                G(aVar5);
            }
            if (cVar == null) {
                this.W = null;
                return;
            }
            q qVar5 = new q(cVar);
            this.W = qVar5;
            qVar5.a(this);
            i(this.W);
        } else if (t10 == o0.M) {
            o4.a<Typeface, Typeface> aVar6 = this.X;
            if (aVar6 != null) {
                G(aVar6);
            }
            if (cVar == null) {
                this.X = null;
                return;
            }
            q qVar6 = new q(cVar);
            this.X = qVar6;
            qVar6.a(this);
            i(this.X);
        } else if (t10 == o0.O) {
            this.L.q(cVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, (float) this.N.b().width(), (float) this.N.b().height());
    }

    /* access modifiers changed from: package-private */
    public void t(Canvas canvas, Matrix matrix, int i10) {
        q4.b bVar = (q4.b) this.L.h();
        q4.c cVar = this.N.g().get(bVar.f13886b);
        if (cVar != null) {
            canvas.save();
            canvas.concat(matrix);
            P(bVar, i10);
            if (this.M.f1()) {
                X(bVar, matrix, cVar, canvas);
            } else {
                W(bVar, cVar, canvas);
            }
            canvas.restore();
        }
    }

    private static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f15077a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public float f15078b;

        private d() {
            this.f15077a = "";
            this.f15078b = 0.0f;
        }

        /* access modifiers changed from: package-private */
        public void c(String str, float f10) {
            this.f15077a = str;
            this.f15078b = f10;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}
