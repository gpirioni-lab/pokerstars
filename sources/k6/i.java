package k6;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.g;
import com.bumptech.glide.request.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n6.j;

@Deprecated
public abstract class i<T extends View, Z> extends a<Z> {

    /* renamed from: f  reason: collision with root package name */
    private static boolean f11871f;

    /* renamed from: g  reason: collision with root package name */
    private static int f11872g = g.glide_custom_view_target_tag;

    /* renamed from: a  reason: collision with root package name */
    protected final T f11873a;

    /* renamed from: b  reason: collision with root package name */
    private final a f11874b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnAttachStateChangeListener f11875c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11876d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11877e;

    @VisibleForTesting
    static final class a {
        @VisibleForTesting
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        static Integer f11878e;

        /* renamed from: a  reason: collision with root package name */
        private final View f11879a;

        /* renamed from: b  reason: collision with root package name */
        private final List<g> f11880b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f11881c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private C0158a f11882d;

        /* renamed from: k6.i$a$a  reason: collision with other inner class name */
        private static final class C0158a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference<a> f11883a;

            C0158a(@NonNull a aVar) {
                this.f11883a = new WeakReference<>(aVar);
            }

            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f11883a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(@NonNull View view) {
            this.f11879a = view;
        }

        private static int c(@NonNull Context context) {
            if (f11878e == null) {
                Display defaultDisplay = ((WindowManager) j.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f11878e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f11878e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f11881c && this.f11879a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f11879a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f11879a.getContext());
        }

        private int f() {
            int i10;
            int paddingTop = this.f11879a.getPaddingTop() + this.f11879a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f11879a.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.height;
            } else {
                i10 = 0;
            }
            return e(this.f11879a.getHeight(), i10, paddingTop);
        }

        private int g() {
            int i10;
            int paddingLeft = this.f11879a.getPaddingLeft() + this.f11879a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f11879a.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.width;
            } else {
                i10 = 0;
            }
            return e(this.f11879a.getWidth(), i10, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f11880b).iterator();
            while (it.hasNext()) {
                ((g) it.next()).c(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f11880b.isEmpty()) {
                int g10 = g();
                int f10 = f();
                if (i(g10, f10)) {
                    j(g10, f10);
                    b();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            ViewTreeObserver viewTreeObserver = this.f11879a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f11882d);
            }
            this.f11882d = null;
            this.f11880b.clear();
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull g gVar) {
            int g10 = g();
            int f10 = f();
            if (i(g10, f10)) {
                gVar.c(g10, f10);
                return;
            }
            if (!this.f11880b.contains(gVar)) {
                this.f11880b.add(gVar);
            }
            if (this.f11882d == null) {
                ViewTreeObserver viewTreeObserver = this.f11879a.getViewTreeObserver();
                C0158a aVar = new C0158a(this);
                this.f11882d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull g gVar) {
            this.f11880b.remove(gVar);
        }
    }

    public i(@NonNull T t10) {
        this.f11873a = (View) j.d(t10);
        this.f11874b = new a(t10);
    }

    @Nullable
    private Object h() {
        return this.f11873a.getTag(f11872g);
    }

    private void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f11875c;
        if (onAttachStateChangeListener != null && !this.f11877e) {
            this.f11873a.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f11877e = true;
        }
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f11875c;
        if (onAttachStateChangeListener != null && this.f11877e) {
            this.f11873a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f11877e = false;
        }
    }

    private void k(@Nullable Object obj) {
        f11871f = true;
        this.f11873a.setTag(f11872g, obj);
    }

    public void a(@Nullable Drawable drawable) {
        super.a(drawable);
        i();
    }

    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        this.f11874b.b();
        if (!this.f11876d) {
            j();
        }
    }

    public void d(@NonNull g gVar) {
        this.f11874b.k(gVar);
    }

    public void e(@Nullable c cVar) {
        k(cVar);
    }

    public void g(@NonNull g gVar) {
        this.f11874b.d(gVar);
    }

    @Nullable
    public c getRequest() {
        Object h10 = h();
        if (h10 == null) {
            return null;
        }
        if (h10 instanceof c) {
            return (c) h10;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f11873a;
    }
}
