package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.n0;
import androidx.dynamicanimation.animation.a;
import androidx.dynamicanimation.animation.b;
import java.util.ArrayList;

public abstract class b<T extends b<T>> implements a.b {

    /* renamed from: m  reason: collision with root package name */
    public static final r f5278m = new f("translationX");

    /* renamed from: n  reason: collision with root package name */
    public static final r f5279n = new g("translationY");

    /* renamed from: o  reason: collision with root package name */
    public static final r f5280o = new h("translationZ");

    /* renamed from: p  reason: collision with root package name */
    public static final r f5281p = new i("scaleX");

    /* renamed from: q  reason: collision with root package name */
    public static final r f5282q = new j("scaleY");

    /* renamed from: r  reason: collision with root package name */
    public static final r f5283r = new k("rotation");

    /* renamed from: s  reason: collision with root package name */
    public static final r f5284s = new l("rotationX");

    /* renamed from: t  reason: collision with root package name */
    public static final r f5285t = new m("rotationY");

    /* renamed from: u  reason: collision with root package name */
    public static final r f5286u = new n("x");

    /* renamed from: v  reason: collision with root package name */
    public static final r f5287v = new a("y");

    /* renamed from: w  reason: collision with root package name */
    public static final r f5288w = new C0068b("z");

    /* renamed from: x  reason: collision with root package name */
    public static final r f5289x = new c("alpha");

    /* renamed from: y  reason: collision with root package name */
    public static final r f5290y = new d("scrollX");

    /* renamed from: z  reason: collision with root package name */
    public static final r f5291z = new e("scrollY");

    /* renamed from: a  reason: collision with root package name */
    float f5292a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    float f5293b = Float.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    boolean f5294c = false;

    /* renamed from: d  reason: collision with root package name */
    final Object f5295d;

    /* renamed from: e  reason: collision with root package name */
    final c f5296e;

    /* renamed from: f  reason: collision with root package name */
    boolean f5297f = false;

    /* renamed from: g  reason: collision with root package name */
    float f5298g = Float.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    float f5299h = (-Float.MAX_VALUE);

    /* renamed from: i  reason: collision with root package name */
    private long f5300i = 0;

    /* renamed from: j  reason: collision with root package name */
    private float f5301j;

    /* renamed from: k  reason: collision with root package name */
    private final ArrayList<p> f5302k = new ArrayList<>();

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<q> f5303l = new ArrayList<>();

    static class a extends r {
        a(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getY();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setY(f10);
        }
    }

    /* renamed from: androidx.dynamicanimation.animation.b$b  reason: collision with other inner class name */
    static class C0068b extends r {
        C0068b(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return n0.S(view);
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            n0.T0(view, f10);
        }
    }

    static class c extends r {
        c(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getAlpha();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    static class d extends r {
        d(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return (float) view.getScrollX();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    static class e extends r {
        e(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return (float) view.getScrollY();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    static class f extends r {
        f(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getTranslationX();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    static class g extends r {
        g(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getTranslationY();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    static class h extends r {
        h(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return n0.P(view);
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            n0.Q0(view, f10);
        }
    }

    static class i extends r {
        i(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getScaleX();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    static class j extends r {
        j(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getScaleY();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    static class k extends r {
        k(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getRotation();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setRotation(f10);
        }
    }

    static class l extends r {
        l(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getRotationX();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    static class m extends r {
        m(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getRotationY();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    static class n extends r {
        n(String str) {
            super(str, (f) null);
        }

        /* renamed from: a */
        public float getValue(View view) {
            return view.getX();
        }

        /* renamed from: b */
        public void setValue(View view, float f10) {
            view.setX(f10);
        }
    }

    static class o {

        /* renamed from: a  reason: collision with root package name */
        float f5304a;

        /* renamed from: b  reason: collision with root package name */
        float f5305b;

        o() {
        }
    }

    public interface p {
        void a(b bVar, boolean z10, float f10, float f11);
    }

    public interface q {
        void a(b bVar, float f10, float f11);
    }

    public static abstract class r extends c<View> {
        /* synthetic */ r(String str, f fVar) {
            this(str);
        }

        private r(String str) {
            super(str);
        }
    }

    <K> b(K k10, c<K> cVar) {
        this.f5295d = k10;
        this.f5296e = cVar;
        if (cVar == f5283r || cVar == f5284s || cVar == f5285t) {
            this.f5301j = 0.1f;
        } else if (cVar == f5289x) {
            this.f5301j = 0.00390625f;
        } else if (cVar == f5281p || cVar == f5282q) {
            this.f5301j = 0.00390625f;
        } else {
            this.f5301j = 1.0f;
        }
    }

    private void d(boolean z10) {
        this.f5297f = false;
        a.d().g(this);
        this.f5300i = 0;
        this.f5294c = false;
        for (int i10 = 0; i10 < this.f5302k.size(); i10++) {
            if (this.f5302k.get(i10) != null) {
                this.f5302k.get(i10).a(this, z10, this.f5293b, this.f5292a);
            }
        }
        j(this.f5302k);
    }

    private float e() {
        return this.f5296e.getValue(this.f5295d);
    }

    private static <T> void i(ArrayList<T> arrayList, T t10) {
        int indexOf = arrayList.indexOf(t10);
        if (indexOf >= 0) {
            arrayList.set(indexOf, (Object) null);
        }
    }

    private static <T> void j(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void p() {
        if (!this.f5297f) {
            this.f5297f = true;
            if (!this.f5294c) {
                this.f5293b = e();
            }
            float f10 = this.f5293b;
            if (f10 > this.f5298g || f10 < this.f5299h) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            a.d().a(this, 0);
        }
    }

    public boolean a(long j10) {
        long j11 = this.f5300i;
        if (j11 == 0) {
            this.f5300i = j10;
            m(this.f5293b);
            return false;
        }
        this.f5300i = j10;
        boolean q10 = q(j10 - j11);
        float min = Math.min(this.f5293b, this.f5298g);
        this.f5293b = min;
        float max = Math.max(min, this.f5299h);
        this.f5293b = max;
        m(max);
        if (q10) {
            d(false);
        }
        return q10;
    }

    public T b(p pVar) {
        if (!this.f5302k.contains(pVar)) {
            this.f5302k.add(pVar);
        }
        return this;
    }

    public void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        } else if (this.f5297f) {
            d(true);
        }
    }

    /* access modifiers changed from: package-private */
    public float f() {
        return this.f5301j * 0.75f;
    }

    public boolean g() {
        return this.f5297f;
    }

    public void h(p pVar) {
        i(this.f5302k, pVar);
    }

    public T k(float f10) {
        this.f5298g = f10;
        return this;
    }

    public T l(float f10) {
        this.f5299h = f10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void m(float f10) {
        this.f5296e.setValue(this.f5295d, f10);
        for (int i10 = 0; i10 < this.f5303l.size(); i10++) {
            if (this.f5303l.get(i10) != null) {
                this.f5303l.get(i10).a(this, this.f5293b, this.f5292a);
            }
        }
        j(this.f5303l);
    }

    public T n(float f10) {
        this.f5293b = f10;
        this.f5294c = true;
        return this;
    }

    public void o() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (!this.f5297f) {
            p();
        }
    }

    /* access modifiers changed from: package-private */
    public abstract boolean q(long j10);
}
