package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.i;
import java.util.HashMap;
import java.util.HashSet;
import r1.c;

public class j extends d {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f3330g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f3331h = -1;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float f3332i = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public float f3333j = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public float f3334k = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public float f3335l = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public float f3336m = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public float f3337n = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public float f3338o = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public float f3339p = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public float f3340q = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public float f3341r = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public float f3342s = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public float f3343t = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public int f3344u = 0;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public String f3345v = null;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public float f3346w = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public float f3347x = 0.0f;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static SparseIntArray f3348a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3348a = sparseIntArray;
            sparseIntArray.append(i.f4113v6, 1);
            f3348a.append(i.E6, 2);
            f3348a.append(i.A6, 4);
            f3348a.append(i.B6, 5);
            f3348a.append(i.C6, 6);
            f3348a.append(i.f4149y6, 7);
            f3348a.append(i.K6, 8);
            f3348a.append(i.J6, 9);
            f3348a.append(i.I6, 10);
            f3348a.append(i.G6, 12);
            f3348a.append(i.F6, 13);
            f3348a.append(i.f4161z6, 14);
            f3348a.append(i.f4125w6, 15);
            f3348a.append(i.f4137x6, 16);
            f3348a.append(i.D6, 17);
            f3348a.append(i.H6, 18);
            f3348a.append(i.M6, 20);
            f3348a.append(i.L6, 21);
            f3348a.append(i.N6, 19);
        }

        public static void a(j jVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f3348a.get(index)) {
                    case 1:
                        float unused = jVar.f3332i = typedArray.getFloat(index, jVar.f3332i);
                        break;
                    case 2:
                        float unused2 = jVar.f3333j = typedArray.getDimension(index, jVar.f3333j);
                        break;
                    case 4:
                        float unused3 = jVar.f3334k = typedArray.getFloat(index, jVar.f3334k);
                        break;
                    case 5:
                        float unused4 = jVar.f3335l = typedArray.getFloat(index, jVar.f3335l);
                        break;
                    case 6:
                        float unused5 = jVar.f3336m = typedArray.getFloat(index, jVar.f3336m);
                        break;
                    case 7:
                        float unused6 = jVar.f3338o = typedArray.getFloat(index, jVar.f3338o);
                        break;
                    case 8:
                        float unused7 = jVar.f3337n = typedArray.getFloat(index, jVar.f3337n);
                        break;
                    case 9:
                        String unused8 = jVar.f3330g = typedArray.getString(index);
                        break;
                    case 10:
                        if (!p.O0) {
                            if (typedArray.peekValue(index).type != 3) {
                                jVar.f3271b = typedArray.getResourceId(index, jVar.f3271b);
                                break;
                            } else {
                                jVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, jVar.f3271b);
                            jVar.f3271b = resourceId;
                            if (resourceId != -1) {
                                break;
                            } else {
                                jVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        }
                    case 12:
                        jVar.f3270a = typedArray.getInt(index, jVar.f3270a);
                        break;
                    case 13:
                        int unused9 = jVar.f3331h = typedArray.getInteger(index, jVar.f3331h);
                        break;
                    case 14:
                        float unused10 = jVar.f3339p = typedArray.getFloat(index, jVar.f3339p);
                        break;
                    case 15:
                        float unused11 = jVar.f3340q = typedArray.getDimension(index, jVar.f3340q);
                        break;
                    case 16:
                        float unused12 = jVar.f3341r = typedArray.getDimension(index, jVar.f3341r);
                        break;
                    case 17:
                        float unused13 = jVar.f3342s = typedArray.getDimension(index, jVar.f3342s);
                        break;
                    case 18:
                        float unused14 = jVar.f3343t = typedArray.getFloat(index, jVar.f3343t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type != 3) {
                            int unused15 = jVar.f3344u = typedArray.getInt(index, jVar.f3344u);
                            break;
                        } else {
                            String unused16 = jVar.f3345v = typedArray.getString(index);
                            int unused17 = jVar.f3344u = 7;
                            break;
                        }
                    case 20:
                        float unused18 = jVar.f3346w = typedArray.getFloat(index, jVar.f3346w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type != 5) {
                            float unused19 = jVar.f3347x = typedArray.getFloat(index, jVar.f3347x);
                            break;
                        } else {
                            float unused20 = jVar.f3347x = typedArray.getDimension(index, jVar.f3347x);
                            break;
                        }
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3348a.get(index));
                        break;
                }
            }
        }
    }

    public j() {
        this.f3273d = 3;
        this.f3274e = new HashMap<>();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r1.equals("scaleY") == false) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P(java.util.HashMap<java.lang.String, r1.d> r11) {
        /*
            r10 = this;
            java.util.Set r0 = r11.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x020d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r11.get(r1)
            r3 = r2
            r1.d r3 = (r1.d) r3
            if (r3 != 0) goto L_0x001e
            goto L_0x0008
        L_0x001e:
            java.lang.String r2 = "CUSTOM"
            boolean r2 = r1.startsWith(r2)
            r4 = 7
            if (r2 == 0) goto L_0x0045
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r2 = r10.f3274e
            java.lang.Object r1 = r2.get(r1)
            r6 = r1
            androidx.constraintlayout.widget.a r6 = (androidx.constraintlayout.widget.a) r6
            if (r6 == 0) goto L_0x0008
            r4 = r3
            r1.d$b r4 = (r1.d.b) r4
            int r5 = r10.f3270a
            float r7 = r10.f3346w
            int r8 = r10.f3344u
            float r9 = r10.f3347x
            r4.j(r5, r6, r7, r8, r9)
            goto L_0x0008
        L_0x0045:
            r2 = -1
            int r5 = r1.hashCode()
            switch(r5) {
                case -1249320806: goto L_0x00ce;
                case -1249320805: goto L_0x00c3;
                case -1225497657: goto L_0x00b8;
                case -1225497656: goto L_0x00ad;
                case -1225497655: goto L_0x00a2;
                case -1001078227: goto L_0x0097;
                case -908189618: goto L_0x008c;
                case -908189617: goto L_0x0083;
                case -40300674: goto L_0x0077;
                case -4379043: goto L_0x006a;
                case 37232917: goto L_0x005d;
                case 92909918: goto L_0x0050;
                default: goto L_0x004d;
            }
        L_0x004d:
            r4 = -1
            goto L_0x00d9
        L_0x0050:
            java.lang.String r4 = "alpha"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0059
            goto L_0x004d
        L_0x0059:
            r4 = 11
            goto L_0x00d9
        L_0x005d:
            java.lang.String r4 = "transitionPathRotate"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0066
            goto L_0x004d
        L_0x0066:
            r4 = 10
            goto L_0x00d9
        L_0x006a:
            java.lang.String r4 = "elevation"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0073
            goto L_0x004d
        L_0x0073:
            r4 = 9
            goto L_0x00d9
        L_0x0077:
            java.lang.String r4 = "rotation"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0080
            goto L_0x004d
        L_0x0080:
            r4 = 8
            goto L_0x00d9
        L_0x0083:
            java.lang.String r5 = "scaleY"
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x00d9
            goto L_0x004d
        L_0x008c:
            java.lang.String r4 = "scaleX"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x0095
            goto L_0x004d
        L_0x0095:
            r4 = 6
            goto L_0x00d9
        L_0x0097:
            java.lang.String r4 = "progress"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00a0
            goto L_0x004d
        L_0x00a0:
            r4 = 5
            goto L_0x00d9
        L_0x00a2:
            java.lang.String r4 = "translationZ"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00ab
            goto L_0x004d
        L_0x00ab:
            r4 = 4
            goto L_0x00d9
        L_0x00ad:
            java.lang.String r4 = "translationY"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00b6
            goto L_0x004d
        L_0x00b6:
            r4 = 3
            goto L_0x00d9
        L_0x00b8:
            java.lang.String r4 = "translationX"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00c1
            goto L_0x004d
        L_0x00c1:
            r4 = 2
            goto L_0x00d9
        L_0x00c3:
            java.lang.String r4 = "rotationY"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00cc
            goto L_0x004d
        L_0x00cc:
            r4 = 1
            goto L_0x00d9
        L_0x00ce:
            java.lang.String r4 = "rotationX"
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L_0x00d8
            goto L_0x004d
        L_0x00d8:
            r4 = 0
        L_0x00d9:
            switch(r4) {
                case 0: goto L_0x01f6;
                case 1: goto L_0x01df;
                case 2: goto L_0x01c8;
                case 3: goto L_0x01b1;
                case 4: goto L_0x019a;
                case 5: goto L_0x0183;
                case 6: goto L_0x016c;
                case 7: goto L_0x0155;
                case 8: goto L_0x013e;
                case 9: goto L_0x0127;
                case 10: goto L_0x0110;
                case 11: goto L_0x00f9;
                default: goto L_0x00dc;
            }
        L_0x00dc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UNKNOWN addValues \""
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = "\""
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "KeyTimeCycles"
            android.util.Log.e(r2, r1)
            goto L_0x0008
        L_0x00f9:
            float r1 = r10.f3332i
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3332i
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x0110:
            float r1 = r10.f3337n
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3337n
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x0127:
            float r1 = r10.f3333j
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3333j
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x013e:
            float r1 = r10.f3334k
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3334k
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x0155:
            float r1 = r10.f3339p
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3339p
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x016c:
            float r1 = r10.f3338o
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3338o
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x0183:
            float r1 = r10.f3343t
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3343t
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x019a:
            float r1 = r10.f3342s
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3342s
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x01b1:
            float r1 = r10.f3341r
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3341r
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x01c8:
            float r1 = r10.f3340q
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3340q
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x01df:
            float r1 = r10.f3336m
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3336m
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x01f6:
            float r1 = r10.f3335l
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f3270a
            float r5 = r10.f3335l
            float r6 = r10.f3346w
            int r7 = r10.f3344u
            float r8 = r10.f3347x
            r3.b(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x020d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.j.P(java.util.HashMap):void");
    }

    public void a(HashMap<String, c> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    /* renamed from: b */
    public d clone() {
        return new j().c(this);
    }

    public d c(d dVar) {
        super.c(dVar);
        j jVar = (j) dVar;
        this.f3330g = jVar.f3330g;
        this.f3331h = jVar.f3331h;
        this.f3344u = jVar.f3344u;
        this.f3346w = jVar.f3346w;
        this.f3347x = jVar.f3347x;
        this.f3343t = jVar.f3343t;
        this.f3332i = jVar.f3332i;
        this.f3333j = jVar.f3333j;
        this.f3334k = jVar.f3334k;
        this.f3337n = jVar.f3337n;
        this.f3335l = jVar.f3335l;
        this.f3336m = jVar.f3336m;
        this.f3338o = jVar.f3338o;
        this.f3339p = jVar.f3339p;
        this.f3340q = jVar.f3340q;
        this.f3341r = jVar.f3341r;
        this.f3342s = jVar.f3342s;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f3332i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3333j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3334k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3335l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3336m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3340q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3341r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3342s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f3337n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3338o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3339p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3343t)) {
            hashSet.add("progress");
        }
        if (this.f3274e.size() > 0) {
            for (String str : this.f3274e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, i.f4101u6));
    }

    public void f(HashMap<String, Integer> hashMap) {
        if (this.f3331h != -1) {
            if (!Float.isNaN(this.f3332i)) {
                hashMap.put("alpha", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3333j)) {
                hashMap.put("elevation", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3334k)) {
                hashMap.put("rotation", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3335l)) {
                hashMap.put("rotationX", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3336m)) {
                hashMap.put("rotationY", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3340q)) {
                hashMap.put("translationX", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3341r)) {
                hashMap.put("translationY", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3342s)) {
                hashMap.put("translationZ", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3337n)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3338o)) {
                hashMap.put("scaleX", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3338o)) {
                hashMap.put("scaleY", Integer.valueOf(this.f3331h));
            }
            if (!Float.isNaN(this.f3343t)) {
                hashMap.put("progress", Integer.valueOf(this.f3331h));
            }
            if (this.f3274e.size() > 0) {
                for (String str : this.f3274e.keySet()) {
                    hashMap.put("CUSTOM," + str, Integer.valueOf(this.f3331h));
                }
            }
        }
    }
}
