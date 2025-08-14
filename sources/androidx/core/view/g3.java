package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.collection.g;
import com.google.android.exoplayer2.C;

public final class g3 {

    /* renamed from: a  reason: collision with root package name */
    private final e f4756a;

    @RequiresApi
    private static class a extends e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        protected final Window f4757a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final View f4758b;

        a(@NonNull Window window, @NonNull View view) {
            this.f4757a = window;
            this.f4758b = view;
        }

        private void h(int i10) {
            if (i10 == 1) {
                j(4);
            } else if (i10 == 2) {
                j(2);
            } else if (i10 == 8) {
                ((InputMethodManager) this.f4757a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f4757a.getDecorView().getWindowToken(), 0);
            }
        }

        private void l(int i10) {
            if (i10 == 1) {
                m(4);
                n(1024);
            } else if (i10 == 2) {
                m(2);
            } else if (i10 == 8) {
                View view = this.f4758b;
                if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                    view.requestFocus();
                } else {
                    view = this.f4757a.getCurrentFocus();
                }
                if (view == null) {
                    view = this.f4757a.findViewById(16908290);
                }
                if (view != null && view.hasWindowFocus()) {
                    view.post(new f3(view));
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    h(i11);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e(int i10) {
            if (i10 == 0) {
                m(6144);
            } else if (i10 == 1) {
                m(4096);
                j(2048);
            } else if (i10 == 2) {
                m(2048);
                j(4096);
            }
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    l(i11);
                }
            }
        }

        /* access modifiers changed from: protected */
        public void j(int i10) {
            View decorView = this.f4757a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void k(int i10) {
            this.f4757a.addFlags(i10);
        }

        /* access modifiers changed from: protected */
        public void m(int i10) {
            View decorView = this.f4757a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void n(int i10) {
            this.f4757a.clearFlags(i10);
        }
    }

    @RequiresApi
    private static class b extends a {
        b(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        public boolean b() {
            return (this.f4757a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        public void d(boolean z10) {
            if (z10) {
                n(67108864);
                k(Integer.MIN_VALUE);
                j(8192);
                return;
            }
            m(8192);
        }
    }

    @RequiresApi
    private static class c extends b {
        c(@NonNull Window window, @Nullable View view) {
            super(window, view);
        }

        public void c(boolean z10) {
            if (z10) {
                n(C.BUFFER_FLAG_FIRST_SAMPLE);
                k(Integer.MIN_VALUE);
                j(16);
                return;
            }
            m(16);
        }
    }

    private static class e {
        e() {
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            throw null;
        }

        public boolean b() {
            return false;
        }

        public void c(boolean z10) {
        }

        public void d(boolean z10) {
        }

        /* access modifiers changed from: package-private */
        public void e(int i10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
            throw null;
        }
    }

    @RequiresApi
    @Deprecated
    private g3(@NonNull WindowInsetsController windowInsetsController) {
        this.f4756a = new d(windowInsetsController, this);
    }

    @RequiresApi
    @NonNull
    @Deprecated
    public static g3 g(@NonNull WindowInsetsController windowInsetsController) {
        return new g3(windowInsetsController);
    }

    public void a(int i10) {
        this.f4756a.a(i10);
    }

    public boolean b() {
        return this.f4756a.b();
    }

    public void c(boolean z10) {
        this.f4756a.c(z10);
    }

    public void d(boolean z10) {
        this.f4756a.d(z10);
    }

    public void e(int i10) {
        this.f4756a.e(i10);
    }

    public void f(int i10) {
        this.f4756a.f(i10);
    }

    @RequiresApi
    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final g3 f4759a;

        /* renamed from: b  reason: collision with root package name */
        final WindowInsetsController f4760b;

        /* renamed from: c  reason: collision with root package name */
        private final g<Object, WindowInsetsController.OnControllableInsetsChangedListener> f4761c;

        /* renamed from: d  reason: collision with root package name */
        protected Window f4762d;

        d(@NonNull Window window, @NonNull g3 g3Var) {
            this(window.getInsetsController(), g3Var);
            this.f4762d = window;
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            this.f4760b.hide(i10);
        }

        public boolean b() {
            return (this.f4760b.getSystemBarsAppearance() & 8) != 0;
        }

        public void c(boolean z10) {
            if (z10) {
                if (this.f4762d != null) {
                    g(16);
                }
                this.f4760b.setSystemBarsAppearance(16, 16);
                return;
            }
            if (this.f4762d != null) {
                h(16);
            }
            this.f4760b.setSystemBarsAppearance(0, 16);
        }

        public void d(boolean z10) {
            if (z10) {
                if (this.f4762d != null) {
                    g(8192);
                }
                this.f4760b.setSystemBarsAppearance(8, 8);
                return;
            }
            if (this.f4762d != null) {
                h(8192);
            }
            this.f4760b.setSystemBarsAppearance(0, 8);
        }

        /* access modifiers changed from: package-private */
        public void e(int i10) {
            this.f4760b.setSystemBarsBehavior(i10);
        }

        /* access modifiers changed from: package-private */
        public void f(int i10) {
            Window window = this.f4762d;
            if (!(window == null || (i10 & 8) == 0 || Build.VERSION.SDK_INT >= 32)) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.f4760b.show(i10);
        }

        /* access modifiers changed from: protected */
        public void g(int i10) {
            View decorView = this.f4762d.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* access modifiers changed from: protected */
        public void h(int i10) {
            View decorView = this.f4762d.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(@NonNull WindowInsetsController windowInsetsController, @NonNull g3 g3Var) {
            this.f4761c = new g<>();
            this.f4760b = windowInsetsController;
            this.f4759a = g3Var;
        }
    }

    public g3(@NonNull Window window, @NonNull View view) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f4756a = new d(window, this);
        } else if (i10 >= 26) {
            this.f4756a = new c(window, view);
        } else if (i10 >= 23) {
            this.f4756a = new b(window, view);
        } else {
            this.f4756a = new a(window, view);
        }
    }
}
