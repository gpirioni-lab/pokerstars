package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.i;
import java.util.HashMap;
import n1.c;

public class h extends i {

    /* renamed from: h  reason: collision with root package name */
    String f3316h = null;

    /* renamed from: i  reason: collision with root package name */
    int f3317i = d.f3269f;

    /* renamed from: j  reason: collision with root package name */
    int f3318j = 0;

    /* renamed from: k  reason: collision with root package name */
    float f3319k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    float f3320l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    float f3321m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    float f3322n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    float f3323o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    float f3324p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    int f3325q = 0;

    /* renamed from: r  reason: collision with root package name */
    private float f3326r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    private float f3327s = Float.NaN;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static SparseIntArray f3328a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3328a = sparseIntArray;
            sparseIntArray.append(i.f4005m6, 1);
            f3328a.append(i.f3981k6, 2);
            f3328a.append(i.f4089t6, 3);
            f3328a.append(i.f3957i6, 4);
            f3328a.append(i.f3969j6, 5);
            f3328a.append(i.f4053q6, 6);
            f3328a.append(i.f4065r6, 7);
            f3328a.append(i.f3993l6, 9);
            f3328a.append(i.f4077s6, 8);
            f3328a.append(i.f4041p6, 11);
            f3328a.append(i.f4029o6, 12);
            f3328a.append(i.f4017n6, 10);
        }

        /* access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f3328a.get(index)) {
                    case 1:
                        if (!p.O0) {
                            if (typedArray.peekValue(index).type != 3) {
                                hVar.f3271b = typedArray.getResourceId(index, hVar.f3271b);
                                break;
                            } else {
                                hVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, hVar.f3271b);
                            hVar.f3271b = resourceId;
                            if (resourceId != -1) {
                                break;
                            } else {
                                hVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        }
                    case 2:
                        hVar.f3270a = typedArray.getInt(index, hVar.f3270a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type != 3) {
                            hVar.f3316h = c.f12547c[typedArray.getInteger(index, 0)];
                            break;
                        } else {
                            hVar.f3316h = typedArray.getString(index);
                            break;
                        }
                    case 4:
                        hVar.f3329g = typedArray.getInteger(index, hVar.f3329g);
                        break;
                    case 5:
                        hVar.f3318j = typedArray.getInt(index, hVar.f3318j);
                        break;
                    case 6:
                        hVar.f3321m = typedArray.getFloat(index, hVar.f3321m);
                        break;
                    case 7:
                        hVar.f3322n = typedArray.getFloat(index, hVar.f3322n);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, hVar.f3320l);
                        hVar.f3319k = f10;
                        hVar.f3320l = f10;
                        break;
                    case 9:
                        hVar.f3325q = typedArray.getInt(index, hVar.f3325q);
                        break;
                    case 10:
                        hVar.f3317i = typedArray.getInt(index, hVar.f3317i);
                        break;
                    case 11:
                        hVar.f3319k = typedArray.getFloat(index, hVar.f3319k);
                        break;
                    case 12:
                        hVar.f3320l = typedArray.getFloat(index, hVar.f3320l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3328a.get(index));
                        break;
                }
            }
            if (hVar.f3270a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public h() {
        this.f3273d = 2;
    }

    public void a(HashMap<String, r1.c> hashMap) {
    }

    /* renamed from: b */
    public d clone() {
        return new h().c(this);
    }

    public d c(d dVar) {
        super.c(dVar);
        h hVar = (h) dVar;
        this.f3316h = hVar.f3316h;
        this.f3317i = hVar.f3317i;
        this.f3318j = hVar.f3318j;
        this.f3319k = hVar.f3319k;
        this.f3320l = Float.NaN;
        this.f3321m = hVar.f3321m;
        this.f3322n = hVar.f3322n;
        this.f3323o = hVar.f3323o;
        this.f3324p = hVar.f3324p;
        this.f3326r = hVar.f3326r;
        this.f3327s = hVar.f3327s;
        return this;
    }

    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, i.f3945h6));
    }
}
