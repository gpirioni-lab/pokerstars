package androidx.recyclerview.widget;

import androidx.core.util.f;
import androidx.core.util.g;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.List;

final class a implements q.a {

    /* renamed from: a  reason: collision with root package name */
    private f<b> f6332a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f6333b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f6334c;

    /* renamed from: d  reason: collision with root package name */
    final C0092a f6335d;

    /* renamed from: e  reason: collision with root package name */
    Runnable f6336e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f6337f;

    /* renamed from: g  reason: collision with root package name */
    final q f6338g;

    /* renamed from: h  reason: collision with root package name */
    private int f6339h;

    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    interface C0092a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        void d(int i10, int i11);

        void e(int i10, int i11, Object obj);

        RecyclerView.f0 f(int i10);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        int f6340a;

        /* renamed from: b  reason: collision with root package name */
        int f6341b;

        /* renamed from: c  reason: collision with root package name */
        Object f6342c;

        /* renamed from: d  reason: collision with root package name */
        int f6343d;

        b(int i10, int i11, int i12, Object obj) {
            this.f6340a = i10;
            this.f6341b = i11;
            this.f6343d = i12;
            this.f6342c = obj;
        }

        /* access modifiers changed from: package-private */
        public String a() {
            int i10 = this.f6340a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : ProductAction.ACTION_ADD;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f6340a;
            if (i10 != bVar.f6340a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f6343d - this.f6341b) == 1 && this.f6343d == bVar.f6341b && this.f6341b == bVar.f6343d) {
                return true;
            }
            if (this.f6343d != bVar.f6343d || this.f6341b != bVar.f6341b) {
                return false;
            }
            Object obj2 = this.f6342c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f6342c)) {
                    return false;
                }
            } else if (bVar.f6342c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f6340a * 31) + this.f6341b) * 31) + this.f6343d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f6341b + "c:" + this.f6343d + ",p:" + this.f6342c + "]";
        }
    }

    a(C0092a aVar) {
        this(aVar, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        char c10;
        boolean z10;
        boolean z11;
        int i10 = bVar.f6341b;
        int i11 = bVar.f6343d + i10;
        char c11 = 65535;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f6335d.f(i12) != null || h(i12)) {
                if (c11 == 0) {
                    k(a(2, i10, i13, (Object) null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                c10 = 1;
            } else {
                if (c11 == 1) {
                    v(a(2, i10, i13, (Object) null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            c11 = c10;
        }
        if (i13 != bVar.f6343d) {
            b(bVar);
            bVar = a(2, i10, i13, (Object) null);
        }
        if (c11 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f6341b;
        int i11 = bVar.f6343d + i10;
        int i12 = i10;
        char c10 = 65535;
        int i13 = 0;
        while (i10 < i11) {
            if (this.f6335d.f(i10) != null || h(i10)) {
                if (c10 == 0) {
                    k(a(4, i12, i13, bVar.f6342c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 1;
            } else {
                if (c10 == 1) {
                    v(a(4, i12, i13, bVar.f6342c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 0;
            }
            i13++;
            i10++;
        }
        if (i13 != bVar.f6343d) {
            Object obj = bVar.f6342c;
            b(bVar);
            bVar = a(4, i12, i13, obj);
        }
        if (c10 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f6334c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f6334c.get(i11);
            int i12 = bVar.f6340a;
            if (i12 == 8) {
                if (n(bVar.f6343d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f6341b;
                int i14 = bVar.f6343d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        boolean z10;
        int i11 = bVar.f6340a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int z11 = z(bVar.f6341b, i11);
        int i12 = bVar.f6341b;
        int i13 = bVar.f6340a;
        if (i13 == 2) {
            i10 = 0;
        } else if (i13 == 4) {
            i10 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f6343d; i15++) {
            int z12 = z(bVar.f6341b + (i10 * i15), bVar.f6340a);
            int i16 = bVar.f6340a;
            if (i16 == 2 ? z12 != z11 : !(i16 == 4 && z12 == z11 + 1)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                i14++;
            } else {
                b a10 = a(i16, z11, i14, bVar.f6342c);
                l(a10, i12);
                b(a10);
                if (bVar.f6340a == 4) {
                    i12 += i14;
                }
                z11 = z12;
                i14 = 1;
            }
        }
        Object obj = bVar.f6342c;
        b(bVar);
        if (i14 > 0) {
            b a11 = a(bVar.f6340a, z11, i14, obj);
            l(a11, i12);
            b(a11);
        }
    }

    private void v(b bVar) {
        this.f6334c.add(bVar);
        int i10 = bVar.f6340a;
        if (i10 == 1) {
            this.f6335d.g(bVar.f6341b, bVar.f6343d);
        } else if (i10 == 2) {
            this.f6335d.d(bVar.f6341b, bVar.f6343d);
        } else if (i10 == 4) {
            this.f6335d.e(bVar.f6341b, bVar.f6343d, bVar.f6342c);
        } else if (i10 == 8) {
            this.f6335d.a(bVar.f6341b, bVar.f6343d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f6334c.size() - 1; size >= 0; size--) {
            b bVar = this.f6334c.get(size);
            int i14 = bVar.f6340a;
            if (i14 == 8) {
                int i15 = bVar.f6341b;
                int i16 = bVar.f6343d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f6341b = i15 + 1;
                            bVar.f6343d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f6341b = i15 - 1;
                            bVar.f6343d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f6343d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f6343d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f6341b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f6341b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f6341b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f6343d;
                    } else if (i14 == 2) {
                        i10 += bVar.f6343d;
                    }
                } else if (i11 == 1) {
                    bVar.f6341b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f6341b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f6334c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f6334c.get(size2);
            if (bVar2.f6340a == 8) {
                int i18 = bVar2.f6343d;
                if (i18 == bVar2.f6341b || i18 < 0) {
                    this.f6334c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f6343d <= 0) {
                this.f6334c.remove(size2);
                b(bVar2);
            }
        }
        return i10;
    }

    public b a(int i10, int i11, int i12, Object obj) {
        b acquire = this.f6332a.acquire();
        if (acquire == null) {
            return new b(i10, i11, i12, obj);
        }
        acquire.f6340a = i10;
        acquire.f6341b = i11;
        acquire.f6343d = i12;
        acquire.f6342c = obj;
        return acquire;
    }

    public void b(b bVar) {
        if (!this.f6337f) {
            bVar.f6342c = null;
            this.f6332a.a(bVar);
        }
    }

    public int e(int i10) {
        int size = this.f6333b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f6333b.get(i11);
            int i12 = bVar.f6340a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f6341b;
                    if (i13 <= i10) {
                        int i14 = bVar.f6343d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f6341b;
                    if (i15 == i10) {
                        i10 = bVar.f6343d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f6343d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f6341b <= i10) {
                i10 += bVar.f6343d;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public void i() {
        int size = this.f6334c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6335d.c(this.f6334c.get(i10));
        }
        x(this.f6334c);
        this.f6339h = 0;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f6333b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f6333b.get(i10);
            int i11 = bVar.f6340a;
            if (i11 == 1) {
                this.f6335d.c(bVar);
                this.f6335d.g(bVar.f6341b, bVar.f6343d);
            } else if (i11 == 2) {
                this.f6335d.c(bVar);
                this.f6335d.h(bVar.f6341b, bVar.f6343d);
            } else if (i11 == 4) {
                this.f6335d.c(bVar);
                this.f6335d.e(bVar.f6341b, bVar.f6343d, bVar.f6342c);
            } else if (i11 == 8) {
                this.f6335d.c(bVar);
                this.f6335d.a(bVar.f6341b, bVar.f6343d);
            }
            Runnable runnable = this.f6336e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f6333b);
        this.f6339h = 0;
    }

    /* access modifiers changed from: package-private */
    public void l(b bVar, int i10) {
        this.f6335d.b(bVar);
        int i11 = bVar.f6340a;
        if (i11 == 2) {
            this.f6335d.h(i10, bVar.f6343d);
        } else if (i11 == 4) {
            this.f6335d.e(i10, bVar.f6343d, bVar.f6342c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* access modifiers changed from: package-private */
    public int m(int i10) {
        return n(i10, 0);
    }

    /* access modifiers changed from: package-private */
    public int n(int i10, int i11) {
        int size = this.f6334c.size();
        while (i11 < size) {
            b bVar = this.f6334c.get(i11);
            int i12 = bVar.f6340a;
            if (i12 == 8) {
                int i13 = bVar.f6341b;
                if (i13 == i10) {
                    i10 = bVar.f6343d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f6343d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f6341b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f6343d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f6343d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public boolean o(int i10) {
        return (i10 & this.f6339h) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        return this.f6333b.size() > 0;
    }

    /* access modifiers changed from: package-private */
    public boolean q() {
        return !this.f6334c.isEmpty() && !this.f6333b.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public boolean r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f6333b.add(a(4, i10, i11, obj));
        this.f6339h |= 4;
        if (this.f6333b.size() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f6333b.add(a(1, i10, i11, (Object) null));
        this.f6339h |= 1;
        if (this.f6333b.size() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 == 1) {
            this.f6333b.add(a(8, i10, i11, (Object) null));
            this.f6339h |= 8;
            if (this.f6333b.size() == 1) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* access modifiers changed from: package-private */
    public boolean u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f6333b.add(a(2, i10, i11, (Object) null));
        this.f6339h |= 2;
        if (this.f6333b.size() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void w() {
        this.f6338g.b(this.f6333b);
        int size = this.f6333b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f6333b.get(i10);
            int i11 = bVar.f6340a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f6336e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f6333b.clear();
    }

    /* access modifiers changed from: package-private */
    public void x(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10));
        }
        list.clear();
    }

    /* access modifiers changed from: package-private */
    public void y() {
        x(this.f6333b);
        x(this.f6334c);
        this.f6339h = 0;
    }

    a(C0092a aVar, boolean z10) {
        this.f6332a = new g(30);
        this.f6333b = new ArrayList<>();
        this.f6334c = new ArrayList<>();
        this.f6339h = 0;
        this.f6335d = aVar;
        this.f6337f = z10;
        this.f6338g = new q(this);
    }
}
