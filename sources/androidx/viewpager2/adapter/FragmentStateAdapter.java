package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.i;
import androidx.core.view.n0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class FragmentStateAdapter extends RecyclerView.h<a> implements b {

    /* renamed from: f  reason: collision with root package name */
    final m f7218f;

    /* renamed from: g  reason: collision with root package name */
    final FragmentManager f7219g;

    /* renamed from: h  reason: collision with root package name */
    final androidx.collection.d<Fragment> f7220h;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.collection.d<Fragment.n> f7221i;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.collection.d<Integer> f7222j;

    /* renamed from: k  reason: collision with root package name */
    private FragmentMaxLifecycleEnforcer f7223k;

    /* renamed from: l  reason: collision with root package name */
    d f7224l;

    /* renamed from: m  reason: collision with root package name */
    boolean f7225m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f7226n;

    class FragmentMaxLifecycleEnforcer {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager2.i f7232a;

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView.j f7233b;

        /* renamed from: c  reason: collision with root package name */
        private s f7234c;

        /* renamed from: d  reason: collision with root package name */
        private ViewPager2 f7235d;

        /* renamed from: e  reason: collision with root package name */
        private long f7236e = -1;

        class a extends ViewPager2.i {
            a() {
            }

            public void onPageScrollStateChanged(int i10) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            public void onPageSelected(int i10) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        class b extends c {
            b() {
                super();
            }

            public void onChanged() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        FragmentMaxLifecycleEnforcer() {
        }

        @NonNull
        private ViewPager2 a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull RecyclerView recyclerView) {
            this.f7235d = a(recyclerView);
            a aVar = new a();
            this.f7232a = aVar;
            this.f7235d.g(aVar);
            b bVar = new b();
            this.f7233b = bVar;
            FragmentStateAdapter.this.registerAdapterDataObserver(bVar);
            AnonymousClass3 r22 = new s() {
                public void k(@NonNull v vVar, @NonNull m.a aVar) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.f7234c = r22;
            FragmentStateAdapter.this.f7218f.a(r22);
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull RecyclerView recyclerView) {
            a(recyclerView).n(this.f7232a);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.f7233b);
            FragmentStateAdapter.this.f7218f.d(this.f7234c);
            this.f7235d = null;
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            int currentItem;
            Fragment h10;
            boolean z11;
            if (!FragmentStateAdapter.this.X() && this.f7235d.getScrollState() == 0 && !FragmentStateAdapter.this.f7220h.k() && FragmentStateAdapter.this.getItemCount() != 0 && (currentItem = this.f7235d.getCurrentItem()) < FragmentStateAdapter.this.getItemCount()) {
                long itemId = FragmentStateAdapter.this.getItemId(currentItem);
                if ((itemId != this.f7236e || z10) && (h10 = FragmentStateAdapter.this.f7220h.h(itemId)) != null && h10.isAdded()) {
                    this.f7236e = itemId;
                    s0 q10 = FragmentStateAdapter.this.f7219g.q();
                    Fragment fragment = null;
                    ArrayList<List> arrayList = new ArrayList<>();
                    for (int i10 = 0; i10 < FragmentStateAdapter.this.f7220h.p(); i10++) {
                        long l10 = FragmentStateAdapter.this.f7220h.l(i10);
                        Fragment q11 = FragmentStateAdapter.this.f7220h.q(i10);
                        if (q11.isAdded()) {
                            if (l10 != this.f7236e) {
                                m.b bVar = m.b.STARTED;
                                q10.u(q11, bVar);
                                arrayList.add(FragmentStateAdapter.this.f7224l.a(q11, bVar));
                            } else {
                                fragment = q11;
                            }
                            if (l10 == this.f7236e) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            q11.setMenuVisibility(z11);
                        }
                    }
                    if (fragment != null) {
                        m.b bVar2 = m.b.RESUMED;
                        q10.u(fragment, bVar2);
                        arrayList.add(FragmentStateAdapter.this.f7224l.a(fragment, bVar2));
                    }
                    if (!q10.o()) {
                        q10.k();
                        Collections.reverse(arrayList);
                        for (List b10 : arrayList) {
                            FragmentStateAdapter.this.f7224l.b(b10);
                        }
                    }
                }
            }
        }
    }

    class a extends FragmentManager.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f7241a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f7242b;

        a(Fragment fragment, FrameLayout frameLayout) {
            this.f7241a = fragment;
            this.f7242b = frameLayout;
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
            if (fragment == this.f7241a) {
                fragmentManager.J1(this);
                FragmentStateAdapter.this.E(view, this.f7242b);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.f7225m = false;
            fragmentStateAdapter.J();
        }
    }

    private static abstract class c extends RecyclerView.j {
        private c() {
        }

        public abstract void onChanged();

        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        public final void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            onChanged();
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        private List<e> f7245a = new CopyOnWriteArrayList();

        d() {
        }

        public List<e.b> a(Fragment fragment, m.b bVar) {
            ArrayList arrayList = new ArrayList();
            for (e a10 : this.f7245a) {
                arrayList.add(a10.a(fragment, bVar));
            }
            return arrayList;
        }

        public void b(List<e.b> list) {
            for (e.b a10 : list) {
                a10.a();
            }
        }

        public List<e.b> c(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            for (e b10 : this.f7245a) {
                arrayList.add(b10.b(fragment));
            }
            return arrayList;
        }

        public List<e.b> d(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            for (e c10 : this.f7245a) {
                arrayList.add(c10.c(fragment));
            }
            return arrayList;
        }

        public List<e.b> e(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            for (e d10 : this.f7245a) {
                arrayList.add(d10.d(fragment));
            }
            return arrayList;
        }
    }

    public static abstract class e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private static final b f7246a = new a();

        class a implements b {
            a() {
            }

            public void a() {
            }
        }

        public interface b {
            void a();
        }

        @NonNull
        public b a(@NonNull Fragment fragment, @NonNull m.b bVar) {
            return f7246a;
        }

        @NonNull
        public b b(@NonNull Fragment fragment) {
            return f7246a;
        }

        @NonNull
        public b c(@NonNull Fragment fragment) {
            return f7246a;
        }

        @NonNull
        public b d(@NonNull Fragment fragment) {
            return f7246a;
        }
    }

    public FragmentStateAdapter(@NonNull Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    @NonNull
    private static String H(@NonNull String str, long j10) {
        return str + j10;
    }

    private void I(int i10) {
        long itemId = getItemId(i10);
        if (!this.f7220h.e(itemId)) {
            Fragment G = G(i10);
            G.setInitialSavedState(this.f7221i.h(itemId));
            this.f7220h.m(itemId, G);
        }
    }

    private boolean K(long j10) {
        View view;
        if (this.f7222j.e(j10)) {
            return true;
        }
        Fragment h10 = this.f7220h.h(j10);
        if (h10 == null || (view = h10.getView()) == null || view.getParent() == null) {
            return false;
        }
        return true;
    }

    private static boolean L(@NonNull String str, @NonNull String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long M(int i10) {
        Long l10 = null;
        for (int i11 = 0; i11 < this.f7222j.p(); i11++) {
            if (this.f7222j.q(i11).intValue() == i10) {
                if (l10 == null) {
                    l10 = Long.valueOf(this.f7222j.l(i11));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l10;
    }

    private static long S(@NonNull String str, @NonNull String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void U(long j10) {
        ViewParent parent;
        Fragment h10 = this.f7220h.h(j10);
        if (h10 != null) {
            if (!(h10.getView() == null || (parent = h10.getView().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!F(j10)) {
                this.f7221i.n(j10);
            }
            if (!h10.isAdded()) {
                this.f7220h.n(j10);
            } else if (X()) {
                this.f7226n = true;
            } else {
                if (h10.isAdded() && F(j10)) {
                    List<e.b> e10 = this.f7224l.e(h10);
                    Fragment.n y12 = this.f7219g.y1(h10);
                    this.f7224l.b(e10);
                    this.f7221i.m(j10, y12);
                }
                List<e.b> d10 = this.f7224l.d(h10);
                try {
                    this.f7219g.q().p(h10).k();
                    this.f7220h.n(j10);
                } finally {
                    this.f7224l.b(d10);
                }
            }
        }
    }

    private void V() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final b bVar = new b();
        this.f7218f.a(new s() {
            public void k(@NonNull v vVar, @NonNull m.a aVar) {
                if (aVar == m.a.ON_DESTROY) {
                    handler.removeCallbacks(bVar);
                    vVar.getLifecycle().d(this);
                }
            }
        });
        handler.postDelayed(bVar, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
    }

    private void W(Fragment fragment, @NonNull FrameLayout frameLayout) {
        this.f7219g.q1(new a(fragment, frameLayout), false);
    }

    /* access modifiers changed from: package-private */
    public void E(@NonNull View view, @NonNull FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public boolean F(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    @NonNull
    public abstract Fragment G(int i10);

    /* access modifiers changed from: package-private */
    public void J() {
        if (this.f7226n && !X()) {
            androidx.collection.b<Long> bVar = new androidx.collection.b<>();
            for (int i10 = 0; i10 < this.f7220h.p(); i10++) {
                long l10 = this.f7220h.l(i10);
                if (!F(l10)) {
                    bVar.add(Long.valueOf(l10));
                    this.f7222j.n(l10);
                }
            }
            if (!this.f7225m) {
                this.f7226n = false;
                for (int i11 = 0; i11 < this.f7220h.p(); i11++) {
                    long l11 = this.f7220h.l(i11);
                    if (!K(l11)) {
                        bVar.add(Long.valueOf(l11));
                    }
                }
            }
            for (Long longValue : bVar) {
                U(longValue.longValue());
            }
        }
    }

    /* renamed from: N */
    public final void onBindViewHolder(@NonNull a aVar, int i10) {
        long itemId = aVar.getItemId();
        int id2 = aVar.n().getId();
        Long M = M(id2);
        if (!(M == null || M.longValue() == itemId)) {
            U(M.longValue());
            this.f7222j.n(M.longValue());
        }
        this.f7222j.m(itemId, Integer.valueOf(id2));
        I(i10);
        if (n0.Y(aVar.n())) {
            T(aVar);
        }
        J();
    }

    @NonNull
    /* renamed from: O */
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return a.m(viewGroup);
    }

    /* renamed from: P */
    public final boolean onFailedToRecycleView(@NonNull a aVar) {
        return true;
    }

    /* renamed from: Q */
    public final void onViewAttachedToWindow(@NonNull a aVar) {
        T(aVar);
        J();
    }

    /* renamed from: R */
    public final void onViewRecycled(@NonNull a aVar) {
        Long M = M(aVar.n().getId());
        if (M != null) {
            U(M.longValue());
            this.f7222j.n(M.longValue());
        }
    }

    /* access modifiers changed from: package-private */
    public void T(@NonNull final a aVar) {
        Fragment h10 = this.f7220h.h(aVar.getItemId());
        if (h10 != null) {
            FrameLayout n10 = aVar.n();
            View view = h10.getView();
            if (!h10.isAdded() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (h10.isAdded() && view == null) {
                W(h10, n10);
            } else if (!h10.isAdded() || view.getParent() == null) {
                if (h10.isAdded()) {
                    E(view, n10);
                } else if (!X()) {
                    W(h10, n10);
                    List<e.b> c10 = this.f7224l.c(h10);
                    try {
                        h10.setMenuVisibility(false);
                        s0 q10 = this.f7219g.q();
                        q10.e(h10, "f" + aVar.getItemId()).u(h10, m.b.STARTED).k();
                        this.f7223k.d(false);
                    } finally {
                        this.f7224l.b(c10);
                    }
                } else if (!this.f7219g.N0()) {
                    this.f7218f.a(new s() {
                        public void k(@NonNull v vVar, @NonNull m.a aVar) {
                            if (!FragmentStateAdapter.this.X()) {
                                vVar.getLifecycle().d(this);
                                if (n0.Y(aVar.n())) {
                                    FragmentStateAdapter.this.T(aVar);
                                }
                            }
                        }
                    });
                }
            } else if (view.getParent() != n10) {
                E(view, n10);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    /* access modifiers changed from: package-private */
    public boolean X() {
        return this.f7219g.V0();
    }

    @NonNull
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.f7220h.p() + this.f7221i.p());
        for (int i10 = 0; i10 < this.f7220h.p(); i10++) {
            long l10 = this.f7220h.l(i10);
            Fragment h10 = this.f7220h.h(l10);
            if (h10 != null && h10.isAdded()) {
                this.f7219g.p1(bundle, H("f#", l10), h10);
            }
        }
        for (int i11 = 0; i11 < this.f7221i.p(); i11++) {
            long l11 = this.f7221i.l(i11);
            if (F(l11)) {
                bundle.putParcelable(H("s#", l11), this.f7221i.h(l11));
            }
        }
        return bundle;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        boolean z10;
        if (this.f7223k == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.a(z10);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f7223k = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f7223k.c(recyclerView);
        this.f7223k = null;
    }

    public final void q(@NonNull Parcelable parcelable) {
        if (!this.f7221i.k() || !this.f7220h.k()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String next : bundle.keySet()) {
            if (L(next, "f#")) {
                this.f7220h.m(S(next, "f#"), this.f7219g.x0(bundle, next));
            } else if (L(next, "s#")) {
                long S = S(next, "s#");
                Fragment.n nVar = (Fragment.n) bundle.getParcelable(next);
                if (F(S)) {
                    this.f7221i.m(S, nVar);
                }
            } else {
                throw new IllegalArgumentException("Unexpected key in savedState: " + next);
            }
        }
        if (!this.f7220h.k()) {
            this.f7226n = true;
            this.f7225m = true;
            J();
            V();
        }
    }

    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public FragmentStateAdapter(@NonNull FragmentManager fragmentManager, @NonNull m mVar) {
        this.f7220h = new androidx.collection.d<>();
        this.f7221i = new androidx.collection.d<>();
        this.f7222j = new androidx.collection.d<>();
        this.f7224l = new d();
        this.f7225m = false;
        this.f7226n = false;
        this.f7219g = fragmentManager;
        this.f7218f = mVar;
        super.setHasStableIds(true);
    }
}
