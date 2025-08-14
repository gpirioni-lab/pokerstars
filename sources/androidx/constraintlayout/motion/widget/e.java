package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.i;
import java.util.HashMap;
import java.util.HashSet;

public class e extends d {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f3275g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f3276h = -1;

    /* renamed from: i  reason: collision with root package name */
    private boolean f3277i = false;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public float f3278j = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public float f3279k = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public float f3280l = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public float f3281m = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public float f3282n = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public float f3283o = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public float f3284p = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public float f3285q = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public float f3286r = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public float f3287s = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public float f3288t = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public float f3289u = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public float f3290v = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public float f3291w = Float.NaN;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static SparseIntArray f3292a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3292a = sparseIntArray;
            sparseIntArray.append(i.f4052q5, 1);
            f3292a.append(i.B5, 2);
            f3292a.append(i.f4136x5, 4);
            f3292a.append(i.f4148y5, 5);
            f3292a.append(i.f4160z5, 6);
            f3292a.append(i.f4064r5, 19);
            f3292a.append(i.f4076s5, 20);
            f3292a.append(i.f4112v5, 7);
            f3292a.append(i.H5, 8);
            f3292a.append(i.G5, 9);
            f3292a.append(i.F5, 10);
            f3292a.append(i.D5, 12);
            f3292a.append(i.C5, 13);
            f3292a.append(i.f4124w5, 14);
            f3292a.append(i.f4088t5, 15);
            f3292a.append(i.f4100u5, 16);
            f3292a.append(i.A5, 17);
            f3292a.append(i.E5, 18);
        }

        public static void a(e eVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f3292a.get(index)) {
                    case 1:
                        float unused = eVar.f3278j = typedArray.getFloat(index, eVar.f3278j);
                        break;
                    case 2:
                        float unused2 = eVar.f3279k = typedArray.getDimension(index, eVar.f3279k);
                        break;
                    case 4:
                        float unused3 = eVar.f3280l = typedArray.getFloat(index, eVar.f3280l);
                        break;
                    case 5:
                        float unused4 = eVar.f3281m = typedArray.getFloat(index, eVar.f3281m);
                        break;
                    case 6:
                        float unused5 = eVar.f3282n = typedArray.getFloat(index, eVar.f3282n);
                        break;
                    case 7:
                        float unused6 = eVar.f3286r = typedArray.getFloat(index, eVar.f3286r);
                        break;
                    case 8:
                        float unused7 = eVar.f3285q = typedArray.getFloat(index, eVar.f3285q);
                        break;
                    case 9:
                        String unused8 = eVar.f3275g = typedArray.getString(index);
                        break;
                    case 10:
                        if (!p.O0) {
                            if (typedArray.peekValue(index).type != 3) {
                                eVar.f3271b = typedArray.getResourceId(index, eVar.f3271b);
                                break;
                            } else {
                                eVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, eVar.f3271b);
                            eVar.f3271b = resourceId;
                            if (resourceId != -1) {
                                break;
                            } else {
                                eVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        }
                    case 12:
                        eVar.f3270a = typedArray.getInt(index, eVar.f3270a);
                        break;
                    case 13:
                        int unused9 = eVar.f3276h = typedArray.getInteger(index, eVar.f3276h);
                        break;
                    case 14:
                        float unused10 = eVar.f3287s = typedArray.getFloat(index, eVar.f3287s);
                        break;
                    case 15:
                        float unused11 = eVar.f3288t = typedArray.getDimension(index, eVar.f3288t);
                        break;
                    case 16:
                        float unused12 = eVar.f3289u = typedArray.getDimension(index, eVar.f3289u);
                        break;
                    case 17:
                        float unused13 = eVar.f3290v = typedArray.getDimension(index, eVar.f3290v);
                        break;
                    case 18:
                        float unused14 = eVar.f3291w = typedArray.getFloat(index, eVar.f3291w);
                        break;
                    case 19:
                        float unused15 = eVar.f3283o = typedArray.getDimension(index, eVar.f3283o);
                        break;
                    case 20:
                        float unused16 = eVar.f3284p = typedArray.getDimension(index, eVar.f3284p);
                        break;
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3292a.get(index));
                        break;
                }
            }
        }
    }

    public e() {
        this.f3273d = 1;
        this.f3274e = new HashMap<>();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009a, code lost:
        if (r1.equals("scaleY") == false) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.HashMap<java.lang.String, r1.c> r7) {
        /*
            r6 = this;
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01e0
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.get(r1)
            n1.j r2 = (n1.j) r2
            if (r2 != 0) goto L_0x001d
            goto L_0x0008
        L_0x001d:
            java.lang.String r3 = "CUSTOM"
            boolean r3 = r1.startsWith(r3)
            r4 = 7
            if (r3 == 0) goto L_0x003c
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r6.f3274e
            java.lang.Object r1 = r3.get(r1)
            androidx.constraintlayout.widget.a r1 = (androidx.constraintlayout.widget.a) r1
            if (r1 == 0) goto L_0x0008
            r1.c$b r2 = (r1.c.b) r2
            int r3 = r6.f3270a
            r2.h(r3, r1)
            goto L_0x0008
        L_0x003c:
            r3 = -1
            int r5 = r1.hashCode()
            switch(r5) {
                case -1249320806: goto L_0x00e2;
                case -1249320805: goto L_0x00d6;
                case -1225497657: goto L_0x00ca;
                case -1225497656: goto L_0x00be;
                case -1225497655: goto L_0x00b3;
                case -1001078227: goto L_0x00a8;
                case -908189618: goto L_0x009d;
                case -908189617: goto L_0x0094;
                case -760884510: goto L_0x0088;
                case -760884509: goto L_0x007b;
                case -40300674: goto L_0x006e;
                case -4379043: goto L_0x0061;
                case 37232917: goto L_0x0054;
                case 92909918: goto L_0x0047;
                default: goto L_0x0044;
            }
        L_0x0044:
            r4 = -1
            goto L_0x00ed
        L_0x0047:
            java.lang.String r4 = "alpha"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0050
            goto L_0x0044
        L_0x0050:
            r4 = 13
            goto L_0x00ed
        L_0x0054:
            java.lang.String r4 = "transitionPathRotate"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x005d
            goto L_0x0044
        L_0x005d:
            r4 = 12
            goto L_0x00ed
        L_0x0061:
            java.lang.String r4 = "elevation"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x006a
            goto L_0x0044
        L_0x006a:
            r4 = 11
            goto L_0x00ed
        L_0x006e:
            java.lang.String r4 = "rotation"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0077
            goto L_0x0044
        L_0x0077:
            r4 = 10
            goto L_0x00ed
        L_0x007b:
            java.lang.String r4 = "transformPivotY"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0084
            goto L_0x0044
        L_0x0084:
            r4 = 9
            goto L_0x00ed
        L_0x0088:
            java.lang.String r4 = "transformPivotX"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x0091
            goto L_0x0044
        L_0x0091:
            r4 = 8
            goto L_0x00ed
        L_0x0094:
            java.lang.String r5 = "scaleY"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x00ed
            goto L_0x0044
        L_0x009d:
            java.lang.String r4 = "scaleX"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00a6
            goto L_0x0044
        L_0x00a6:
            r4 = 6
            goto L_0x00ed
        L_0x00a8:
            java.lang.String r4 = "progress"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00b1
            goto L_0x0044
        L_0x00b1:
            r4 = 5
            goto L_0x00ed
        L_0x00b3:
            java.lang.String r4 = "translationZ"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00bc
            goto L_0x0044
        L_0x00bc:
            r4 = 4
            goto L_0x00ed
        L_0x00be:
            java.lang.String r4 = "translationY"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00c8
            goto L_0x0044
        L_0x00c8:
            r4 = 3
            goto L_0x00ed
        L_0x00ca:
            java.lang.String r4 = "translationX"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00d4
            goto L_0x0044
        L_0x00d4:
            r4 = 2
            goto L_0x00ed
        L_0x00d6:
            java.lang.String r4 = "rotationY"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00e0
            goto L_0x0044
        L_0x00e0:
            r4 = 1
            goto L_0x00ed
        L_0x00e2:
            java.lang.String r4 = "rotationX"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x00ec
            goto L_0x0044
        L_0x00ec:
            r4 = 0
        L_0x00ed:
            switch(r4) {
                case 0: goto L_0x01cf;
                case 1: goto L_0x01be;
                case 2: goto L_0x01ad;
                case 3: goto L_0x019c;
                case 4: goto L_0x018b;
                case 5: goto L_0x017a;
                case 6: goto L_0x0169;
                case 7: goto L_0x0158;
                case 8: goto L_0x0147;
                case 9: goto L_0x0136;
                case 10: goto L_0x0125;
                case 11: goto L_0x0114;
                case 12: goto L_0x0103;
                case 13: goto L_0x00f2;
                default: goto L_0x00f0;
            }
        L_0x00f0:
            goto L_0x0008
        L_0x00f2:
            float r1 = r6.f3278j
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3278j
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0103:
            float r1 = r6.f3285q
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3285q
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0114:
            float r1 = r6.f3279k
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3279k
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0125:
            float r1 = r6.f3280l
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3280l
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0136:
            float r1 = r6.f3282n
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3284p
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0147:
            float r1 = r6.f3281m
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3283o
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0158:
            float r1 = r6.f3287s
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3287s
            r2.b(r1, r3)
            goto L_0x0008
        L_0x0169:
            float r1 = r6.f3286r
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3286r
            r2.b(r1, r3)
            goto L_0x0008
        L_0x017a:
            float r1 = r6.f3291w
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3291w
            r2.b(r1, r3)
            goto L_0x0008
        L_0x018b:
            float r1 = r6.f3290v
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3290v
            r2.b(r1, r3)
            goto L_0x0008
        L_0x019c:
            float r1 = r6.f3289u
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3289u
            r2.b(r1, r3)
            goto L_0x0008
        L_0x01ad:
            float r1 = r6.f3288t
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3288t
            r2.b(r1, r3)
            goto L_0x0008
        L_0x01be:
            float r1 = r6.f3282n
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3282n
            r2.b(r1, r3)
            goto L_0x0008
        L_0x01cf:
            float r1 = r6.f3281m
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f3270a
            float r3 = r6.f3281m
            r2.b(r1, r3)
            goto L_0x0008
        L_0x01e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.e.a(java.util.HashMap):void");
    }

    /* renamed from: b */
    public d clone() {
        return new e().c(this);
    }

    public d c(d dVar) {
        super.c(dVar);
        e eVar = (e) dVar;
        this.f3276h = eVar.f3276h;
        this.f3277i = eVar.f3277i;
        this.f3278j = eVar.f3278j;
        this.f3279k = eVar.f3279k;
        this.f3280l = eVar.f3280l;
        this.f3281m = eVar.f3281m;
        this.f3282n = eVar.f3282n;
        this.f3283o = eVar.f3283o;
        this.f3284p = eVar.f3284p;
        this.f3285q = eVar.f3285q;
        this.f3286r = eVar.f3286r;
        this.f3287s = eVar.f3287s;
        this.f3288t = eVar.f3288t;
        this.f3289u = eVar.f3289u;
        this.f3290v = eVar.f3290v;
        this.f3291w = eVar.f3291w;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f3278j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3279k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3280l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3281m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3282n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3283o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f3284p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f3288t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3289u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3290v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f3285q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3286r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3287s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3291w)) {
            hashSet.add("progress");
        }
        if (this.f3274e.size() > 0) {
            for (String str : this.f3274e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, i.f4040p5));
    }

    public void f(HashMap<String, Integer> hashMap) {
        if (this.f3276h != -1) {
            if (!Float.isNaN(this.f3278j)) {
                hashMap.put("alpha", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3279k)) {
                hashMap.put("elevation", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3280l)) {
                hashMap.put("rotation", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3281m)) {
                hashMap.put("rotationX", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3282n)) {
                hashMap.put("rotationY", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3283o)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3284p)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3288t)) {
                hashMap.put("translationX", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3289u)) {
                hashMap.put("translationY", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3290v)) {
                hashMap.put("translationZ", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3285q)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3286r)) {
                hashMap.put("scaleX", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3287s)) {
                hashMap.put("scaleY", Integer.valueOf(this.f3276h));
            }
            if (!Float.isNaN(this.f3291w)) {
                hashMap.put("progress", Integer.valueOf(this.f3276h));
            }
            if (this.f3274e.size() > 0) {
                for (String str : this.f3274e.keySet()) {
                    hashMap.put("CUSTOM," + str, Integer.valueOf(this.f3276h));
                }
            }
        }
    }
}
