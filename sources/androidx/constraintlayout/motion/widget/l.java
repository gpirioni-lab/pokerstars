package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import r1.c;

class l implements Comparable<l> {
    static String[] C = {"position", "x", "y", "width", "height", "pathRotate"};
    double[] A = new double[18];
    double[] B = new double[18];

    /* renamed from: a  reason: collision with root package name */
    private float f3370a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    int f3371b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f3372c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3373d = false;

    /* renamed from: e  reason: collision with root package name */
    private float f3374e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f3375f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    private float f3376g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f3377h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f3378i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private float f3379j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f3380k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    private float f3381l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    private float f3382m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    private float f3383n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    private float f3384o = 0.0f;

    /* renamed from: p  reason: collision with root package name */
    private int f3385p = 0;

    /* renamed from: q  reason: collision with root package name */
    private float f3386q;

    /* renamed from: r  reason: collision with root package name */
    private float f3387r;

    /* renamed from: s  reason: collision with root package name */
    private float f3388s;

    /* renamed from: t  reason: collision with root package name */
    private float f3389t;

    /* renamed from: u  reason: collision with root package name */
    private float f3390u;

    /* renamed from: v  reason: collision with root package name */
    private float f3391v = Float.NaN;

    /* renamed from: w  reason: collision with root package name */
    private float f3392w = Float.NaN;

    /* renamed from: x  reason: collision with root package name */
    private int f3393x = -1;

    /* renamed from: y  reason: collision with root package name */
    LinkedHashMap<String, a> f3394y = new LinkedHashMap<>();

    /* renamed from: z  reason: collision with root package name */
    int f3395z = 0;

    private boolean g(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            if (Float.isNaN(f10) != Float.isNaN(f11)) {
                return true;
            }
            return false;
        } else if (Math.abs(f10 - f11) > 1.0E-6f) {
            return true;
        } else {
            return false;
        }
    }

    public void a(HashMap<String, c> hashMap, int i10) {
        for (String next : hashMap.keySet()) {
            c cVar = hashMap.get(next);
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
                case -760884510:
                    if (next.equals("transformPivotX")) {
                        c10 = 8;
                        break;
                    }
                    break;
                case -760884509:
                    if (next.equals("transformPivotY")) {
                        c10 = 9;
                        break;
                    }
                    break;
                case -40300674:
                    if (next.equals("rotation")) {
                        c10 = 10;
                        break;
                    }
                    break;
                case -4379043:
                    if (next.equals("elevation")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (next.equals("transitionPathRotate")) {
                        c10 = 12;
                        break;
                    }
                    break;
                case 92909918:
                    if (next.equals("alpha")) {
                        c10 = 13;
                        break;
                    }
                    break;
            }
            float f10 = 1.0f;
            float f11 = 0.0f;
            switch (c10) {
                case 0:
                    if (!Float.isNaN(this.f3376g)) {
                        f11 = this.f3376g;
                    }
                    cVar.b(i10, f11);
                    break;
                case 1:
                    if (!Float.isNaN(this.f3377h)) {
                        f11 = this.f3377h;
                    }
                    cVar.b(i10, f11);
                    break;
                case 2:
                    if (!Float.isNaN(this.f3382m)) {
                        f11 = this.f3382m;
                    }
                    cVar.b(i10, f11);
                    break;
                case 3:
                    if (!Float.isNaN(this.f3383n)) {
                        f11 = this.f3383n;
                    }
                    cVar.b(i10, f11);
                    break;
                case 4:
                    if (!Float.isNaN(this.f3384o)) {
                        f11 = this.f3384o;
                    }
                    cVar.b(i10, f11);
                    break;
                case 5:
                    if (!Float.isNaN(this.f3392w)) {
                        f11 = this.f3392w;
                    }
                    cVar.b(i10, f11);
                    break;
                case 6:
                    if (!Float.isNaN(this.f3378i)) {
                        f10 = this.f3378i;
                    }
                    cVar.b(i10, f10);
                    break;
                case 7:
                    if (!Float.isNaN(this.f3379j)) {
                        f10 = this.f3379j;
                    }
                    cVar.b(i10, f10);
                    break;
                case 8:
                    if (!Float.isNaN(this.f3380k)) {
                        f11 = this.f3380k;
                    }
                    cVar.b(i10, f11);
                    break;
                case 9:
                    if (!Float.isNaN(this.f3381l)) {
                        f11 = this.f3381l;
                    }
                    cVar.b(i10, f11);
                    break;
                case 10:
                    if (!Float.isNaN(this.f3375f)) {
                        f11 = this.f3375f;
                    }
                    cVar.b(i10, f11);
                    break;
                case 11:
                    if (!Float.isNaN(this.f3374e)) {
                        f11 = this.f3374e;
                    }
                    cVar.b(i10, f11);
                    break;
                case 12:
                    if (!Float.isNaN(this.f3391v)) {
                        f11 = this.f3391v;
                    }
                    cVar.b(i10, f11);
                    break;
                case 13:
                    if (!Float.isNaN(this.f3370a)) {
                        f10 = this.f3370a;
                    }
                    cVar.b(i10, f10);
                    break;
                default:
                    if (!next.startsWith("CUSTOM")) {
                        Log.e("MotionPaths", "UNKNOWN spline " + next);
                        break;
                    } else {
                        String str = next.split(",")[1];
                        if (!this.f3394y.containsKey(str)) {
                            break;
                        } else {
                            a aVar = this.f3394y.get(str);
                            if (!(cVar instanceof c.b)) {
                                Log.e("MotionPaths", next + " ViewSpline not a CustomSet frame = " + i10 + ", value" + aVar.e() + cVar);
                                break;
                            } else {
                                ((c.b) cVar).h(i10, aVar);
                                break;
                            }
                        }
                    }
            }
        }
    }

    public void c(View view) {
        float f10;
        this.f3372c = view.getVisibility();
        if (view.getVisibility() != 0) {
            f10 = 0.0f;
        } else {
            f10 = view.getAlpha();
        }
        this.f3370a = f10;
        this.f3373d = false;
        this.f3374e = view.getElevation();
        this.f3375f = view.getRotation();
        this.f3376g = view.getRotationX();
        this.f3377h = view.getRotationY();
        this.f3378i = view.getScaleX();
        this.f3379j = view.getScaleY();
        this.f3380k = view.getPivotX();
        this.f3381l = view.getPivotY();
        this.f3382m = view.getTranslationX();
        this.f3383n = view.getTranslationY();
        this.f3384o = view.getTranslationZ();
    }

    /* renamed from: d */
    public int compareTo(l lVar) {
        return Float.compare(this.f3386q, lVar.f3386q);
    }

    /* access modifiers changed from: package-private */
    public void l(l lVar, HashSet<String> hashSet) {
        if (g(this.f3370a, lVar.f3370a)) {
            hashSet.add("alpha");
        }
        if (g(this.f3374e, lVar.f3374e)) {
            hashSet.add("elevation");
        }
        int i10 = this.f3372c;
        int i11 = lVar.f3372c;
        if (i10 != i11 && this.f3371b == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (g(this.f3375f, lVar.f3375f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3391v) || !Float.isNaN(lVar.f3391v)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3392w) || !Float.isNaN(lVar.f3392w)) {
            hashSet.add("progress");
        }
        if (g(this.f3376g, lVar.f3376g)) {
            hashSet.add("rotationX");
        }
        if (g(this.f3377h, lVar.f3377h)) {
            hashSet.add("rotationY");
        }
        if (g(this.f3380k, lVar.f3380k)) {
            hashSet.add("transformPivotX");
        }
        if (g(this.f3381l, lVar.f3381l)) {
            hashSet.add("transformPivotY");
        }
        if (g(this.f3378i, lVar.f3378i)) {
            hashSet.add("scaleX");
        }
        if (g(this.f3379j, lVar.f3379j)) {
            hashSet.add("scaleY");
        }
        if (g(this.f3382m, lVar.f3382m)) {
            hashSet.add("translationX");
        }
        if (g(this.f3383n, lVar.f3383n)) {
            hashSet.add("translationY");
        }
        if (g(this.f3384o, lVar.f3384o)) {
            hashSet.add("translationZ");
        }
    }

    /* access modifiers changed from: package-private */
    public void m(float f10, float f11, float f12, float f13) {
        this.f3387r = f10;
        this.f3388s = f11;
        this.f3389t = f12;
        this.f3390u = f13;
    }

    public void n(View view) {
        m(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        c(view);
    }
}
