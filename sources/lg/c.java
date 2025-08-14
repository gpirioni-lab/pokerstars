package lg;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.plaid.internal.f;
import gg.b;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import sg.d;
import sg.f;
import sg.g;
import sg.h;
import sg.i;
import sg.j;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f39204a;

    /* renamed from: b  reason: collision with root package name */
    private Context f39205b;

    /* renamed from: c  reason: collision with root package name */
    private i f39206c;

    /* renamed from: d  reason: collision with root package name */
    private sg.c f39207d;

    /* renamed from: e  reason: collision with root package name */
    private gg.a f39208e;

    /* renamed from: f  reason: collision with root package name */
    private g f39209f;

    /* renamed from: g  reason: collision with root package name */
    private EnumSet<m> f39210g;

    /* renamed from: h  reason: collision with root package name */
    private String f39211h;

    /* renamed from: i  reason: collision with root package name */
    private String f39212i;

    /* renamed from: j  reason: collision with root package name */
    private int f39213j;

    /* renamed from: k  reason: collision with root package name */
    private int f39214k;

    /* renamed from: l  reason: collision with root package name */
    private int f39215l;

    /* renamed from: m  reason: collision with root package name */
    private long f39216m;

    /* renamed from: n  reason: collision with root package name */
    private long f39217n;

    /* renamed from: o  reason: collision with root package name */
    private int f39218o;

    /* renamed from: p  reason: collision with root package name */
    private TimeUnit f39219p;

    /* renamed from: q  reason: collision with root package name */
    private String f39220q;

    /* renamed from: r  reason: collision with root package name */
    private OkHttpClient f39221r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f39222s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f39223t;

    /* renamed from: u  reason: collision with root package name */
    private final AtomicReference<d> f39224u = new AtomicReference<>();

    /* renamed from: v  reason: collision with root package name */
    private gg.c f39225v;

    /* renamed from: w  reason: collision with root package name */
    private int f39226w;

    /* renamed from: x  reason: collision with root package name */
    private final AtomicReference<Map<Integer, Boolean>> f39227x = new AtomicReference<>();

    /* renamed from: y  reason: collision with root package name */
    private AtomicBoolean f39228y = new AtomicBoolean(false);

    /* renamed from: z  reason: collision with root package name */
    private AtomicBoolean f39229z = new AtomicBoolean(false);

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        i f39230a = null;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        sg.c f39231b = sg.c.POST;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        gg.a f39232c = gg.a.DefaultGroup;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        g f39233d = g.HTTP;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        EnumSet<m> f39234e = EnumSet.of(m.TLSv1_2);

        /* renamed from: f  reason: collision with root package name */
        int f39235f = 5;

        /* renamed from: g  reason: collision with root package name */
        int f39236g = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE;

        /* renamed from: h  reason: collision with root package name */
        int f39237h = 5;

        /* renamed from: i  reason: collision with root package name */
        long f39238i = 40000;

        /* renamed from: j  reason: collision with root package name */
        long f39239j = 40000;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public int f39240k = 5;

        /* renamed from: l  reason: collision with root package name */
        int f39241l = 2;

        /* renamed from: m  reason: collision with root package name */
        boolean f39242m = false;
        @NonNull

        /* renamed from: n  reason: collision with root package name */
        TimeUnit f39243n = TimeUnit.SECONDS;
        @Nullable

        /* renamed from: o  reason: collision with root package name */
        OkHttpClient f39244o = null;
        @Nullable

        /* renamed from: p  reason: collision with root package name */
        CookieJar f39245p = null;
        @Nullable

        /* renamed from: q  reason: collision with root package name */
        String f39246q = null;
        @Nullable

        /* renamed from: r  reason: collision with root package name */
        d f39247r = null;
        @Nullable

        /* renamed from: s  reason: collision with root package name */
        gg.c f39248s = null;
        @Nullable

        /* renamed from: t  reason: collision with root package name */
        Map<Integer, Boolean> f39249t = null;

        @NonNull
        public a b(long j10) {
            this.f39238i = j10;
            return this;
        }

        @NonNull
        public a c(long j10) {
            this.f39239j = j10;
            return this;
        }

        @NonNull
        public a d(@Nullable i iVar) {
            this.f39230a = iVar;
            return this;
        }

        @NonNull
        public a e(@Nullable OkHttpClient okHttpClient) {
            this.f39244o = okHttpClient;
            return this;
        }

        @NonNull
        public a f(@Nullable CookieJar cookieJar) {
            this.f39245p = cookieJar;
            return this;
        }

        @NonNull
        public a g(@Nullable String str) {
            this.f39246q = str;
            return this;
        }

        @NonNull
        public a h(@Nullable Map<Integer, Boolean> map) {
            this.f39249t = map;
            return this;
        }

        @NonNull
        public a i(@Nullable gg.c cVar) {
            this.f39248s = cVar;
            return this;
        }

        @NonNull
        public a j(@NonNull sg.c cVar) {
            this.f39231b = cVar;
            return this;
        }

        @NonNull
        public a k(@Nullable d dVar) {
            this.f39247r = dVar;
            return this;
        }

        @NonNull
        public a l(@NonNull gg.a aVar) {
            this.f39232c = aVar;
            return this;
        }

        @NonNull
        public a m(@NonNull g gVar) {
            this.f39233d = gVar;
            return this;
        }

        @NonNull
        public a n(int i10) {
            this.f39236g = i10;
            return this;
        }

        @NonNull
        public a o(boolean z10) {
            this.f39242m = z10;
            return this;
        }

        @NonNull
        public a p(int i10) {
            this.f39241l = i10;
            return this;
        }
    }

    public c(@NonNull Context context, @NonNull String str, @Nullable a aVar) {
        String str2;
        String simpleName = c.class.getSimpleName();
        this.f39204a = simpleName;
        this.f39205b = context;
        aVar = aVar == null ? new a() : aVar;
        this.f39206c = aVar.f39230a;
        this.f39208e = aVar.f39232c;
        this.f39209f = aVar.f39233d;
        this.f39210g = aVar.f39234e;
        this.f39213j = aVar.f39235f;
        this.f39214k = aVar.f39237h;
        this.f39215l = aVar.f39236g;
        this.f39216m = aVar.f39238i;
        this.f39217n = aVar.f39239j;
        this.f39218o = aVar.f39240k;
        this.f39219p = aVar.f39243n;
        this.f39221r = aVar.f39244o;
        this.f39225v = aVar.f39248s;
        this.f39222s = aVar.f39242m;
        this.f39211h = str;
        this.f39207d = aVar.f39231b;
        this.f39220q = aVar.f39246q;
        d dVar = aVar.f39247r;
        if (dVar == null) {
            this.f39223t = false;
            if (!str.startsWith("http")) {
                if (aVar.f39233d == g.HTTPS) {
                    str2 = "https://";
                } else {
                    str2 = "http://";
                }
                str = str2 + str;
            }
            this.f39211h = str;
            q(new f.b(str, context).g(aVar.f39231b).i(aVar.f39234e).f(aVar.f39240k).e(aVar.f39246q).c(aVar.f39244o).d(aVar.f39245p).h(aVar.f39242m).b());
        } else {
            this.f39223t = true;
            q(dVar);
        }
        int i10 = aVar.f39241l;
        if (i10 > 2) {
            h.j(i10);
        }
        o(aVar.f39249t);
        qg.i.j(simpleName, "Emitter created successfully!", new Object[0]);
    }

    private void d(@NonNull tg.a aVar, @NonNull String str) {
        aVar.d("stm", str);
    }

    private void e(d dVar) {
        if (this.f39229z.get()) {
            qg.i.a(this.f39204a, "Emitter paused.", new Object[0]);
            this.f39228y.compareAndSet(true, false);
        } else if (!rg.d.k(this.f39205b)) {
            qg.i.a(this.f39204a, "Emitter loop stopping: emitter offline.", new Object[0]);
            this.f39228y.compareAndSet(true, false);
        } else if (this.f39225v.getSize() <= 0) {
            int i10 = this.f39226w;
            if (i10 >= this.f39214k) {
                qg.i.a(this.f39204a, "Emitter loop stopping: empty limit reached.", new Object[0]);
                this.f39228y.compareAndSet(true, false);
                return;
            }
            this.f39226w = i10 + 1;
            String str = this.f39204a;
            qg.i.b(str, "Emitter database empty: " + this.f39226w, new Object[0]);
            try {
                this.f39219p.sleep((long) this.f39213j);
            } catch (InterruptedException e10) {
                String str2 = this.f39204a;
                qg.i.b(str2, "Emitter thread sleep interrupted: " + e10.toString(), new Object[0]);
            }
            e(h());
        } else {
            this.f39226w = 0;
            List<j> a10 = dVar.a(f(this.f39225v.c(this.f39215l), dVar.getHttpMethod()));
            qg.i.j(this.f39204a, "Processing emitter results.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (j next : a10) {
                if (next.d()) {
                    arrayList.addAll(next.a());
                    i13 += next.a().size();
                } else if (next.e(this.f39227x.get())) {
                    i11 += next.a().size();
                    qg.i.b(this.f39204a, "Request sending failed but we will retry later.", new Object[0]);
                } else {
                    i12 += next.a().size();
                    arrayList.addAll(next.a());
                    qg.i.b(this.f39204a, String.format("Sending events to Collector failed with status %d. Events will be dropped.", new Object[]{Integer.valueOf(next.b())}), new Object[0]);
                }
            }
            this.f39225v.a(arrayList);
            int i14 = i12 + i11;
            qg.i.a(this.f39204a, "Success Count: %s", Integer.valueOf(i13));
            qg.i.a(this.f39204a, "Failure Count: %s", Integer.valueOf(i14));
            i iVar = this.f39206c;
            if (iVar != null) {
                if (i14 != 0) {
                    iVar.a(i13, i14);
                } else {
                    iVar.b(i13);
                }
            }
            if (i11 <= 0 || i13 != 0) {
                e(h());
                return;
            }
            if (rg.d.k(this.f39205b)) {
                qg.i.b(this.f39204a, "Ensure collector path is valid: %s", dVar.getUri());
            }
            qg.i.b(this.f39204a, "Emitter loop stopping: failures.", new Object[0]);
            this.f39228y.compareAndSet(true, false);
        }
    }

    private boolean i(@NonNull tg.a aVar, long j10, @NonNull List<tg.a> list) {
        int i10;
        long a10 = aVar.a();
        for (tg.a a11 : list) {
            a10 += a11.a();
        }
        if (list.size() > 0) {
            i10 = list.size() + 88;
        } else {
            i10 = 0;
        }
        if (a10 + ((long) i10) > j10) {
            return true;
        }
        return false;
    }

    private boolean j(@NonNull tg.a aVar, @NonNull List<tg.a> list, sg.c cVar) {
        long j10;
        if (cVar == sg.c.GET) {
            j10 = this.f39216m;
        } else {
            j10 = this.f39217n;
        }
        return i(aVar, j10, list);
    }

    private boolean k(@NonNull tg.a aVar, sg.c cVar) {
        return j(aVar, new ArrayList(), cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(tg.a aVar) {
        this.f39225v.b(aVar);
        if (this.f39228y.compareAndSet(false, true)) {
            try {
                e(h());
            } catch (Throwable th2) {
                this.f39228y.set(false);
                qg.i.b(this.f39204a, "Received error during emission process: %s", th2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (this.f39228y.compareAndSet(false, true)) {
            try {
                e(h());
            } catch (Throwable th2) {
                this.f39228y.set(false);
                qg.i.b(this.f39204a, "Received error during emission process: %s", th2);
            }
        }
    }

    private void q(@NonNull d dVar) {
        this.f39224u.set(dVar);
    }

    public void c(@NonNull tg.a aVar) {
        h.d(this.f39204a, new b(this, aVar));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public List<h> f(@NonNull List<b> list, sg.c cVar) {
        ArrayList arrayList = new ArrayList();
        String h10 = rg.d.h();
        if (cVar == sg.c.GET) {
            for (b next : list) {
                tg.a aVar = next.f38462a;
                d(aVar, h10);
                arrayList.add(new h(aVar, next.f38463b, k(aVar, cVar)));
            }
        } else {
            int i10 = 0;
            while (i10 < list.size()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i11 = i10;
                while (i11 < this.f39208e.getCode() + i10 && i11 < list.size()) {
                    b bVar = list.get(i11);
                    tg.a aVar2 = bVar.f38462a;
                    Long valueOf = Long.valueOf(bVar.f38463b);
                    d(aVar2, h10);
                    if (k(aVar2, cVar)) {
                        arrayList.add(new h(aVar2, valueOf.longValue(), true));
                    } else if (j(aVar2, arrayList3, cVar)) {
                        arrayList.add(new h(arrayList3, arrayList2));
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        arrayList4.add(aVar2);
                        arrayList5.add(valueOf);
                        ArrayList arrayList6 = arrayList5;
                        arrayList3 = arrayList4;
                        arrayList2 = arrayList6;
                    } else {
                        arrayList3.add(aVar2);
                        arrayList2.add(valueOf);
                    }
                    i11++;
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.add(new h(arrayList3, arrayList2));
                }
                i10 += this.f39208e.getCode();
            }
        }
        return arrayList;
    }

    public void g() {
        h.d(this.f39204a, new a(this));
    }

    @Nullable
    public d h() {
        return this.f39224u.get();
    }

    public void n() {
        this.f39229z.set(true);
    }

    public void o(@Nullable Map<Integer, Boolean> map) {
        AtomicReference<Map<Integer, Boolean>> atomicReference = this.f39227x;
        if (map == null) {
            map = new HashMap<>();
        }
        atomicReference.set(map);
    }

    public void p(@NonNull String str) {
        this.f39212i = str;
        if (this.f39225v == null) {
            this.f39225v = new mg.c(this.f39205b, str);
        }
    }

    public void r() {
        s(0);
    }

    public boolean s(long j10) {
        qg.i.a(this.f39204a, "Shutting down emitter.", new Object[0]);
        this.f39228y.compareAndSet(true, false);
        ExecutorService k10 = h.k();
        if (k10 == null || j10 <= 0) {
            return true;
        }
        try {
            boolean awaitTermination = k10.awaitTermination(j10, TimeUnit.SECONDS);
            String str = this.f39204a;
            qg.i.a(str, "Executor is terminated: " + awaitTermination, new Object[0]);
            return awaitTermination;
        } catch (InterruptedException e10) {
            String str2 = this.f39204a;
            qg.i.b(str2, "Executor termination is interrupted: " + e10.getMessage(), new Object[0]);
            return false;
        }
    }
}
