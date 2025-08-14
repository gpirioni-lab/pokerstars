package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.d;
import androidx.collection.g;
import androidx.core.util.f;
import androidx.recyclerview.widget.RecyclerView;

class y {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final g<RecyclerView.f0, a> f6540a = new g<>();
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final d<RecyclerView.f0> f6541b = new d<>();

    static class a {

        /* renamed from: d  reason: collision with root package name */
        static f<a> f6542d = new androidx.core.util.g(20);

        /* renamed from: a  reason: collision with root package name */
        int f6543a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.m.c f6544b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.m.c f6545c;

        private a() {
        }

        static void a() {
            do {
            } while (f6542d.acquire() != null);
        }

        static a b() {
            a acquire = f6542d.acquire();
            if (acquire == null) {
                return new a();
            }
            return acquire;
        }

        static void c(a aVar) {
            aVar.f6543a = 0;
            aVar.f6544b = null;
            aVar.f6545c = null;
            f6542d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.f0 f0Var, @Nullable RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void b(RecyclerView.f0 f0Var);

        void c(RecyclerView.f0 f0Var, @NonNull RecyclerView.m.c cVar, @Nullable RecyclerView.m.c cVar2);

        void d(RecyclerView.f0 f0Var, @NonNull RecyclerView.m.c cVar, @NonNull RecyclerView.m.c cVar2);
    }

    y() {
    }

    private RecyclerView.m.c l(RecyclerView.f0 f0Var, int i10) {
        a m10;
        RecyclerView.m.c cVar;
        int f10 = this.f6540a.f(f0Var);
        if (f10 >= 0 && (m10 = this.f6540a.m(f10)) != null) {
            int i11 = m10.f6543a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                m10.f6543a = i12;
                if (i10 == 4) {
                    cVar = m10.f6544b;
                } else if (i10 == 8) {
                    cVar = m10.f6545c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i12 & 12) == 0) {
                    this.f6540a.k(f10);
                    a.c(m10);
                }
                return cVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void a(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6540a.put(f0Var, aVar);
        }
        aVar.f6543a |= 2;
        aVar.f6544b = cVar;
    }

    /* access modifiers changed from: package-private */
    public void b(RecyclerView.f0 f0Var) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6540a.put(f0Var, aVar);
        }
        aVar.f6543a |= 1;
    }

    /* access modifiers changed from: package-private */
    public void c(long j10, RecyclerView.f0 f0Var) {
        this.f6541b.m(j10, f0Var);
    }

    /* access modifiers changed from: package-private */
    public void d(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6540a.put(f0Var, aVar);
        }
        aVar.f6545c = cVar;
        aVar.f6543a |= 8;
    }

    /* access modifiers changed from: package-private */
    public void e(RecyclerView.f0 f0Var, RecyclerView.m.c cVar) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f6540a.put(f0Var, aVar);
        }
        aVar.f6544b = cVar;
        aVar.f6543a |= 4;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f6540a.clear();
        this.f6541b.b();
    }

    /* access modifiers changed from: package-private */
    public RecyclerView.f0 g(long j10) {
        return this.f6541b.h(j10);
    }

    /* access modifiers changed from: package-private */
    public boolean h(RecyclerView.f0 f0Var) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null || (aVar.f6543a & 1) == 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean i(RecyclerView.f0 f0Var) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar == null || (aVar.f6543a & 4) == 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.f0 f0Var) {
        p(f0Var);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.m.c m(RecyclerView.f0 f0Var) {
        return l(f0Var, 8);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public RecyclerView.m.c n(RecyclerView.f0 f0Var) {
        return l(f0Var, 4);
    }

    /* access modifiers changed from: package-private */
    public void o(b bVar) {
        for (int size = this.f6540a.size() - 1; size >= 0; size--) {
            RecyclerView.f0 i10 = this.f6540a.i(size);
            a k10 = this.f6540a.k(size);
            int i11 = k10.f6543a;
            if ((i11 & 3) == 3) {
                bVar.b(i10);
            } else if ((i11 & 1) != 0) {
                RecyclerView.m.c cVar = k10.f6544b;
                if (cVar == null) {
                    bVar.b(i10);
                } else {
                    bVar.c(i10, cVar, k10.f6545c);
                }
            } else if ((i11 & 14) == 14) {
                bVar.a(i10, k10.f6544b, k10.f6545c);
            } else if ((i11 & 12) == 12) {
                bVar.d(i10, k10.f6544b, k10.f6545c);
            } else if ((i11 & 4) != 0) {
                bVar.c(i10, k10.f6544b, (RecyclerView.m.c) null);
            } else if ((i11 & 8) != 0) {
                bVar.a(i10, k10.f6544b, k10.f6545c);
            }
            a.c(k10);
        }
    }

    /* access modifiers changed from: package-private */
    public void p(RecyclerView.f0 f0Var) {
        a aVar = this.f6540a.get(f0Var);
        if (aVar != null) {
            aVar.f6543a &= -2;
        }
    }

    /* access modifiers changed from: package-private */
    public void q(RecyclerView.f0 f0Var) {
        int p10 = this.f6541b.p() - 1;
        while (true) {
            if (p10 < 0) {
                break;
            } else if (f0Var == this.f6541b.q(p10)) {
                this.f6541b.o(p10);
                break;
            } else {
                p10--;
            }
        }
        a remove = this.f6540a.remove(f0Var);
        if (remove != null) {
            a.c(remove);
        }
    }
}
