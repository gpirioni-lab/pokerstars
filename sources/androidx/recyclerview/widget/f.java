package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

class f {

    /* renamed from: a  reason: collision with root package name */
    final b f6375a;

    /* renamed from: b  reason: collision with root package name */
    final a f6376b = new a();

    /* renamed from: c  reason: collision with root package name */
    final List<View> f6377c = new ArrayList();

    static class a {

        /* renamed from: a  reason: collision with root package name */
        long f6378a = 0;

        /* renamed from: b  reason: collision with root package name */
        a f6379b;

        a() {
        }

        private void c() {
            if (this.f6379b == null) {
                this.f6379b = new a();
            }
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            if (i10 >= 64) {
                a aVar = this.f6379b;
                if (aVar != null) {
                    aVar.a(i10 - 64);
                    return;
                }
                return;
            }
            this.f6378a &= ~(1 << i10);
        }

        /* access modifiers changed from: package-private */
        public int b(int i10) {
            a aVar = this.f6379b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f6378a);
                }
                return Long.bitCount(this.f6378a & ((1 << i10) - 1));
            } else if (i10 < 64) {
                return Long.bitCount(this.f6378a & ((1 << i10) - 1));
            } else {
                return aVar.b(i10 - 64) + Long.bitCount(this.f6378a);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (i10 >= 64) {
                c();
                return this.f6379b.d(i10 - 64);
            } else if ((this.f6378a & (1 << i10)) != 0) {
                return true;
            } else {
                return false;
            }
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, boolean z10) {
            boolean z11;
            if (i10 >= 64) {
                c();
                this.f6379b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f6378a;
            if ((Long.MIN_VALUE & j10) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            long j11 = (1 << i10) - 1;
            this.f6378a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f6379b != null) {
                c();
                this.f6379b.e(0, z11);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean f(int i10) {
            boolean z10;
            if (i10 >= 64) {
                c();
                return this.f6379b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f6378a;
            if ((j11 & j10) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            long j12 = j11 & (~j10);
            this.f6378a = j12;
            long j13 = j10 - 1;
            this.f6378a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f6379b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f6379b.f(0);
            }
            return z10;
        }

        /* access modifiers changed from: package-private */
        public void g() {
            this.f6378a = 0;
            a aVar = this.f6379b;
            if (aVar != null) {
                aVar.g();
            }
        }

        /* access modifiers changed from: package-private */
        public void h(int i10) {
            if (i10 >= 64) {
                c();
                this.f6379b.h(i10 - 64);
                return;
            }
            this.f6378a |= 1 << i10;
        }

        public String toString() {
            if (this.f6379b == null) {
                return Long.toBinaryString(this.f6378a);
            }
            return this.f6379b.toString() + "xx" + Long.toBinaryString(this.f6378a);
        }
    }

    interface b {
        View a(int i10);

        void addView(View view, int i10);

        void b(View view);

        int c();

        RecyclerView.f0 d(View view);

        void e(int i10);

        int f(View view);

        void g(View view);

        void h(View view, int i10, ViewGroup.LayoutParams layoutParams);

        void removeAllViews();

        void removeViewAt(int i10);
    }

    f(b bVar) {
        this.f6375a = bVar;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int c10 = this.f6375a.c();
        int i11 = i10;
        while (i11 < c10) {
            int b10 = i10 - (i11 - this.f6376b.b(i11));
            if (b10 == 0) {
                while (this.f6376b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += b10;
        }
        return -1;
    }

    private void l(View view) {
        this.f6377c.add(view);
        this.f6375a.b(view);
    }

    private boolean t(View view) {
        if (!this.f6377c.remove(view)) {
            return false;
        }
        this.f6375a.g(view);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void a(View view, int i10, boolean z10) {
        int i11;
        if (i10 < 0) {
            i11 = this.f6375a.c();
        } else {
            i11 = h(i10);
        }
        this.f6376b.e(i11, z10);
        if (z10) {
            l(view);
        }
        this.f6375a.addView(view, i11);
    }

    /* access modifiers changed from: package-private */
    public void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    /* access modifiers changed from: package-private */
    public void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int i11;
        if (i10 < 0) {
            i11 = this.f6375a.c();
        } else {
            i11 = h(i10);
        }
        this.f6376b.e(i11, z10);
        if (z10) {
            l(view);
        }
        this.f6375a.h(view, i11, layoutParams);
    }

    /* access modifiers changed from: package-private */
    public void d(int i10) {
        int h10 = h(i10);
        this.f6376b.f(h10);
        this.f6375a.e(h10);
    }

    /* access modifiers changed from: package-private */
    public View e(int i10) {
        int size = this.f6377c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f6377c.get(i11);
            RecyclerView.f0 d10 = this.f6375a.d(view);
            if (d10.getLayoutPosition() == i10 && !d10.isInvalid() && !d10.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public View f(int i10) {
        return this.f6375a.a(h(i10));
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f6375a.c() - this.f6377c.size();
    }

    /* access modifiers changed from: package-private */
    public View i(int i10) {
        return this.f6375a.a(i10);
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f6375a.c();
    }

    /* access modifiers changed from: package-private */
    public void k(View view) {
        int f10 = this.f6375a.f(view);
        if (f10 >= 0) {
            this.f6376b.h(f10);
            l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* access modifiers changed from: package-private */
    public int m(View view) {
        int f10 = this.f6375a.f(view);
        if (f10 != -1 && !this.f6376b.d(f10)) {
            return f10 - this.f6376b.b(f10);
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f6377c.contains(view);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        this.f6376b.g();
        for (int size = this.f6377c.size() - 1; size >= 0; size--) {
            this.f6375a.g(this.f6377c.get(size));
            this.f6377c.remove(size);
        }
        this.f6375a.removeAllViews();
    }

    /* access modifiers changed from: package-private */
    public void p(View view) {
        int f10 = this.f6375a.f(view);
        if (f10 >= 0) {
            if (this.f6376b.f(f10)) {
                t(view);
            }
            this.f6375a.removeViewAt(f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void q(int i10) {
        int h10 = h(i10);
        View a10 = this.f6375a.a(h10);
        if (a10 != null) {
            if (this.f6376b.f(h10)) {
                t(a10);
            }
            this.f6375a.removeViewAt(h10);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean r(View view) {
        int f10 = this.f6375a.f(view);
        if (f10 == -1) {
            t(view);
            return true;
        } else if (!this.f6376b.d(f10)) {
            return false;
        } else {
            this.f6376b.f(f10);
            t(view);
            this.f6375a.removeViewAt(f10);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void s(View view) {
        int f10 = this.f6375a.f(view);
        if (f10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f6376b.d(f10)) {
            this.f6376b.a(f10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f6376b.toString() + ", hidden list:" + this.f6377c.size();
    }
}
