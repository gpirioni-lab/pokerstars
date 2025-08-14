package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import androidx.viewpager.widget.a;
import java.util.ArrayList;

@Deprecated
public abstract class q0 extends a {

    /* renamed from: c  reason: collision with root package name */
    private final FragmentManager f5753c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5754d;

    /* renamed from: e  reason: collision with root package name */
    private s0 f5755e = null;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<Fragment.n> f5756f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<Fragment> f5757g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private Fragment f5758h = null;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5759i;

    public q0(@NonNull FragmentManager fragmentManager, int i10) {
        this.f5753c = fragmentManager;
        this.f5754d = i10;
    }

    public void b(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment.n nVar;
        Fragment fragment = (Fragment) obj;
        if (this.f5755e == null) {
            this.f5755e = this.f5753c.q();
        }
        while (this.f5756f.size() <= i10) {
            this.f5756f.add((Object) null);
        }
        ArrayList<Fragment.n> arrayList = this.f5756f;
        if (fragment.isAdded()) {
            nVar = this.f5753c.y1(fragment);
        } else {
            nVar = null;
        }
        arrayList.set(i10, nVar);
        this.f5757g.set(i10, (Object) null);
        this.f5755e.p(fragment);
        if (fragment.equals(this.f5758h)) {
            this.f5758h = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public void d(@NonNull ViewGroup viewGroup) {
        s0 s0Var = this.f5755e;
        if (s0Var != null) {
            if (!this.f5759i) {
                try {
                    this.f5759i = true;
                    s0Var.l();
                    this.f5759i = false;
                } catch (Throwable th2) {
                    this.f5759i = false;
                    throw th2;
                }
            }
            this.f5755e = null;
        }
    }

    @NonNull
    public Object i(@NonNull ViewGroup viewGroup, int i10) {
        Fragment.n nVar;
        Fragment fragment;
        if (this.f5757g.size() > i10 && (fragment = this.f5757g.get(i10)) != null) {
            return fragment;
        }
        if (this.f5755e == null) {
            this.f5755e = this.f5753c.q();
        }
        Fragment u10 = u(i10);
        if (this.f5756f.size() > i10 && (nVar = this.f5756f.get(i10)) != null) {
            u10.setInitialSavedState(nVar);
        }
        while (this.f5757g.size() <= i10) {
            this.f5757g.add((Object) null);
        }
        u10.setMenuVisibility(false);
        if (this.f5754d == 0) {
            u10.setUserVisibleHint(false);
        }
        this.f5757g.set(i10, u10);
        this.f5755e.b(viewGroup.getId(), u10);
        if (this.f5754d == 1) {
            this.f5755e.u(u10, m.b.STARTED);
        }
        return u10;
    }

    public boolean j(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    public void m(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f5756f.clear();
            this.f5757g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f5756f.add((Fragment.n) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment x02 = this.f5753c.x0(bundle, str);
                    if (x02 != null) {
                        while (this.f5757g.size() <= parseInt) {
                            this.f5757g.add((Object) null);
                        }
                        x02.setMenuVisibility(false);
                        this.f5757g.set(parseInt, x02);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Nullable
    public Parcelable n() {
        Bundle bundle;
        if (this.f5756f.size() > 0) {
            bundle = new Bundle();
            Fragment.n[] nVarArr = new Fragment.n[this.f5756f.size()];
            this.f5756f.toArray(nVarArr);
            bundle.putParcelableArray("states", nVarArr);
        } else {
            bundle = null;
        }
        for (int i10 = 0; i10 < this.f5757g.size(); i10++) {
            Fragment fragment = this.f5757g.get(i10);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f5753c.p1(bundle, "f" + i10, fragment);
            }
        }
        return bundle;
    }

    public void p(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f5758h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f5754d == 1) {
                    if (this.f5755e == null) {
                        this.f5755e = this.f5753c.q();
                    }
                    this.f5755e.u(this.f5758h, m.b.STARTED);
                } else {
                    this.f5758h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f5754d == 1) {
                if (this.f5755e == null) {
                    this.f5755e = this.f5753c.q();
                }
                this.f5755e.u(fragment, m.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f5758h = fragment;
        }
    }

    public void s(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @NonNull
    public abstract Fragment u(int i10);
}
