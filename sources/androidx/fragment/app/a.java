package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import androidx.lifecycle.m;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.PrintWriter;
import java.util.ArrayList;

final class a extends s0 implements FragmentManager.o {

    /* renamed from: t  reason: collision with root package name */
    final FragmentManager f5636t;

    /* renamed from: u  reason: collision with root package name */
    boolean f5637u;

    /* renamed from: v  reason: collision with root package name */
    int f5638v;

    /* renamed from: w  reason: collision with root package name */
    boolean f5639w;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    a(@androidx.annotation.NonNull androidx.fragment.app.FragmentManager r3) {
        /*
            r2 = this;
            androidx.fragment.app.w r0 = r3.z0()
            androidx.fragment.app.x r1 = r3.B0()
            if (r1 == 0) goto L_0x0017
            androidx.fragment.app.x r1 = r3.B0()
            android.content.Context r1 = r1.f()
            java.lang.ClassLoader r1 = r1.getClassLoader()
            goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            r2.<init>(r0, r1)
            r0 = -1
            r2.f5638v = r0
            r0 = 0
            r2.f5639w = r0
            r2.f5636t = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.<init>(androidx.fragment.app.FragmentManager):void");
    }

    public void A(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5776k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5638v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5637u);
            if (this.f5773h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5773h));
            }
            if (!(this.f5769d == 0 && this.f5770e == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5769d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5770e));
            }
            if (!(this.f5771f == 0 && this.f5772g == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5771f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5772g));
            }
            if (!(this.f5777l == 0 && this.f5778m == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5777l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5778m);
            }
            if (!(this.f5779n == 0 && this.f5780o == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5779n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5780o);
            }
        }
        if (!this.f5768c.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.f5768c.size();
            for (int i10 = 0; i10 < size; i10++) {
                s0.a aVar = this.f5768c.get(i10);
                switch (aVar.f5785a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + aVar.f5785a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                printWriter.println(aVar.f5786b);
                if (z10) {
                    if (!(aVar.f5788d == 0 && aVar.f5789e == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5788d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5789e));
                    }
                    if (aVar.f5790f != 0 || aVar.f5791g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(aVar.f5790f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(aVar.f5791g));
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void B() {
        int size = this.f5768c.size();
        for (int i10 = 0; i10 < size; i10++) {
            s0.a aVar = this.f5768c.get(i10);
            Fragment fragment = aVar.f5786b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5639w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f5773h);
                fragment.setSharedElementNames(this.f5781p, this.f5782q);
            }
            switch (aVar.f5785a) {
                case 1:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, false);
                    this.f5636t.j(fragment);
                    break;
                case 3:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.r1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.L0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, false);
                    this.f5636t.G1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, false);
                    this.f5636t.p(fragment);
                    break;
                case 8:
                    this.f5636t.E1(fragment);
                    break;
                case 9:
                    this.f5636t.E1((Fragment) null);
                    break;
                case 10:
                    this.f5636t.D1(fragment, aVar.f5793i);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f5785a);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void C() {
        for (int size = this.f5768c.size() - 1; size >= 0; size--) {
            s0.a aVar = this.f5768c.get(size);
            Fragment fragment = aVar.f5786b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5639w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.w1(this.f5773h));
                fragment.setSharedElementNames(this.f5782q, this.f5781p);
            }
            switch (aVar.f5785a) {
                case 1:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, true);
                    this.f5636t.r1(fragment);
                    break;
                case 3:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.G1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, true);
                    this.f5636t.L0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.p(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5788d, aVar.f5789e, aVar.f5790f, aVar.f5791g);
                    this.f5636t.A1(fragment, true);
                    this.f5636t.A(fragment);
                    break;
                case 8:
                    this.f5636t.E1((Fragment) null);
                    break;
                case 9:
                    this.f5636t.E1(fragment);
                    break;
                case 10:
                    this.f5636t.D1(fragment, aVar.f5792h);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f5785a);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Fragment D(ArrayList<Fragment> arrayList, Fragment fragment) {
        ArrayList<Fragment> arrayList2 = arrayList;
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f5768c.size()) {
            s0.a aVar = this.f5768c.get(i10);
            int i11 = aVar.f5785a;
            if (i11 != 1) {
                if (i11 == 2) {
                    Fragment fragment3 = aVar.f5786b;
                    int i12 = fragment3.mContainerId;
                    boolean z10 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList2.get(size);
                        if (fragment4.mContainerId == i12) {
                            if (fragment4 == fragment3) {
                                z10 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f5768c.add(i10, new s0.a(9, fragment4, true));
                                    i10++;
                                    fragment2 = null;
                                }
                                s0.a aVar2 = new s0.a(3, fragment4, true);
                                aVar2.f5788d = aVar.f5788d;
                                aVar2.f5790f = aVar.f5790f;
                                aVar2.f5789e = aVar.f5789e;
                                aVar2.f5791g = aVar.f5791g;
                                this.f5768c.add(i10, aVar2);
                                arrayList2.remove(fragment4);
                                i10++;
                            }
                        }
                    }
                    if (z10) {
                        this.f5768c.remove(i10);
                        i10--;
                    } else {
                        aVar.f5785a = 1;
                        aVar.f5787c = true;
                        arrayList2.add(fragment3);
                    }
                } else if (i11 == 3 || i11 == 6) {
                    arrayList2.remove(aVar.f5786b);
                    Fragment fragment5 = aVar.f5786b;
                    if (fragment5 == fragment2) {
                        this.f5768c.add(i10, new s0.a(9, fragment5));
                        i10++;
                        fragment2 = null;
                    }
                } else if (i11 != 7) {
                    if (i11 == 8) {
                        this.f5768c.add(i10, new s0.a(9, fragment2, true));
                        aVar.f5787c = true;
                        i10++;
                        fragment2 = aVar.f5786b;
                    }
                }
                i10++;
            }
            arrayList2.add(aVar.f5786b);
            i10++;
        }
        return fragment2;
    }

    @Nullable
    public String E() {
        return this.f5776k;
    }

    public void F() {
        if (this.f5784s != null) {
            for (int i10 = 0; i10 < this.f5784s.size(); i10++) {
                this.f5784s.get(i10).run();
            }
            this.f5784s = null;
        }
    }

    /* access modifiers changed from: package-private */
    public Fragment G(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f5768c.size() - 1; size >= 0; size--) {
            s0.a aVar = this.f5768c.get(size);
            int i10 = aVar.f5785a;
            if (i10 != 1) {
                if (i10 != 3) {
                    switch (i10) {
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f5786b;
                            break;
                        case 10:
                            aVar.f5793i = aVar.f5792h;
                            break;
                    }
                }
                arrayList.add(aVar.f5786b);
            }
            arrayList.remove(aVar.f5786b);
        }
        return fragment;
    }

    public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f5774i) {
            return true;
        }
        this.f5636t.i(this);
        return true;
    }

    public int i() {
        return y(false);
    }

    public int j() {
        return y(true);
    }

    public void k() {
        m();
        this.f5636t.f0(this, false);
    }

    public void l() {
        m();
        this.f5636t.f0(this, true);
    }

    /* access modifiers changed from: package-private */
    public void n(int i10, Fragment fragment, @Nullable String str, int i11) {
        super.n(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f5636t;
    }

    public boolean o() {
        return this.f5768c.isEmpty();
    }

    @NonNull
    public s0 p(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f5636t) {
            return super.p(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5638v >= 0) {
            sb2.append(" #");
            sb2.append(this.f5638v);
        }
        if (this.f5776k != null) {
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(this.f5776k);
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    @NonNull
    public s0 u(@NonNull Fragment fragment, @NonNull m.b bVar) {
        if (fragment.mFragmentManager != this.f5636t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f5636t);
        } else if (bVar == m.b.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        } else if (bVar != m.b.DESTROYED) {
            return super.u(fragment, bVar);
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    @NonNull
    public s0 w(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f5636t) {
            return super.w(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* access modifiers changed from: package-private */
    public void x(int i10) {
        if (this.f5774i) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f5768c.size();
            for (int i11 = 0; i11 < size; i11++) {
                s0.a aVar = this.f5768c.get(i11);
                Fragment fragment = aVar.f5786b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.O0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f5786b + " to " + aVar.f5786b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int y(boolean z10) {
        if (!this.f5637u) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new y0("FragmentManager"));
                z("  ", printWriter);
                printWriter.close();
            }
            this.f5637u = true;
            if (this.f5774i) {
                this.f5638v = this.f5636t.n();
            } else {
                this.f5638v = -1;
            }
            this.f5636t.c0(this, z10);
            return this.f5638v;
        }
        throw new IllegalStateException("commit already called");
    }

    public void z(String str, PrintWriter printWriter) {
        A(str, printWriter, true);
    }
}
