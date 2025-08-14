package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.x2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public final class v2 {

    /* renamed from: a  reason: collision with root package name */
    private e f4822a;

    public static abstract class b {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        WindowInsets mDispachedInsets;
        private final int mDispatchMode;

        public b(int i10) {
            this.mDispatchMode = i10;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public void onEnd(@NonNull v2 v2Var) {
        }

        public void onPrepare(@NonNull v2 v2Var) {
        }

        @NonNull
        public abstract x2 onProgress(@NonNull x2 x2Var, @NonNull List<v2> list);

        @NonNull
        public a onStart(@NonNull v2 v2Var, @NonNull a aVar) {
            return aVar;
        }
    }

    @RequiresApi
    private static class c extends e {

        @RequiresApi
        private static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            final b f4825a;

            /* renamed from: b  reason: collision with root package name */
            private x2 f4826b;

            /* renamed from: androidx.core.view.v2$c$a$a  reason: collision with other inner class name */
            class C0056a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ v2 f4827a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ x2 f4828b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ x2 f4829c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ int f4830d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ View f4831e;

                C0056a(v2 v2Var, x2 x2Var, x2 x2Var2, int i10, View view) {
                    this.f4827a = v2Var;
                    this.f4828b = x2Var;
                    this.f4829c = x2Var2;
                    this.f4830d = i10;
                    this.f4831e = view;
                }

                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f4827a.e(valueAnimator.getAnimatedFraction());
                    c.j(this.f4831e, c.n(this.f4828b, this.f4829c, this.f4827a.b(), this.f4830d), Collections.singletonList(this.f4827a));
                }
            }

            class b extends AnimatorListenerAdapter {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ v2 f4833a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ View f4834b;

                b(v2 v2Var, View view) {
                    this.f4833a = v2Var;
                    this.f4834b = view;
                }

                public void onAnimationEnd(Animator animator) {
                    this.f4833a.e(1.0f);
                    c.h(this.f4834b, this.f4833a);
                }
            }

            /* renamed from: androidx.core.view.v2$c$a$c  reason: collision with other inner class name */
            class C0057c implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ View f4836a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ v2 f4837b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ a f4838c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ ValueAnimator f4839d;

                C0057c(View view, v2 v2Var, a aVar, ValueAnimator valueAnimator) {
                    this.f4836a = view;
                    this.f4837b = v2Var;
                    this.f4838c = aVar;
                    this.f4839d = valueAnimator;
                }

                public void run() {
                    c.k(this.f4836a, this.f4837b, this.f4838c);
                    this.f4839d.start();
                }
            }

            a(@NonNull View view, @NonNull b bVar) {
                x2 x2Var;
                this.f4825a = bVar;
                x2 M = n0.M(view);
                if (M != null) {
                    x2Var = new x2.b(M).a();
                } else {
                    x2Var = null;
                }
                this.f4826b = x2Var;
            }

            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                View view2 = view;
                WindowInsets windowInsets2 = windowInsets;
                if (!view.isLaidOut()) {
                    this.f4826b = x2.x(windowInsets2, view2);
                    return c.l(view, windowInsets);
                }
                x2 x10 = x2.x(windowInsets2, view2);
                if (this.f4826b == null) {
                    this.f4826b = n0.M(view);
                }
                if (this.f4826b == null) {
                    this.f4826b = x10;
                    return c.l(view, windowInsets);
                }
                b m10 = c.m(view);
                if (m10 != null && Objects.equals(m10.mDispachedInsets, windowInsets2)) {
                    return c.l(view, windowInsets);
                }
                int e10 = c.e(x10, this.f4826b);
                if (e10 == 0) {
                    return c.l(view, windowInsets);
                }
                x2 x2Var = this.f4826b;
                v2 v2Var = new v2(e10, new DecelerateInterpolator(), 160);
                v2Var.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(v2Var.a());
                a f10 = c.f(x10, x2Var, e10);
                c.i(view2, v2Var, windowInsets2, false);
                duration.addUpdateListener(new C0056a(v2Var, x10, x2Var, e10, view));
                duration.addListener(new b(v2Var, view2));
                k0.a(view2, new C0057c(view, v2Var, f10, duration));
                this.f4826b = x10;
                return c.l(view, windowInsets);
            }
        }

        c(int i10, @Nullable Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        static int e(@NonNull x2 x2Var, @NonNull x2 x2Var2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!x2Var.f(i11).equals(x2Var2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        @NonNull
        static a f(@NonNull x2 x2Var, @NonNull x2 x2Var2, int i10) {
            androidx.core.graphics.e f10 = x2Var.f(i10);
            androidx.core.graphics.e f11 = x2Var2.f(i10);
            return new a(androidx.core.graphics.e.b(Math.min(f10.f4500a, f11.f4500a), Math.min(f10.f4501b, f11.f4501b), Math.min(f10.f4502c, f11.f4502c), Math.min(f10.f4503d, f11.f4503d)), androidx.core.graphics.e.b(Math.max(f10.f4500a, f11.f4500a), Math.max(f10.f4501b, f11.f4501b), Math.max(f10.f4502c, f11.f4502c), Math.max(f10.f4503d, f11.f4503d)));
        }

        @NonNull
        private static View.OnApplyWindowInsetsListener g(@NonNull View view, @NonNull b bVar) {
            return new a(view, bVar);
        }

        static void h(@NonNull View view, @NonNull v2 v2Var) {
            b m10 = m(view);
            if (m10 != null) {
                m10.onEnd(v2Var);
                if (m10.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    h(viewGroup.getChildAt(i10), v2Var);
                }
            }
        }

        static void i(View view, v2 v2Var, WindowInsets windowInsets, boolean z10) {
            b m10 = m(view);
            if (m10 != null) {
                m10.mDispachedInsets = windowInsets;
                if (!z10) {
                    m10.onPrepare(v2Var);
                    if (m10.getDispatchMode() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), v2Var, windowInsets, z10);
                }
            }
        }

        static void j(@NonNull View view, @NonNull x2 x2Var, @NonNull List<v2> list) {
            b m10 = m(view);
            if (m10 != null) {
                x2Var = m10.onProgress(x2Var, list);
                if (m10.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), x2Var, list);
                }
            }
        }

        static void k(View view, v2 v2Var, a aVar) {
            b m10 = m(view);
            if (m10 != null) {
                m10.onStart(v2Var, aVar);
                if (m10.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), v2Var, aVar);
                }
            }
        }

        @NonNull
        static WindowInsets l(@NonNull View view, @NonNull WindowInsets windowInsets) {
            if (view.getTag(t1.c.L) != null) {
                return windowInsets;
            }
            return view.onApplyWindowInsets(windowInsets);
        }

        @Nullable
        static b m(View view) {
            Object tag = view.getTag(t1.c.S);
            if (tag instanceof a) {
                return ((a) tag).f4825a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static x2 n(x2 x2Var, x2 x2Var2, float f10, int i10) {
            x2.b bVar = new x2.b(x2Var);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    bVar.b(i11, x2Var.f(i11));
                } else {
                    androidx.core.graphics.e f11 = x2Var.f(i11);
                    androidx.core.graphics.e f12 = x2Var2.f(i11);
                    float f13 = 1.0f - f10;
                    bVar.b(i11, x2.o(f11, (int) (((double) (((float) (f11.f4500a - f12.f4500a)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f4501b - f12.f4501b)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f4502c - f12.f4502c)) * f13)) + 0.5d), (int) (((double) (((float) (f11.f4503d - f12.f4503d)) * f13)) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void o(@NonNull View view, @Nullable b bVar) {
            Object tag = view.getTag(t1.c.L);
            if (bVar == null) {
                view.setTag(t1.c.S, (Object) null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener g10 = g(view, bVar);
            view.setTag(t1.c.S, g10);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(g10);
            }
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        private final int f4846a;

        /* renamed from: b  reason: collision with root package name */
        private float f4847b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Interpolator f4848c;

        /* renamed from: d  reason: collision with root package name */
        private final long f4849d;

        e(int i10, @Nullable Interpolator interpolator, long j10) {
            this.f4846a = i10;
            this.f4848c = interpolator;
            this.f4849d = j10;
        }

        public long a() {
            return this.f4849d;
        }

        public float b() {
            Interpolator interpolator = this.f4848c;
            if (interpolator != null) {
                return interpolator.getInterpolation(this.f4847b);
            }
            return this.f4847b;
        }

        public int c() {
            return this.f4846a;
        }

        public void d(float f10) {
            this.f4847b = f10;
        }
    }

    public v2(int i10, @Nullable Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f4822a = new d(i10, interpolator, j10);
        } else {
            this.f4822a = new c(i10, interpolator, j10);
        }
    }

    static void d(@NonNull View view, @Nullable b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.o(view, bVar);
        }
    }

    @RequiresApi
    static v2 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new v2(windowInsetsAnimation);
    }

    public long a() {
        return this.f4822a.a();
    }

    public float b() {
        return this.f4822a.b();
    }

    public int c() {
        return this.f4822a.c();
    }

    public void e(float f10) {
        this.f4822a.d(f10);
    }

    @RequiresApi
    private static class d extends e {
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final WindowInsetsAnimation f4841e;

        @RequiresApi
        private static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a  reason: collision with root package name */
            private final b f4842a;

            /* renamed from: b  reason: collision with root package name */
            private List<v2> f4843b;

            /* renamed from: c  reason: collision with root package name */
            private ArrayList<v2> f4844c;

            /* renamed from: d  reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, v2> f4845d = new HashMap<>();

            a(@NonNull b bVar) {
                super(bVar.getDispatchMode());
                this.f4842a = bVar;
            }

            @NonNull
            private v2 a(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                v2 v2Var = this.f4845d.get(windowInsetsAnimation);
                if (v2Var != null) {
                    return v2Var;
                }
                v2 f10 = v2.f(windowInsetsAnimation);
                this.f4845d.put(windowInsetsAnimation, f10);
                return f10;
            }

            public void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f4842a.onEnd(a(windowInsetsAnimation));
                this.f4845d.remove(windowInsetsAnimation);
            }

            public void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f4842a.onPrepare(a(windowInsetsAnimation));
            }

            @NonNull
            public WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                ArrayList<v2> arrayList = this.f4844c;
                if (arrayList == null) {
                    ArrayList<v2> arrayList2 = new ArrayList<>(list.size());
                    this.f4844c = arrayList2;
                    this.f4843b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                    v2 a10 = a(windowInsetsAnimation);
                    a10.e(windowInsetsAnimation.getFraction());
                    this.f4844c.add(a10);
                }
                return this.f4842a.onProgress(x2.w(windowInsets), this.f4843b).v();
            }

            @NonNull
            public WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                return this.f4842a.onStart(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, (Interpolator) null, 0);
            this.f4841e = windowInsetsAnimation;
        }

        @NonNull
        public static WindowInsetsAnimation.Bounds e(@NonNull a aVar) {
            return new WindowInsetsAnimation.Bounds(aVar.a().e(), aVar.b().e());
        }

        @NonNull
        public static androidx.core.graphics.e f(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.e.d(bounds.getUpperBound());
        }

        @NonNull
        public static androidx.core.graphics.e g(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.e.d(bounds.getLowerBound());
        }

        public static void h(@NonNull View view, @Nullable b bVar) {
            a aVar;
            if (bVar != null) {
                aVar = new a(bVar);
            } else {
                aVar = null;
            }
            view.setWindowInsetsAnimationCallback(aVar);
        }

        public long a() {
            return this.f4841e.getDurationMillis();
        }

        public float b() {
            return this.f4841e.getInterpolatedFraction();
        }

        public int c() {
            return this.f4841e.getTypeMask();
        }

        public void d(float f10) {
            this.f4841e.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(new WindowInsetsAnimation(i10, interpolator, j10));
        }
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.core.graphics.e f4823a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.graphics.e f4824b;

        public a(@NonNull androidx.core.graphics.e eVar, @NonNull androidx.core.graphics.e eVar2) {
            this.f4823a = eVar;
            this.f4824b = eVar2;
        }

        @RequiresApi
        @NonNull
        public static a d(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        @NonNull
        public androidx.core.graphics.e a() {
            return this.f4823a;
        }

        @NonNull
        public androidx.core.graphics.e b() {
            return this.f4824b;
        }

        @RequiresApi
        @NonNull
        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f4823a + " upper=" + this.f4824b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }

        @RequiresApi
        private a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            this.f4823a = d.g(bounds);
            this.f4824b = d.f(bounds);
        }
    }

    @RequiresApi
    private v2(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        this(0, (Interpolator) null, 0);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f4822a = new d(windowInsetsAnimation);
        }
    }
}
