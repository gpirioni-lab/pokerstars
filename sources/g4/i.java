package g4;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import ln.o;
import ln.p;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u0000 \u0018*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0018J0\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0014\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002R\u0014\u0010\u0017\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lg4/i;", "Landroid/view/View;", "T", "Lg4/h;", "", "paramSize", "viewSize", "paddingSize", "", "isLayoutRequested", "isWidth", "getDimension", "getHeight", "Lg4/c;", "getSize", "getWidth", "Landroid/view/ViewTreeObserver;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "victim", "", "removePreDrawListenerSafe", "getView", "()Landroid/view/View;", "view", "a", "()Z", "subtractPadding", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public interface i<T extends View> extends h {

    /* renamed from: a  reason: collision with root package name */
    public static final a f11512a = a.f11513a;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lg4/i$a;", "", "Landroid/view/View;", "T", "view", "", "subtractPadding", "Lg4/i;", "a", "(Landroid/view/View;Z)Lg4/i;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f11513a = new a();

        private a() {
        }

        public static /* synthetic */ i b(a aVar, View view, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return aVar.a(view, z10);
        }

        @NotNull
        public final <T extends View> i<T> a(@NotNull T t10, boolean z10) {
            return new e(t10, z10);
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static final class b {

        @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"coil/size/ViewSizeResolver$size$3$preDrawListener$1", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "coil-base_release"}, k = 1, mv = {1, 4, 0})
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver f11514a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ o f11515b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ i f11516c;

            a(ViewTreeObserver viewTreeObserver, o oVar, i iVar) {
                this.f11514a = viewTreeObserver;
                this.f11515b = oVar;
                this.f11516c = iVar;
            }

            public boolean onPreDraw() {
                c a10 = b.e(this.f11516c, false);
                if (a10 == null) {
                    return true;
                }
                b.g(this.f11516c, this.f11514a, this);
                this.f11515b.resumeWith(t.b(a10));
                return true;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/view/View;", "T", "", "it", "", "b", "(Ljava/lang/Throwable;)V", "coil/size/ViewSizeResolver$size$3$1"}, k = 3, mv = {1, 4, 0})
        /* renamed from: g4.i$b$b  reason: collision with other inner class name */
        static final class C0148b extends kotlin.jvm.internal.t implements Function1<Throwable, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver f11517l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ a f11518m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ i f11519n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0148b(ViewTreeObserver viewTreeObserver, a aVar, i iVar) {
                super(1);
                this.f11517l = viewTreeObserver;
                this.f11518m = aVar;
                this.f11519n = iVar;
            }

            public final void b(Throwable th2) {
                b.g(this.f11519n, this.f11517l, this.f11518m);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((Throwable) obj);
                return Unit.f39065a;
            }
        }

        private static <T extends View> int c(i<T> iVar, int i10, int i11, int i12, boolean z10, boolean z11) {
            int i13 = i10 - i12;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i11 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (z10 || i10 != -2) {
                return -1;
            }
            DisplayMetrics displayMetrics = iVar.getView().getContext().getResources().getDisplayMetrics();
            return z11 ? displayMetrics.widthPixels : displayMetrics.heightPixels;
        }

        private static <T extends View> int d(i<T> iVar, boolean z10) {
            int i10;
            int i11;
            ViewGroup.LayoutParams layoutParams = iVar.getView().getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.height;
            } else {
                i10 = -1;
            }
            int height = iVar.getView().getHeight();
            if (iVar.a()) {
                i11 = iVar.getView().getPaddingTop() + iVar.getView().getPaddingBottom();
            } else {
                i11 = 0;
            }
            return c(iVar, i10, height, i11, z10, false);
        }

        /* access modifiers changed from: private */
        public static <T extends View> c e(i<T> iVar, boolean z10) {
            int d10;
            int f10 = f(iVar, z10);
            if (f10 > 0 && (d10 = d(iVar, z10)) > 0) {
                return new c(f10, d10);
            }
            return null;
        }

        private static <T extends View> int f(i<T> iVar, boolean z10) {
            int i10;
            int i11;
            ViewGroup.LayoutParams layoutParams = iVar.getView().getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.width;
            } else {
                i10 = -1;
            }
            int width = iVar.getView().getWidth();
            if (iVar.a()) {
                i11 = iVar.getView().getPaddingLeft() + iVar.getView().getPaddingRight();
            } else {
                i11 = 0;
            }
            return c(iVar, i10, width, i11, z10, true);
        }

        /* access modifiers changed from: private */
        public static <T extends View> void g(i<T> iVar, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            } else {
                iVar.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
        }

        public static <T extends View> Object h(@NotNull i<T> iVar, @NotNull d<? super g> dVar) {
            c e10 = e(iVar, iVar.getView().isLayoutRequested());
            if (e10 != null) {
                return e10;
            }
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            ViewTreeObserver viewTreeObserver = iVar.getView().getViewTreeObserver();
            a aVar = new a(viewTreeObserver, pVar, iVar);
            viewTreeObserver.addOnPreDrawListener(aVar);
            pVar.e(new C0148b(viewTreeObserver, aVar, iVar));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            return z10;
        }
    }

    boolean a();

    @NotNull
    T getView();
}
