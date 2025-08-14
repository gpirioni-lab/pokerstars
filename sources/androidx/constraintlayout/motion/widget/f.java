package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.i;
import java.util.HashMap;
import java.util.HashSet;
import n1.j;
import r1.b;
import r1.c;

public class f extends d {
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f3293g = null;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f3294h = 0;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f3295i = -1;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f3296j = null;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public float f3297k = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public float f3298l = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public float f3299m = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public float f3300n = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f3301o = -1;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public float f3302p = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public float f3303q = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public float f3304r = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public float f3305s = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public float f3306t = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public float f3307u = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public float f3308v = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public float f3309w = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public float f3310x = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public float f3311y = Float.NaN;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public float f3312z = Float.NaN;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static SparseIntArray f3313a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3313a = sparseIntArray;
            sparseIntArray.append(i.W5, 1);
            f3313a.append(i.U5, 2);
            f3313a.append(i.X5, 3);
            f3313a.append(i.T5, 4);
            f3313a.append(i.f3885c6, 5);
            f3313a.append(i.f3861a6, 6);
            f3313a.append(i.Z5, 7);
            f3313a.append(i.f3897d6, 8);
            f3313a.append(i.J5, 9);
            f3313a.append(i.S5, 10);
            f3313a.append(i.O5, 11);
            f3313a.append(i.P5, 12);
            f3313a.append(i.Q5, 13);
            f3313a.append(i.Y5, 14);
            f3313a.append(i.M5, 15);
            f3313a.append(i.N5, 16);
            f3313a.append(i.K5, 17);
            f3313a.append(i.L5, 18);
            f3313a.append(i.R5, 19);
            f3313a.append(i.V5, 20);
            f3313a.append(i.f3873b6, 21);
        }

        /* access modifiers changed from: private */
        public static void b(f fVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f3313a.get(index)) {
                    case 1:
                        if (!p.O0) {
                            if (typedArray.peekValue(index).type != 3) {
                                fVar.f3271b = typedArray.getResourceId(index, fVar.f3271b);
                                break;
                            } else {
                                fVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, fVar.f3271b);
                            fVar.f3271b = resourceId;
                            if (resourceId != -1) {
                                break;
                            } else {
                                fVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        }
                    case 2:
                        fVar.f3270a = typedArray.getInt(index, fVar.f3270a);
                        break;
                    case 3:
                        String unused = fVar.f3293g = typedArray.getString(index);
                        break;
                    case 4:
                        int unused2 = fVar.f3294h = typedArray.getInteger(index, fVar.f3294h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type != 3) {
                            int unused3 = fVar.f3295i = typedArray.getInt(index, fVar.f3295i);
                            break;
                        } else {
                            String unused4 = fVar.f3296j = typedArray.getString(index);
                            int unused5 = fVar.f3295i = 7;
                            break;
                        }
                    case 6:
                        float unused6 = fVar.f3297k = typedArray.getFloat(index, fVar.f3297k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type != 5) {
                            float unused7 = fVar.f3298l = typedArray.getFloat(index, fVar.f3298l);
                            break;
                        } else {
                            float unused8 = fVar.f3298l = typedArray.getDimension(index, fVar.f3298l);
                            break;
                        }
                    case 8:
                        int unused9 = fVar.f3301o = typedArray.getInt(index, fVar.f3301o);
                        break;
                    case 9:
                        float unused10 = fVar.f3302p = typedArray.getFloat(index, fVar.f3302p);
                        break;
                    case 10:
                        float unused11 = fVar.f3303q = typedArray.getDimension(index, fVar.f3303q);
                        break;
                    case 11:
                        float unused12 = fVar.f3304r = typedArray.getFloat(index, fVar.f3304r);
                        break;
                    case 12:
                        float unused13 = fVar.f3306t = typedArray.getFloat(index, fVar.f3306t);
                        break;
                    case 13:
                        float unused14 = fVar.f3307u = typedArray.getFloat(index, fVar.f3307u);
                        break;
                    case 14:
                        float unused15 = fVar.f3305s = typedArray.getFloat(index, fVar.f3305s);
                        break;
                    case 15:
                        float unused16 = fVar.f3308v = typedArray.getFloat(index, fVar.f3308v);
                        break;
                    case 16:
                        float unused17 = fVar.f3309w = typedArray.getFloat(index, fVar.f3309w);
                        break;
                    case 17:
                        float unused18 = fVar.f3310x = typedArray.getDimension(index, fVar.f3310x);
                        break;
                    case 18:
                        float unused19 = fVar.f3311y = typedArray.getDimension(index, fVar.f3311y);
                        break;
                    case 19:
                        float unused20 = fVar.f3312z = typedArray.getDimension(index, fVar.f3312z);
                        break;
                    case 20:
                        float unused21 = fVar.f3300n = typedArray.getFloat(index, fVar.f3300n);
                        break;
                    case 21:
                        float unused22 = fVar.f3299m = typedArray.getFloat(index, fVar.f3299m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3313a.get(index));
                        break;
                }
            }
        }
    }

    public f() {
        this.f3273d = 4;
        this.f3274e = new HashMap<>();
    }

    public void T(HashMap<String, b> hashMap) {
        b bVar;
        b bVar2;
        HashMap<String, b> hashMap2 = hashMap;
        for (String next : hashMap.keySet()) {
            if (next.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = this.f3274e.get(next.substring(7));
                if (!(aVar == null || aVar.d() != a.b.FLOAT_TYPE || (bVar2 = hashMap2.get(next)) == null)) {
                    bVar2.d(this.f3270a, this.f3295i, this.f3296j, this.f3301o, this.f3297k, this.f3298l, this.f3299m, aVar.e(), aVar);
                }
            } else {
                float U = U(next);
                if (!Float.isNaN(U) && (bVar = hashMap2.get(next)) != null) {
                    bVar.c(this.f3270a, this.f3295i, this.f3296j, this.f3301o, this.f3297k, this.f3298l, this.f3299m, U);
                }
            }
        }
    }

    public float U(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c10 = 8;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 9;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 10;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 11;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c10 = 13;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return this.f3306t;
            case 1:
                return this.f3307u;
            case 2:
                return this.f3310x;
            case 3:
                return this.f3311y;
            case 4:
                return this.f3312z;
            case 5:
                return this.f3300n;
            case 6:
                return this.f3308v;
            case 7:
                return this.f3309w;
            case 8:
                return this.f3304r;
            case 9:
                return this.f3303q;
            case 10:
                return this.f3305s;
            case 11:
                return this.f3302p;
            case 12:
                return this.f3298l;
            case 13:
                return this.f3299m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    public void a(HashMap<String, c> hashMap) {
        a.f("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String next : hashMap.keySet()) {
            j jVar = hashMap.get(next);
            if (jVar != null) {
                next.hashCode();
                char c10 = 65535;
                switch (next.hashCode()) {
                    case -1249320806:
                        if (next.equals("rotationX")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -1249320805:
                        if (next.equals("rotationY")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -1225497657:
                        if (next.equals("translationX")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case -1225497656:
                        if (next.equals("translationY")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case -1225497655:
                        if (next.equals("translationZ")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case -1001078227:
                        if (next.equals("progress")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case -908189618:
                        if (next.equals("scaleX")) {
                            c10 = 6;
                            break;
                        }
                        break;
                    case -908189617:
                        if (next.equals("scaleY")) {
                            c10 = 7;
                            break;
                        }
                        break;
                    case -40300674:
                        if (next.equals("rotation")) {
                            c10 = 8;
                            break;
                        }
                        break;
                    case -4379043:
                        if (next.equals("elevation")) {
                            c10 = 9;
                            break;
                        }
                        break;
                    case 37232917:
                        if (next.equals("transitionPathRotate")) {
                            c10 = 10;
                            break;
                        }
                        break;
                    case 92909918:
                        if (next.equals("alpha")) {
                            c10 = 11;
                            break;
                        }
                        break;
                    case 156108012:
                        if (next.equals("waveOffset")) {
                            c10 = 12;
                            break;
                        }
                        break;
                    case 1530034690:
                        if (next.equals("wavePhase")) {
                            c10 = 13;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        jVar.b(this.f3270a, this.f3306t);
                        break;
                    case 1:
                        jVar.b(this.f3270a, this.f3307u);
                        break;
                    case 2:
                        jVar.b(this.f3270a, this.f3310x);
                        break;
                    case 3:
                        jVar.b(this.f3270a, this.f3311y);
                        break;
                    case 4:
                        jVar.b(this.f3270a, this.f3312z);
                        break;
                    case 5:
                        jVar.b(this.f3270a, this.f3300n);
                        break;
                    case 6:
                        jVar.b(this.f3270a, this.f3308v);
                        break;
                    case 7:
                        jVar.b(this.f3270a, this.f3309w);
                        break;
                    case 8:
                        jVar.b(this.f3270a, this.f3304r);
                        break;
                    case 9:
                        jVar.b(this.f3270a, this.f3303q);
                        break;
                    case 10:
                        jVar.b(this.f3270a, this.f3305s);
                        break;
                    case 11:
                        jVar.b(this.f3270a, this.f3302p);
                        break;
                    case 12:
                        jVar.b(this.f3270a, this.f3298l);
                        break;
                    case 13:
                        jVar.b(this.f3270a, this.f3299m);
                        break;
                    default:
                        if (next.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + next);
                            break;
                        }
                }
            }
        }
    }

    /* renamed from: b */
    public d clone() {
        return new f().c(this);
    }

    public d c(d dVar) {
        super.c(dVar);
        f fVar = (f) dVar;
        this.f3293g = fVar.f3293g;
        this.f3294h = fVar.f3294h;
        this.f3295i = fVar.f3295i;
        this.f3296j = fVar.f3296j;
        this.f3297k = fVar.f3297k;
        this.f3298l = fVar.f3298l;
        this.f3299m = fVar.f3299m;
        this.f3300n = fVar.f3300n;
        this.f3301o = fVar.f3301o;
        this.f3302p = fVar.f3302p;
        this.f3303q = fVar.f3303q;
        this.f3304r = fVar.f3304r;
        this.f3305s = fVar.f3305s;
        this.f3306t = fVar.f3306t;
        this.f3307u = fVar.f3307u;
        this.f3308v = fVar.f3308v;
        this.f3309w = fVar.f3309w;
        this.f3310x = fVar.f3310x;
        this.f3311y = fVar.f3311y;
        this.f3312z = fVar.f3312z;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f3302p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3303q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3304r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3306t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3307u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3308v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3309w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3305s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3310x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3311y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3312z)) {
            hashSet.add("translationZ");
        }
        if (this.f3274e.size() > 0) {
            for (String str : this.f3274e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, i.I5));
    }
}
