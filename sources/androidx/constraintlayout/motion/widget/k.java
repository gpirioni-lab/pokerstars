package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.i;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import r1.c;

public class k extends d {
    HashMap<String, Method> A;

    /* renamed from: g  reason: collision with root package name */
    private int f3349g = -1;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f3350h = null;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f3351i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f3352j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f3353k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f3354l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public int f3355m;

    /* renamed from: n  reason: collision with root package name */
    private View f3356n;

    /* renamed from: o  reason: collision with root package name */
    float f3357o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f3358p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f3359q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f3360r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public float f3361s;

    /* renamed from: t  reason: collision with root package name */
    private float f3362t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f3363u;

    /* renamed from: v  reason: collision with root package name */
    int f3364v;

    /* renamed from: w  reason: collision with root package name */
    int f3365w;

    /* renamed from: x  reason: collision with root package name */
    int f3366x;

    /* renamed from: y  reason: collision with root package name */
    RectF f3367y;

    /* renamed from: z  reason: collision with root package name */
    RectF f3368z;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static SparseIntArray f3369a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3369a = sparseIntArray;
            sparseIntArray.append(i.P6, 8);
            f3369a.append(i.T6, 4);
            f3369a.append(i.U6, 1);
            f3369a.append(i.V6, 2);
            f3369a.append(i.Q6, 7);
            f3369a.append(i.W6, 6);
            f3369a.append(i.Y6, 5);
            f3369a.append(i.S6, 9);
            f3369a.append(i.R6, 10);
            f3369a.append(i.X6, 11);
            f3369a.append(i.Z6, 12);
            f3369a.append(i.f3862a7, 13);
            f3369a.append(i.f3874b7, 14);
        }

        public static void a(k kVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f3369a.get(index)) {
                    case 1:
                        String unused = kVar.f3352j = typedArray.getString(index);
                        break;
                    case 2:
                        String unused2 = kVar.f3353k = typedArray.getString(index);
                        break;
                    case 4:
                        String unused3 = kVar.f3350h = typedArray.getString(index);
                        break;
                    case 5:
                        kVar.f3357o = typedArray.getFloat(index, kVar.f3357o);
                        break;
                    case 6:
                        int unused4 = kVar.f3354l = typedArray.getResourceId(index, kVar.f3354l);
                        break;
                    case 7:
                        if (!p.O0) {
                            if (typedArray.peekValue(index).type != 3) {
                                kVar.f3271b = typedArray.getResourceId(index, kVar.f3271b);
                                break;
                            } else {
                                kVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, kVar.f3271b);
                            kVar.f3271b = resourceId;
                            if (resourceId != -1) {
                                break;
                            } else {
                                kVar.f3272c = typedArray.getString(index);
                                break;
                            }
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, kVar.f3270a);
                        kVar.f3270a = integer;
                        float unused5 = kVar.f3361s = (((float) integer) + 0.5f) / 100.0f;
                        break;
                    case 9:
                        int unused6 = kVar.f3355m = typedArray.getResourceId(index, kVar.f3355m);
                        break;
                    case 10:
                        boolean unused7 = kVar.f3363u = typedArray.getBoolean(index, kVar.f3363u);
                        break;
                    case 11:
                        int unused8 = kVar.f3351i = typedArray.getResourceId(index, kVar.f3351i);
                        break;
                    case 12:
                        kVar.f3366x = typedArray.getResourceId(index, kVar.f3366x);
                        break;
                    case 13:
                        kVar.f3364v = typedArray.getResourceId(index, kVar.f3364v);
                        break;
                    case 14:
                        kVar.f3365w = typedArray.getResourceId(index, kVar.f3365w);
                        break;
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f3369a.get(index));
                        break;
                }
            }
        }
    }

    public k() {
        int i10 = d.f3269f;
        this.f3351i = i10;
        this.f3352j = null;
        this.f3353k = null;
        this.f3354l = i10;
        this.f3355m = i10;
        this.f3356n = null;
        this.f3357o = 0.1f;
        this.f3358p = true;
        this.f3359q = true;
        this.f3360r = true;
        this.f3361s = Float.NaN;
        this.f3363u = false;
        this.f3364v = i10;
        this.f3365w = i10;
        this.f3366x = i10;
        this.f3367y = new RectF();
        this.f3368z = new RectF();
        this.A = new HashMap<>();
        this.f3273d = 5;
        this.f3274e = new HashMap<>();
    }

    private void u(String str, View view) {
        Method method;
        if (str != null) {
            if (str.startsWith(".")) {
                v(str, view);
                return;
            }
            if (this.A.containsKey(str)) {
                method = this.A.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, new Class[0]);
                    this.A.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.A.put(str, (Object) null);
                    Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + a.c(view));
                    return;
                }
            }
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception unused2) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f3350h + "\"on class " + view.getClass().getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + a.c(view));
            }
        }
    }

    private void v(String str, View view) {
        boolean z10;
        androidx.constraintlayout.widget.a aVar;
        if (str.length() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String next : this.f3274e.keySet()) {
            String lowerCase = next.toLowerCase(Locale.ROOT);
            if ((z10 || lowerCase.matches(str)) && (aVar = this.f3274e.get(next)) != null) {
                aVar.a(view);
            }
        }
    }

    private void w(RectF rectF, View view, boolean z10) {
        rectF.top = (float) view.getTop();
        rectF.bottom = (float) view.getBottom();
        rectF.left = (float) view.getLeft();
        rectF.right = (float) view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    public void a(HashMap<String, c> hashMap) {
    }

    /* renamed from: b */
    public d clone() {
        return new k().c(this);
    }

    public d c(d dVar) {
        super.c(dVar);
        k kVar = (k) dVar;
        this.f3349g = kVar.f3349g;
        this.f3350h = kVar.f3350h;
        this.f3351i = kVar.f3351i;
        this.f3352j = kVar.f3352j;
        this.f3353k = kVar.f3353k;
        this.f3354l = kVar.f3354l;
        this.f3355m = kVar.f3355m;
        this.f3356n = kVar.f3356n;
        this.f3357o = kVar.f3357o;
        this.f3358p = kVar.f3358p;
        this.f3359q = kVar.f3359q;
        this.f3360r = kVar.f3360r;
        this.f3361s = kVar.f3361s;
        this.f3362t = kVar.f3362t;
        this.f3363u = kVar.f3363u;
        this.f3367y = kVar.f3367y;
        this.f3368z = kVar.f3368z;
        this.A = kVar.A;
        return this;
    }

    public void d(HashSet<String> hashSet) {
    }

    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, i.O6), context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void t(float r10, android.view.View r11) {
        /*
            r9 = this;
            int r0 = r9.f3355m
            int r1 = androidx.constraintlayout.motion.widget.d.f3269f
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L_0x0062
            android.view.View r0 = r9.f3356n
            if (r0 != 0) goto L_0x001a
            android.view.ViewParent r0 = r11.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r9.f3355m
            android.view.View r0 = r0.findViewById(r1)
            r9.f3356n = r0
        L_0x001a:
            android.graphics.RectF r0 = r9.f3367y
            android.view.View r1 = r9.f3356n
            boolean r4 = r9.f3363u
            r9.w(r0, r1, r4)
            android.graphics.RectF r0 = r9.f3368z
            boolean r1 = r9.f3363u
            r9.w(r0, r11, r1)
            android.graphics.RectF r0 = r9.f3367y
            android.graphics.RectF r1 = r9.f3368z
            boolean r0 = r0.intersect(r1)
            if (r0 == 0) goto L_0x004c
            boolean r0 = r9.f3358p
            if (r0 == 0) goto L_0x003c
            r9.f3358p = r2
            r0 = 1
            goto L_0x003d
        L_0x003c:
            r0 = 0
        L_0x003d:
            boolean r1 = r9.f3360r
            if (r1 == 0) goto L_0x0045
            r9.f3360r = r2
            r1 = 1
            goto L_0x0046
        L_0x0045:
            r1 = 0
        L_0x0046:
            r9.f3359q = r3
            r4 = r1
            r1 = 0
            goto L_0x00e3
        L_0x004c:
            boolean r0 = r9.f3358p
            if (r0 != 0) goto L_0x0054
            r9.f3358p = r3
            r0 = 1
            goto L_0x0055
        L_0x0054:
            r0 = 0
        L_0x0055:
            boolean r1 = r9.f3359q
            if (r1 == 0) goto L_0x005d
            r9.f3359q = r2
            r1 = 1
            goto L_0x005e
        L_0x005d:
            r1 = 0
        L_0x005e:
            r9.f3360r = r3
            goto L_0x00e2
        L_0x0062:
            boolean r0 = r9.f3358p
            r1 = 0
            if (r0 == 0) goto L_0x0078
            float r0 = r9.f3361s
            float r4 = r10 - r0
            float r5 = r9.f3362t
            float r5 = r5 - r0
            float r4 = r4 * r5
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0088
            r9.f3358p = r2
            r0 = 1
            goto L_0x0089
        L_0x0078:
            float r0 = r9.f3361s
            float r0 = r10 - r0
            float r0 = java.lang.Math.abs(r0)
            float r4 = r9.f3357o
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0088
            r9.f3358p = r3
        L_0x0088:
            r0 = 0
        L_0x0089:
            boolean r4 = r9.f3359q
            if (r4 == 0) goto L_0x00a2
            float r4 = r9.f3361s
            float r5 = r10 - r4
            float r6 = r9.f3362t
            float r6 = r6 - r4
            float r6 = r6 * r5
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x00b2
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x00b2
            r9.f3359q = r2
            r4 = 1
            goto L_0x00b3
        L_0x00a2:
            float r4 = r9.f3361s
            float r4 = r10 - r4
            float r4 = java.lang.Math.abs(r4)
            float r5 = r9.f3357o
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b2
            r9.f3359q = r3
        L_0x00b2:
            r4 = 0
        L_0x00b3:
            boolean r5 = r9.f3360r
            if (r5 == 0) goto L_0x00d1
            float r5 = r9.f3361s
            float r6 = r10 - r5
            float r7 = r9.f3362t
            float r7 = r7 - r5
            float r7 = r7 * r6
            int r5 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x00cc
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00cc
            r9.f3360r = r2
            r1 = 1
            goto L_0x00cd
        L_0x00cc:
            r1 = 0
        L_0x00cd:
            r8 = r4
            r4 = r1
            r1 = r8
            goto L_0x00e3
        L_0x00d1:
            float r1 = r9.f3361s
            float r1 = r10 - r1
            float r1 = java.lang.Math.abs(r1)
            float r5 = r9.f3357o
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x00e1
            r9.f3360r = r3
        L_0x00e1:
            r1 = r4
        L_0x00e2:
            r4 = 0
        L_0x00e3:
            r9.f3362t = r10
            if (r1 != 0) goto L_0x00eb
            if (r0 != 0) goto L_0x00eb
            if (r4 == 0) goto L_0x00f6
        L_0x00eb:
            android.view.ViewParent r5 = r11.getParent()
            androidx.constraintlayout.motion.widget.p r5 = (androidx.constraintlayout.motion.widget.p) r5
            int r6 = r9.f3354l
            r5.n(r6, r4, r10)
        L_0x00f6:
            int r10 = r9.f3351i
            int r5 = androidx.constraintlayout.motion.widget.d.f3269f
            if (r10 != r5) goto L_0x00fe
            r10 = r11
            goto L_0x010a
        L_0x00fe:
            android.view.ViewParent r10 = r11.getParent()
            androidx.constraintlayout.motion.widget.p r10 = (androidx.constraintlayout.motion.widget.p) r10
            int r5 = r9.f3351i
            android.view.View r10 = r10.findViewById(r5)
        L_0x010a:
            if (r1 == 0) goto L_0x0128
            java.lang.String r1 = r9.f3352j
            if (r1 == 0) goto L_0x0113
            r9.u(r1, r10)
        L_0x0113:
            int r1 = r9.f3364v
            int r5 = androidx.constraintlayout.motion.widget.d.f3269f
            if (r1 == r5) goto L_0x0128
            android.view.ViewParent r1 = r11.getParent()
            androidx.constraintlayout.motion.widget.p r1 = (androidx.constraintlayout.motion.widget.p) r1
            int r5 = r9.f3364v
            android.view.View[] r6 = new android.view.View[r3]
            r6[r2] = r10
            r1.J(r5, r6)
        L_0x0128:
            if (r4 == 0) goto L_0x0146
            java.lang.String r1 = r9.f3353k
            if (r1 == 0) goto L_0x0131
            r9.u(r1, r10)
        L_0x0131:
            int r1 = r9.f3365w
            int r4 = androidx.constraintlayout.motion.widget.d.f3269f
            if (r1 == r4) goto L_0x0146
            android.view.ViewParent r1 = r11.getParent()
            androidx.constraintlayout.motion.widget.p r1 = (androidx.constraintlayout.motion.widget.p) r1
            int r4 = r9.f3365w
            android.view.View[] r5 = new android.view.View[r3]
            r5[r2] = r10
            r1.J(r4, r5)
        L_0x0146:
            if (r0 == 0) goto L_0x0164
            java.lang.String r0 = r9.f3350h
            if (r0 == 0) goto L_0x014f
            r9.u(r0, r10)
        L_0x014f:
            int r0 = r9.f3366x
            int r1 = androidx.constraintlayout.motion.widget.d.f3269f
            if (r0 == r1) goto L_0x0164
            android.view.ViewParent r11 = r11.getParent()
            androidx.constraintlayout.motion.widget.p r11 = (androidx.constraintlayout.motion.widget.p) r11
            int r0 = r9.f3366x
            android.view.View[] r1 = new android.view.View[r3]
            r1[r2] = r10
            r11.J(r0, r1)
        L_0x0164:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.k.t(float, android.view.View):void");
    }
}
