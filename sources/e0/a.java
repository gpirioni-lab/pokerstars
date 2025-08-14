package e0;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.x1;
import androidx.collection.h;
import androidx.core.content.res.n;
import androidx.core.graphics.drawable.k;
import androidx.vectordrawable.graphics.drawable.j;
import e0.b;
import e0.e;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class a extends e implements k {

    /* renamed from: t  reason: collision with root package name */
    private static final String f11041t = a.class.getSimpleName();

    /* renamed from: o  reason: collision with root package name */
    private c f11042o;

    /* renamed from: p  reason: collision with root package name */
    private g f11043p;

    /* renamed from: q  reason: collision with root package name */
    private int f11044q;

    /* renamed from: r  reason: collision with root package name */
    private int f11045r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f11046s;

    private static class b extends g {

        /* renamed from: a  reason: collision with root package name */
        private final Animatable f11047a;

        b(Animatable animatable) {
            super();
            this.f11047a = animatable;
        }

        public void c() {
            this.f11047a.start();
        }

        public void d() {
            this.f11047a.stop();
        }
    }

    static class c extends e.a {
        androidx.collection.d<Long> K;
        h<Integer> L;

        c(@Nullable c cVar, @NonNull a aVar, @Nullable Resources resources) {
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
                return;
            }
            this.K = new androidx.collection.d<>();
            this.L = new h<>();
        }

        private static long D(int i10, int i11) {
            return ((long) i11) | (((long) i10) << 32);
        }

        /* access modifiers changed from: package-private */
        public int B(@NonNull int[] iArr, @NonNull Drawable drawable, int i10) {
            int z10 = super.z(iArr, drawable);
            this.L.k(z10, Integer.valueOf(i10));
            return z10;
        }

        /* access modifiers changed from: package-private */
        public int C(int i10, int i11, @NonNull Drawable drawable, boolean z10) {
            long j10;
            int a10 = super.a(drawable);
            long D = D(i10, i11);
            if (z10) {
                j10 = 8589934592L;
            } else {
                j10 = 0;
            }
            long j11 = (long) a10;
            this.K.a(D, Long.valueOf(j11 | j10));
            if (z10) {
                this.K.a(D(i11, i10), Long.valueOf(4294967296L | j11 | j10));
            }
            return a10;
        }

        /* access modifiers changed from: package-private */
        public int E(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return this.L.h(i10, 0).intValue();
        }

        /* access modifiers changed from: package-private */
        public int F(@NonNull int[] iArr) {
            int A = super.A(iArr);
            if (A >= 0) {
                return A;
            }
            return super.A(StateSet.WILD_CARD);
        }

        /* access modifiers changed from: package-private */
        public int G(int i10, int i11) {
            return (int) this.K.i(D(i10, i11), -1L).longValue();
        }

        /* access modifiers changed from: package-private */
        public boolean H(int i10, int i11) {
            if ((this.K.i(D(i10, i11), -1L).longValue() & 4294967296L) != 0) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean I(int i10, int i11) {
            if ((this.K.i(D(i10, i11), -1L).longValue() & 8589934592L) != 0) {
                return true;
            }
            return false;
        }

        @NonNull
        public Drawable newDrawable() {
            return new a(this, (Resources) null);
        }

        /* access modifiers changed from: package-private */
        public void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    private static class d extends g {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.e f11048a;

        d(androidx.vectordrawable.graphics.drawable.e eVar) {
            super();
            this.f11048a = eVar;
        }

        public void c() {
            this.f11048a.start();
        }

        public void d() {
            this.f11048a.stop();
        }
    }

    private static class e extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ObjectAnimator f11049a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f11050b;

        e(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            super();
            int i10;
            int i11;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            if (z10) {
                i10 = numberOfFrames - 1;
            } else {
                i10 = 0;
            }
            if (z10) {
                i11 = 0;
            } else {
                i11 = numberOfFrames - 1;
            }
            f fVar = new f(animationDrawable, z10);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", new int[]{i10, i11});
            f0.b.a(ofInt, true);
            ofInt.setDuration((long) fVar.a());
            ofInt.setInterpolator(fVar);
            this.f11050b = z11;
            this.f11049a = ofInt;
        }

        public boolean a() {
            return this.f11050b;
        }

        public void b() {
            this.f11049a.reverse();
        }

        public void c() {
            this.f11049a.start();
        }

        public void d() {
            this.f11049a.cancel();
        }
    }

    private static class f implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private int[] f11051a;

        /* renamed from: b  reason: collision with root package name */
        private int f11052b;

        /* renamed from: c  reason: collision with root package name */
        private int f11053c;

        f(AnimationDrawable animationDrawable, boolean z10) {
            b(animationDrawable, z10);
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f11053c;
        }

        /* access modifiers changed from: package-private */
        public int b(AnimationDrawable animationDrawable, boolean z10) {
            int i10;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f11052b = numberOfFrames;
            int[] iArr = this.f11051a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f11051a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f11051a;
            int i11 = 0;
            for (int i12 = 0; i12 < numberOfFrames; i12++) {
                if (z10) {
                    i10 = (numberOfFrames - i12) - 1;
                } else {
                    i10 = i12;
                }
                int duration = animationDrawable.getDuration(i10);
                iArr2[i12] = duration;
                i11 += duration;
            }
            this.f11053c = i11;
            return i11;
        }

        public float getInterpolation(float f10) {
            float f11;
            int i10 = (int) ((f10 * ((float) this.f11053c)) + 0.5f);
            int i11 = this.f11052b;
            int[] iArr = this.f11051a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            if (i12 < i11) {
                f11 = ((float) i10) / ((float) this.f11053c);
            } else {
                f11 = 0.0f;
            }
            return (((float) i12) / ((float) i11)) + f11;
        }
    }

    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this((c) null, (Resources) null);
    }

    @NonNull
    public static a m(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws IOException, XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.n(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void o(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 < depth && next == 3) {
                    return;
                }
                if (next == 2 && depth2 <= depth) {
                    if (xmlPullParser.getName().equals("item")) {
                        q(context, resources, xmlPullParser, attributeSet, theme);
                    } else if (xmlPullParser.getName().equals("transition")) {
                        r(context, resources, xmlPullParser, attributeSet, theme);
                    }
                }
            } else {
                return;
            }
        }
    }

    private void p() {
        onStateChange(getState());
    }

    private int q(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable;
        int next;
        TypedArray k10 = n.k(resources, theme, attributeSet, f0.e.f11135h);
        int resourceId = k10.getResourceId(f0.e.f11136i, 0);
        int resourceId2 = k10.getResourceId(f0.e.f11137j, -1);
        if (resourceId2 > 0) {
            drawable = x1.h().j(context, resourceId2);
        } else {
            drawable = null;
        }
        k10.recycle();
        int[] k11 = k(attributeSet);
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("vector")) {
                drawable = j.c(resources, xmlPullParser, attributeSet, theme);
            } else {
                drawable = f0.c.a(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawable != null) {
            return this.f11042o.B(k11, drawable, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int r(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable;
        int next;
        TypedArray k10 = n.k(resources, theme, attributeSet, f0.e.f11138k);
        int resourceId = k10.getResourceId(f0.e.f11141n, -1);
        int resourceId2 = k10.getResourceId(f0.e.f11140m, -1);
        int resourceId3 = k10.getResourceId(f0.e.f11139l, -1);
        if (resourceId3 > 0) {
            drawable = x1.h().j(context, resourceId3);
        } else {
            drawable = null;
        }
        boolean z10 = k10.getBoolean(f0.e.f11142o, false);
        k10.recycle();
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            } else if (xmlPullParser.getName().equals("animated-vector")) {
                drawable = androidx.vectordrawable.graphics.drawable.e.b(context, resources, xmlPullParser, attributeSet, theme);
            } else {
                drawable = f0.c.a(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawable == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        } else if (resourceId != -1 && resourceId2 != -1) {
            return this.f11042o.C(resourceId, resourceId2, drawable, z10);
        } else {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
    }

    private boolean s(int i10) {
        int i11;
        int G;
        g gVar;
        g gVar2 = this.f11043p;
        if (gVar2 == null) {
            i11 = c();
        } else if (i10 == this.f11044q) {
            return true;
        } else {
            if (i10 != this.f11045r || !gVar2.a()) {
                i11 = this.f11044q;
                gVar2.d();
            } else {
                gVar2.b();
                this.f11044q = this.f11045r;
                this.f11045r = i10;
                return true;
            }
        }
        this.f11043p = null;
        this.f11045r = -1;
        this.f11044q = -1;
        c cVar = this.f11042o;
        int E = cVar.E(i11);
        int E2 = cVar.E(i10);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Drawable current = getCurrent();
        if (current instanceof AnimationDrawable) {
            gVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else if (current instanceof androidx.vectordrawable.graphics.drawable.e) {
            gVar = new d((androidx.vectordrawable.graphics.drawable.e) current);
        } else {
            if (current instanceof Animatable) {
                gVar = new b((Animatable) current);
            }
            return false;
        }
        gVar.c();
        this.f11043p = gVar;
        this.f11045r = i11;
        this.f11044q = i10;
        return true;
    }

    private void t(TypedArray typedArray) {
        c cVar = this.f11042o;
        cVar.f11071d |= f0.c.b(typedArray);
        cVar.x(typedArray.getBoolean(f0.e.f11131d, cVar.f11076i));
        cVar.t(typedArray.getBoolean(f0.e.f11132e, cVar.f11079l));
        cVar.u(typedArray.getInt(f0.e.f11133f, cVar.A));
        cVar.v(typedArray.getInt(f0.e.f11134g, cVar.B));
        setDither(typedArray.getBoolean(f0.e.f11129b, cVar.f11091x));
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f11042o = (c) dVar;
        }
    }

    public boolean isStateful() {
        return true;
    }

    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f11043p;
        if (gVar != null) {
            gVar.d();
            this.f11043p = null;
            g(this.f11044q);
            this.f11044q = -1;
            this.f11045r = -1;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: l */
    public c j() {
        return new c(this.f11042o, this, (Resources) null);
    }

    @NonNull
    public Drawable mutate() {
        if (!this.f11046s && super.mutate() == this) {
            this.f11042o.r();
            this.f11046s = true;
        }
        return this;
    }

    public void n(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray k10 = n.k(resources, theme, attributeSet, f0.e.f11128a);
        setVisible(k10.getBoolean(f0.e.f11130c, true), true);
        t(k10);
        i(resources);
        k10.recycle();
        o(context, resources, xmlPullParser, attributeSet, theme);
        p();
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean z10;
        int F = this.f11042o.F(iArr);
        if (F == c() || (!s(F) && !g(F))) {
            z10 = false;
        } else {
            z10 = true;
        }
        Drawable current = getCurrent();
        if (current != null) {
            return z10 | current.setState(iArr);
        }
        return z10;
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        g gVar = this.f11043p;
        if (gVar != null && (visible || z11)) {
            if (z10) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    a(@Nullable c cVar, @Nullable Resources resources) {
        super((e.a) null);
        this.f11044q = -1;
        this.f11045r = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
