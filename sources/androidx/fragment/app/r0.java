package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

class r0 {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Fragment> f5761a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, p0> f5762b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Bundle> f5763c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private k0 f5764d;

    r0() {
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull k0 k0Var) {
        this.f5764d = k0Var;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bundle B(@NonNull String str, @Nullable Bundle bundle) {
        if (bundle != null) {
            return this.f5763c.put(str, bundle);
        }
        return this.f5763c.remove(str);
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Fragment fragment) {
        if (!this.f5761a.contains(fragment)) {
            synchronized (this.f5761a) {
                this.f5761a.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f5762b.values().removeAll(Collections.singleton((Object) null));
    }

    /* access modifiers changed from: package-private */
    public boolean c(@NonNull String str) {
        return this.f5762b.get(str) != null;
    }

    /* access modifiers changed from: package-private */
    public void d(int i10) {
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                next.t(i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        String str2 = str + "    ";
        if (!this.f5762b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (p0 next : this.f5762b.values()) {
                printWriter.print(str);
                if (next != null) {
                    Fragment k10 = next.k();
                    printWriter.println(k10);
                    k10.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f5761a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f5761a.get(i10).toString());
            }
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment f(@NonNull String str) {
        p0 p0Var = this.f5762b.get(str);
        if (p0Var != null) {
            return p0Var.k();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment g(int i10) {
        for (int size = this.f5761a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f5761a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                if (k10.mFragmentId == i10) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment h(@Nullable String str) {
        if (str != null) {
            for (int size = this.f5761a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f5761a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                if (str.equals(k10.mTag)) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment i(@NonNull String str) {
        Fragment findFragmentByWho;
        for (p0 next : this.f5762b.values()) {
            if (next != null && (findFragmentByWho = next.k().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int j(@NonNull Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f5761a.indexOf(fragment);
        for (int i10 = indexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f5761a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f5761a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f5761a.get(indexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<p0> k() {
        ArrayList arrayList = new ArrayList();
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                arrayList.add(next.k());
            } else {
                arrayList.add((Object) null);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public HashMap<String, Bundle> m() {
        return this.f5763c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public p0 n(@NonNull String str) {
        return this.f5762b.get(str);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> o() {
        ArrayList arrayList;
        if (this.f5761a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f5761a) {
            arrayList = new ArrayList(this.f5761a);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public k0 p() {
        return this.f5764d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bundle q(@NonNull String str) {
        return this.f5763c.get(str);
    }

    /* access modifiers changed from: package-private */
    public void r(@NonNull p0 p0Var) {
        Fragment k10 = p0Var.k();
        if (!c(k10.mWho)) {
            this.f5762b.put(k10.mWho, p0Var);
            if (k10.mRetainInstanceChangedWhileDetached) {
                if (k10.mRetainInstance) {
                    this.f5764d.a(k10);
                } else {
                    this.f5764d.E(k10);
                }
                k10.mRetainInstanceChangedWhileDetached = false;
            }
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + k10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull p0 p0Var) {
        Fragment k10 = p0Var.k();
        if (k10.mRetainInstance) {
            this.f5764d.E(k10);
        }
        if (this.f5762b.get(k10.mWho) == p0Var && this.f5762b.put(k10.mWho, (Object) null) != null && FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k10);
        }
    }

    /* access modifiers changed from: package-private */
    public void t() {
        boolean z10;
        Iterator<Fragment> it = this.f5761a.iterator();
        while (it.hasNext()) {
            p0 p0Var = this.f5762b.get(it.next().mWho);
            if (p0Var != null) {
                p0Var.m();
            }
        }
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                next.m();
                Fragment k10 = next.k();
                if (!k10.mRemoving || k10.isInBackStack()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    if (k10.mBeingSaved && !this.f5763c.containsKey(k10.mWho)) {
                        B(k10.mWho, next.r());
                    }
                    s(next);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void u(@NonNull Fragment fragment) {
        synchronized (this.f5761a) {
            this.f5761a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* access modifiers changed from: package-private */
    public void v() {
        this.f5762b.clear();
    }

    /* access modifiers changed from: package-private */
    public void w(@Nullable List<String> list) {
        this.f5761a.clear();
        if (list != null) {
            for (String next : list) {
                Fragment f10 = f(next);
                if (f10 != null) {
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + next + "): " + f10);
                    }
                    a(f10);
                } else {
                    throw new IllegalStateException("No instantiated fragment for (" + next + ")");
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void x(@NonNull HashMap<String, Bundle> hashMap) {
        this.f5763c.clear();
        this.f5763c.putAll(hashMap);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f5762b.size());
        for (p0 next : this.f5762b.values()) {
            if (next != null) {
                Fragment k10 = next.k();
                B(k10.mWho, next.r());
                arrayList.add(k10.mWho);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k10 + ": " + k10.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ArrayList<String> z() {
        synchronized (this.f5761a) {
            if (this.f5761a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f5761a.size());
            Iterator<Fragment> it = this.f5761a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (FragmentManager.O0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
