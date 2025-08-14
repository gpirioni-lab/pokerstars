package vf;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.pokerstars.mf.a3;
import com.pokerstars.mppoker.BuyInProvider;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.VectorUInt32;
import com.pokerstars.mpsrv.Configuration;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class j extends ListProvider {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f40205p = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final AtomicLong f40206q = new AtomicLong();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final b f40207a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f40208b;

    /* renamed from: c  reason: collision with root package name */
    private int f40209c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public long f40210d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public n f40211e;

    /* renamed from: f  reason: collision with root package name */
    private long f40212f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public Set<Integer> f40213g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f40214h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public Set<Integer> f40215i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f40216j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40217k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final List<f> f40218l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final kotlin.reflect.g<Unit> f40219m;

    /* renamed from: n  reason: collision with root package name */
    private Long f40220n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public ListProvider.Filter f40221o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface b {
        void a();

        void b(ListProvider.ItemListInfo itemListInfo);
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f40222l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(j jVar) {
            super(0);
            this.f40222l = jVar;
        }

        @NotNull
        public final String invoke() {
            n u10 = this.f40222l.u();
            return "clearItems data: " + u10;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Integer f40223l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Integer num) {
            super(0);
            this.f40223l = num;
        }

        @NotNull
        public final String invoke() {
            Integer num = this.f40223l;
            return "fetchItems limit: " + num;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f40224l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(int i10) {
            super(0);
            this.f40224l = i10;
        }

        @NotNull
        public final String invoke() {
            int i10 = this.f40224l;
            return "fetchPage pageSize: " + i10;
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f40225l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Error f40226m;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f40227l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Error error) {
                super(0);
                this.f40227l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f40227l;
                return "onItemOpenError error: " + error;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(j jVar, Error error) {
            super(0);
            this.f40225l = jVar;
            this.f40226m = error;
        }

        public final void invoke() {
            a3.v(a3.f30956a, this.f40225l, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(this.f40226m), 6, (Object) null);
            this.f40225l.f40210d = 0;
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f40228l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f40229m;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ long f40230l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(long j10) {
                super(0);
                this.f40230l = j10;
            }

            @NotNull
            public final String invoke() {
                long j10 = this.f40230l;
                return "onItemOpened requestId: " + j10;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(j jVar, long j10) {
            super(0);
            this.f40228l = jVar;
            this.f40229m = j10;
        }

        public final void invoke() {
            a3.v(a3.f30956a, this.f40228l, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(this.f40229m), 6, (Object) null);
            this.f40228l.f40210d = 0;
        }
    }

    static final class h extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f40231l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ long f40232m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ ListProvider.ItemListInfo f40233n;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ j f40234l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(j jVar) {
                super(0);
                this.f40234l = jVar;
            }

            @NotNull
            public final String invoke() {
                long itemsCount = this.f40234l.getItemsCount();
                long totalCount = this.f40234l.getTotalCount();
                return "onItemsReloaded itemsCount: " + itemsCount + ", totalCount: " + totalCount;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(j jVar, long j10, ListProvider.ItemListInfo itemListInfo) {
            super(0);
            this.f40231l = jVar;
            this.f40232m = j10;
            this.f40233n = itemListInfo;
        }

        public final void invoke() {
            j jVar = this.f40231l;
            long j10 = this.f40232m;
            ListProvider.ItemListInfo itemListInfo = this.f40233n;
            synchronized (jVar) {
                a3.v(a3.f30956a, jVar, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(jVar), 6, (Object) null);
                if (jVar.f40210d == j10 || j10 == 0) {
                    jVar.f40218l.clear();
                    jVar.f40216j = jVar.f40216j + 1;
                    jVar.f40213g.clear();
                    jVar.f40215i.clear();
                    jVar.f40211e = new n(itemListInfo);
                    jVar.f40207a.b(itemListInfo);
                    long itemsCount = jVar.getItemsCount();
                    for (long j11 = 0; j11 < itemsCount; j11++) {
                        jVar.f40218l.add(jVar.r(j11));
                    }
                    jVar.f40210d = 0;
                    jVar.v(true);
                    ListProvider.Filter k10 = jVar.f40221o;
                    if (k10 != null) {
                        jVar.f40221o = null;
                        jVar.s(Integer.valueOf(jVar.f40208b), k10);
                    }
                }
                Unit unit = Unit.f39065a;
            }
        }
    }

    static final class i extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ VectorUInt32 f40235l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ j f40236m;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f40237l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str) {
                super(0);
                this.f40237l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f40237l;
                return "onItemsUpdated indices: (" + str + ")";
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(VectorUInt32 vectorUInt32, j jVar) {
            super(0);
            this.f40235l = vectorUInt32;
            this.f40236m = jVar;
        }

        public final void invoke() {
            if (a3.f30957b) {
                a3.v(a3.f30956a, this.f40236m, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(TextUtils.join(", ", this.f40235l)), 6, (Object) null);
            }
            j jVar = this.f40236m;
            VectorUInt32<Long> vectorUInt32 = this.f40235l;
            synchronized (jVar) {
                jVar.f40211e = new n(jVar.getItemListInfo());
                Iterator it = vectorUInt32.iterator();
                while (it.hasNext()) {
                    Long l10 = (Long) it.next();
                    if (((int) l10.longValue()) < jVar.f40218l.size()) {
                        jVar.f40218l.set((int) l10.longValue(), jVar.r(l10.longValue()));
                    }
                }
                for (Long longValue : vectorUInt32) {
                    jVar.f40213g.add(Integer.valueOf((int) longValue.longValue()));
                }
                jVar.v(false);
                Unit unit = Unit.f39065a;
            }
        }
    }

    /* renamed from: vf.j$j  reason: collision with other inner class name */
    static final class C0701j extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f40238l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Throwable f40239m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0701j(Function0<Unit> function0, Throwable th2) {
            super(0);
            this.f40238l = function0;
            this.f40239m = th2;
        }

        @NotNull
        public final String invoke() {
            Method enclosingMethod = this.f40238l.getClass().getEnclosingMethod();
            String name = enclosingMethod != null ? enclosingMethod.getName() : null;
            if (name == null) {
                name = "";
            }
            Throwable th2 = this.f40239m;
            return name + " Exception: " + th2;
        }
    }

    /* access modifiers changed from: private */
    public static final void A(kotlin.reflect.g gVar) {
        ((Function0) gVar).invoke();
    }

    /* access modifiers changed from: private */
    public final f r(long j10) {
        f fVar = new f(f40206q.incrementAndGet(), getGameItem(j10), (BuyInProvider) null, 4, (DefaultConstructorMarker) null);
        y(fVar);
        return fVar;
    }

    private final void t(int i10, ListProvider.Filter filter) {
        long j10;
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(i10), 6, (Object) null);
        this.f40209c = i10;
        long j11 = (long) i10;
        if (filter != null) {
            j10 = requestItems(j11, filter);
        } else {
            j10 = requestItems(j11);
        }
        this.f40210d = j10;
    }

    /* access modifiers changed from: private */
    public final void v(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z10 || this.f40212f + 1000 < currentTimeMillis) {
            this.f40212f = currentTimeMillis;
            synchronized (this) {
                if (this.f40213g.size() > 0) {
                    this.f40215i = this.f40213g;
                    this.f40213g = new LinkedHashSet();
                    this.f40216j++;
                    z10 = true;
                }
                Unit unit = Unit.f39065a;
            }
            if (z10) {
                this.f40207a.a();
            }
        } else if (!this.f40214h) {
            this.f40214h = true;
            f0.M.postDelayed(new g(this), 1001);
        }
    }

    /* access modifiers changed from: private */
    public static final void w(j jVar) {
        jVar.v(false);
        jVar.f40214h = false;
    }

    private final void x(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th2) {
            a3.F(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0701j(function0, th2), 6, (Object) null);
        }
    }

    private final void y(f fVar) {
        if (0 < fVar.O()) {
            long max = Math.max(fVar.O(), fVar.t()) - Configuration.getServerTime();
            long uptimeMillis = SystemClock.uptimeMillis();
            long j10 = (((long) 1000) * (max + ((long) 10))) + uptimeMillis;
            Long l10 = this.f40220n;
            if (uptimeMillis >= j10) {
                return;
            }
            if (l10 == null || j10 < l10.longValue()) {
                this.f40220n = Long.valueOf(j10);
                Handler handler = f0.M;
                handler.removeCallbacks(new h(this.f40219m));
                handler.postAtTime(new i(this.f40219m), j10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void z(kotlin.reflect.g gVar) {
        ((Function0) gVar).invoke();
    }

    public void clearItems() {
        if (!this.f40217k) {
            super.clearItems();
        }
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(this), 6, (Object) null);
        this.f40220n = null;
        if (this.f40211e != null) {
            this.f40211e = null;
            this.f40207a.b((ListProvider.ItemListInfo) null);
        }
    }

    public void delete() {
        super.delete();
        this.f40217k = true;
    }

    public void onItemOpenError(@NotNull Error error) {
        x(new f(this, error));
    }

    public void onItemOpened(long j10) {
        x(new g(this, j10));
    }

    public void onItemsReloaded(long j10, @NotNull ListProvider.ItemListInfo itemListInfo) {
        x(new h(this, j10, itemListInfo));
    }

    public void onItemsUpdated(@NotNull VectorUInt32 vectorUInt32) {
        x(new i(vectorUInt32, this));
    }

    public final synchronized void s(Integer num, ListProvider.Filter filter) {
        a3.v(a3.f30956a, this, com.pokerstars.mf.f.POKER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(num), 6, (Object) null);
        if (num != null) {
            this.f40208b = Math.max(this.f40208b, num.intValue());
        }
        if (this.f40210d != 0) {
            this.f40221o = filter;
        } else if (this.f40208b == 0 || this.f40218l.size() < this.f40208b || this.f40211e == null) {
            t(this.f40208b, filter);
        }
    }

    public final n u() {
        return this.f40211e;
    }
}
