package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public class d<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Executor f6353h = new c();

    /* renamed from: a  reason: collision with root package name */
    private final p f6354a;

    /* renamed from: b  reason: collision with root package name */
    final c<T> f6355b;

    /* renamed from: c  reason: collision with root package name */
    Executor f6356c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b<T>> f6357d = new CopyOnWriteArrayList();
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private List<T> f6358e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private List<T> f6359f = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    int f6360g;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f6361a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f6362b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f6363c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Runnable f6364d;

        /* renamed from: androidx.recyclerview.widget.d$a$a  reason: collision with other inner class name */
        class C0093a extends h.b {
            C0093a() {
            }

            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = a.this.f6361a.get(i10);
                Object obj2 = a.this.f6362b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6355b.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = a.this.f6361a.get(i10);
                Object obj2 = a.this.f6362b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6355b.b().areItemsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                return false;
            }

            @Nullable
            public Object getChangePayload(int i10, int i11) {
                Object obj = a.this.f6361a.get(i10);
                Object obj2 = a.this.f6362b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f6355b.b().getChangePayload(obj, obj2);
                }
                throw new AssertionError();
            }

            public int getNewListSize() {
                return a.this.f6362b.size();
            }

            public int getOldListSize() {
                return a.this.f6361a.size();
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h.e f6367a;

            b(h.e eVar) {
                this.f6367a = eVar;
            }

            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f6360g == aVar.f6363c) {
                    dVar.c(aVar.f6362b, this.f6367a, aVar.f6364d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f6361a = list;
            this.f6362b = list2;
            this.f6363c = i10;
            this.f6364d = runnable;
        }

        public void run() {
            d.this.f6356c.execute(new b(h.b(new C0093a())));
        }
    }

    public interface b<T> {
        void a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Handler f6369a = new Handler(Looper.getMainLooper());

        c() {
        }

        public void execute(@NonNull Runnable runnable) {
            this.f6369a.post(runnable);
        }
    }

    public d(@NonNull p pVar, @NonNull c<T> cVar) {
        this.f6354a = pVar;
        this.f6355b = cVar;
        if (cVar.c() != null) {
            this.f6356c = cVar.c();
        } else {
            this.f6356c = f6353h;
        }
    }

    private void d(@NonNull List<T> list, @Nullable Runnable runnable) {
        for (b<T> a10 : this.f6357d) {
            a10.a(list, this.f6359f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(@NonNull b<T> bVar) {
        this.f6357d.add(bVar);
    }

    @NonNull
    public List<T> b() {
        return this.f6359f;
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull List<T> list, @NonNull h.e eVar, @Nullable Runnable runnable) {
        List<T> list2 = this.f6359f;
        this.f6358e = list;
        this.f6359f = Collections.unmodifiableList(list);
        eVar.b(this.f6354a);
        d(list2, runnable);
    }

    public void e(@Nullable List<T> list) {
        f(list, (Runnable) null);
    }

    public void f(@Nullable List<T> list, @Nullable Runnable runnable) {
        int i10 = this.f6360g + 1;
        this.f6360g = i10;
        List<T> list2 = this.f6358e;
        if (list != list2) {
            List<T> list3 = this.f6359f;
            if (list == null) {
                int size = list2.size();
                this.f6358e = null;
                this.f6359f = Collections.emptyList();
                this.f6354a.b(0, size);
                d(list3, runnable);
            } else if (list2 == null) {
                this.f6358e = list;
                this.f6359f = Collections.unmodifiableList(list);
                this.f6354a.a(0, list.size());
                d(list3, runnable);
            } else {
                this.f6355b.a().execute(new a(list2, list, i10, runnable));
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }
}
