package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.e;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.f1;
import androidx.core.app.g1;
import androidx.core.app.i1;
import androidx.core.app.r;
import androidx.core.view.a0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import k2.d;

public abstract class FragmentManager {
    private static boolean S = false;
    private w A = new d();
    private d1 B = null;
    private d1 C = new e();
    private androidx.activity.result.c<Intent> D;
    private androidx.activity.result.c<androidx.activity.result.e> E;
    private androidx.activity.result.c<String[]> F;
    ArrayDeque<l> G = new ArrayDeque<>();
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList<a> M;
    private ArrayList<Boolean> N;
    private ArrayList<Fragment> O;
    private k0 P;
    private d.c Q;
    private Runnable R = new f();

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<o> f5570a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f5571b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final r0 f5572c = new r0();

    /* renamed from: d  reason: collision with root package name */
    ArrayList<a> f5573d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<Fragment> f5574e;

    /* renamed from: f  reason: collision with root package name */
    private final a0 f5575f = new a0(this);

    /* renamed from: g  reason: collision with root package name */
    private OnBackPressedDispatcher f5576g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.activity.l f5577h = new b(false);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f5578i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, c> f5579j = Collections.synchronizedMap(new HashMap());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Map<String, Bundle> f5580k = Collections.synchronizedMap(new HashMap());
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final Map<String, m> f5581l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<n> f5582m;

    /* renamed from: n  reason: collision with root package name */
    private final b0 f5583n = new b0(this);

    /* renamed from: o  reason: collision with root package name */
    private final CopyOnWriteArrayList<l0> f5584o = new CopyOnWriteArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private final androidx.core.util.a<Configuration> f5585p = new c0(this);

    /* renamed from: q  reason: collision with root package name */
    private final androidx.core.util.a<Integer> f5586q = new d0(this);

    /* renamed from: r  reason: collision with root package name */
    private final androidx.core.util.a<r> f5587r = new e0(this);

    /* renamed from: s  reason: collision with root package name */
    private final androidx.core.util.a<i1> f5588s = new f0(this);

    /* renamed from: t  reason: collision with root package name */
    private final a0 f5589t = new c();

    /* renamed from: u  reason: collision with root package name */
    int f5590u = -1;

    /* renamed from: v  reason: collision with root package name */
    private x<?> f5591v;

    /* renamed from: w  reason: collision with root package name */
    private u f5592w;

    /* renamed from: x  reason: collision with root package name */
    private Fragment f5593x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    Fragment f5594y;

    /* renamed from: z  reason: collision with root package name */
    private w f5595z = null;

    class a implements androidx.activity.result.b<Map<String, Boolean>> {
        a() {
        }

        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(Map<String, Boolean> map) {
            int i10;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((Boolean) arrayList.get(i11)).booleanValue()) {
                    i10 = 0;
                } else {
                    i10 = -1;
                }
                iArr[i11] = i10;
            }
            l pollFirst = FragmentManager.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = pollFirst.f5610a;
            int i12 = pollFirst.f5611b;
            Fragment i13 = FragmentManager.this.f5572c.i(str);
            if (i13 == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            i13.onRequestPermissionsResult(i12, strArr, iArr);
        }
    }

    class b extends androidx.activity.l {
        b(boolean z10) {
            super(z10);
        }

        public void b() {
            FragmentManager.this.K0();
        }
    }

    class c implements a0 {
        c() {
        }

        public void a(@NonNull Menu menu) {
            FragmentManager.this.O(menu);
        }

        public void b(@NonNull Menu menu) {
            FragmentManager.this.S(menu);
        }

        public boolean c(@NonNull MenuItem menuItem) {
            return FragmentManager.this.N(menuItem);
        }

        public void d(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            FragmentManager.this.G(menu, menuInflater);
        }
    }

    class d extends w {
        d() {
        }

        @NonNull
        public Fragment a(@NonNull ClassLoader classLoader, @NonNull String str) {
            return FragmentManager.this.B0().b(FragmentManager.this.B0().f(), str, (Bundle) null);
        }
    }

    class e implements d1 {
        e() {
        }

        @NonNull
        public SpecialEffectsController a(@NonNull ViewGroup viewGroup) {
            return new k(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        public void run() {
            FragmentManager.this.e0(true);
        }
    }

    class g implements l0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f5606a;

        g(Fragment fragment) {
            this.f5606a = fragment;
        }

        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            this.f5606a.onAttachFragment(fragment);
        }
    }

    class h implements androidx.activity.result.b<androidx.activity.result.a> {
        h() {
        }

        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            l pollLast = FragmentManager.this.G.pollLast();
            if (pollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollLast.f5610a;
            int i10 = pollLast.f5611b;
            Fragment i11 = FragmentManager.this.f5572c.i(str);
            if (i11 == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, aVar.b(), aVar.a());
        }
    }

    class i implements androidx.activity.result.b<androidx.activity.result.a> {
        i() {
        }

        /* renamed from: b */
        public void a(androidx.activity.result.a aVar) {
            l pollFirst = FragmentManager.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f5610a;
            int i10 = pollFirst.f5611b;
            Fragment i11 = FragmentManager.this.f5572c.i(str);
            if (i11 == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, aVar.b(), aVar.a());
        }
    }

    static class j extends b0.a<androidx.activity.result.e, androidx.activity.result.a> {
        j() {
        }

        @NonNull
        /* renamed from: a */
        public Intent createIntent(@NonNull Context context, androidx.activity.result.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a10 = eVar.a();
            if (!(a10 == null || (bundleExtra = a10.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a10.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a10.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.a(eVar.d()).b((Intent) null).c(eVar.c(), eVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @NonNull
        /* renamed from: b */
        public androidx.activity.result.a parseResult(int i10, @Nullable Intent intent) {
            return new androidx.activity.result.a(i10, intent);
        }
    }

    public static abstract class k {
        @Deprecated
        public void onFragmentActivityCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }
    }

    private static class m implements m0 {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.lifecycle.m f5612a;

        /* renamed from: b  reason: collision with root package name */
        private final m0 f5613b;

        /* renamed from: c  reason: collision with root package name */
        private final s f5614c;

        m(@NonNull androidx.lifecycle.m mVar, @NonNull m0 m0Var, @NonNull s sVar) {
            this.f5612a = mVar;
            this.f5613b = m0Var;
            this.f5614c = sVar;
        }

        public void a(@NonNull String str, @NonNull Bundle bundle) {
            this.f5613b.a(str, bundle);
        }

        public boolean b(m.b bVar) {
            return this.f5612a.b().isAtLeast(bVar);
        }

        public void c() {
            this.f5612a.d(this.f5614c);
        }
    }

    public interface n {
        void a(@NonNull Fragment fragment, boolean z10);

        void b(@NonNull Fragment fragment, boolean z10);

        void onBackStackChanged();
    }

    interface o {
        boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    private class p implements o {

        /* renamed from: a  reason: collision with root package name */
        final String f5615a;

        /* renamed from: b  reason: collision with root package name */
        final int f5616b;

        /* renamed from: c  reason: collision with root package name */
        final int f5617c;

        p(@Nullable String str, int i10, int i11) {
            this.f5615a = str;
            this.f5616b = i10;
            this.f5617c = i11;
        }

        public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f5594y;
            if (fragment != null && this.f5616b < 0 && this.f5615a == null && fragment.getChildFragmentManager().l1()) {
                return false;
            }
            return FragmentManager.this.o1(arrayList, arrayList2, this.f5615a, this.f5616b, this.f5617c);
        }
    }

    private void F1(@NonNull Fragment fragment) {
        ViewGroup y02 = y0(fragment);
        if (y02 != null && fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() > 0) {
            int i10 = j2.b.f11745c;
            if (y02.getTag(i10) == null) {
                y02.setTag(i10, fragment);
            }
            ((Fragment) y02.getTag(i10)).setPopDirection(fragment.getPopDirection());
        }
    }

    private void H1() {
        for (p0 h12 : this.f5572c.k()) {
            h1(h12);
        }
    }

    @Nullable
    static Fragment I0(@NonNull View view) {
        Object tag = view.getTag(j2.b.f11743a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void I1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new y0("FragmentManager"));
        x<?> xVar = this.f5591v;
        if (xVar != null) {
            try {
                xVar.h("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
            }
        } else {
            try {
                a0("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e11) {
                Log.e("FragmentManager", "Failed dumping state", e11);
            }
        }
        throw runtimeException;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        if (u0() <= 0) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (T0(r3.f5593x) == false) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        r0.f(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        r0 = r3.f5577h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K1() {
        /*
            r3 = this;
            java.util.ArrayList<androidx.fragment.app.FragmentManager$o> r0 = r3.f5570a
            monitor-enter(r0)
            java.util.ArrayList<androidx.fragment.app.FragmentManager$o> r1 = r3.f5570a     // Catch:{ all -> 0x002a }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x002a }
            r2 = 1
            if (r1 != 0) goto L_0x0013
            androidx.activity.l r1 = r3.f5577h     // Catch:{ all -> 0x002a }
            r1.f(r2)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            return
        L_0x0013:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            androidx.activity.l r0 = r3.f5577h
            int r1 = r3.u0()
            if (r1 <= 0) goto L_0x0025
            androidx.fragment.app.Fragment r1 = r3.f5593x
            boolean r1 = r3.T0(r1)
            if (r1 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = 0
        L_0x0026:
            r0.f(r2)
            return
        L_0x002a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.K1():void");
    }

    public static boolean O0(int i10) {
        return S || Log.isLoggable("FragmentManager", i10);
    }

    private void P(@Nullable Fragment fragment) {
        if (fragment != null && fragment.equals(j0(fragment.mWho))) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    private boolean P0(@NonNull Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.r();
    }

    private boolean Q0() {
        Fragment fragment = this.f5593x;
        if (fragment == null) {
            return true;
        }
        if (!fragment.isAdded() || !this.f5593x.getParentFragmentManager().Q0()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: finally extract failed */
    private void W(int i10) {
        try {
            this.f5571b = true;
            this.f5572c.d(i10);
            e1(i10, false);
            for (SpecialEffectsController n10 : x()) {
                n10.n();
            }
            this.f5571b = false;
            e0(true);
        } catch (Throwable th2) {
            this.f5571b = false;
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(Configuration configuration) {
        if (Q0()) {
            D(configuration, false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(Integer num) {
        if (Q0() && num.intValue() == 80) {
            J(false);
        }
    }

    private void Z() {
        if (this.L) {
            this.L = false;
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(r rVar) {
        if (Q0()) {
            K(rVar.a(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(i1 i1Var) {
        if (Q0()) {
            R(i1Var.a(), false);
        }
    }

    private void b0() {
        for (SpecialEffectsController n10 : x()) {
            n10.n();
        }
    }

    private void d0(boolean z10) {
        if (this.f5571b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f5591v == null) {
            if (this.K) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() == this.f5591v.g().getLooper()) {
            if (!z10) {
                s();
            }
            if (this.M == null) {
                this.M = new ArrayList<>();
                this.N = new ArrayList<>();
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    private static void g0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                aVar.x(-1);
                aVar.C();
            } else {
                aVar.x(1);
                aVar.B();
            }
            i10++;
        }
    }

    private void h0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        ArrayList<n> arrayList3;
        boolean z10 = arrayList.get(i10).f5783r;
        ArrayList<Fragment> arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.f5572c.o());
        Fragment F0 = F0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            a aVar = arrayList.get(i12);
            if (!arrayList2.get(i12).booleanValue()) {
                F0 = aVar.D(this.O, F0);
            } else {
                F0 = aVar.G(this.O, F0);
            }
            if (z11 || aVar.f5774i) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        this.O.clear();
        if (!z10 && this.f5590u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<s0.a> it = arrayList.get(i13).f5768c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f5786b;
                    if (!(fragment == null || fragment.mFragmentManager == null)) {
                        this.f5572c.r(z(fragment));
                    }
                }
            }
        }
        g0(arrayList, arrayList2, i10, i11);
        boolean booleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && (arrayList3 = this.f5582m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet<Fragment> linkedHashSet = new LinkedHashSet<>();
            Iterator<a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(s0(it2.next()));
            }
            Iterator<n> it3 = this.f5582m.iterator();
            while (it3.hasNext()) {
                n next = it3.next();
                for (Fragment b10 : linkedHashSet) {
                    next.b(b10, booleanValue);
                }
            }
            Iterator<n> it4 = this.f5582m.iterator();
            while (it4.hasNext()) {
                n next2 = it4.next();
                for (Fragment a10 : linkedHashSet) {
                    next2.a(a10, booleanValue);
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            a aVar2 = arrayList.get(i14);
            if (booleanValue) {
                for (int size = aVar2.f5768c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.f5768c.get(size).f5786b;
                    if (fragment2 != null) {
                        z(fragment2).m();
                    }
                }
            } else {
                Iterator<s0.a> it5 = aVar2.f5768c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f5786b;
                    if (fragment3 != null) {
                        z(fragment3).m();
                    }
                }
            }
        }
        e1(this.f5590u, true);
        for (SpecialEffectsController next3 : y(arrayList, i10, i11)) {
            next3.v(booleanValue);
            next3.t();
            next3.k();
        }
        while (i10 < i11) {
            a aVar3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && aVar3.f5638v >= 0) {
                aVar3.f5638v = -1;
            }
            aVar3.F();
            i10++;
        }
        if (z11) {
            u1();
        }
    }

    private int k0(@Nullable String str, int i10, boolean z10) {
        ArrayList<a> arrayList = this.f5573d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str != null || i10 >= 0) {
            int size = this.f5573d.size() - 1;
            while (size >= 0) {
                a aVar = this.f5573d.get(size);
                if ((str != null && str.equals(aVar.E())) || (i10 >= 0 && i10 == aVar.f5638v)) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return size;
            }
            if (z10) {
                while (size > 0) {
                    a aVar2 = this.f5573d.get(size - 1);
                    if ((str == null || !str.equals(aVar2.E())) && (i10 < 0 || i10 != aVar2.f5638v)) {
                        return size;
                    }
                    size--;
                }
                return size;
            } else if (size == this.f5573d.size() - 1) {
                return -1;
            } else {
                return size + 1;
            }
        } else if (z10) {
            return 0;
        } else {
            return this.f5573d.size() - 1;
        }
    }

    @NonNull
    public static <F extends Fragment> F l0(@NonNull View view) {
        F q02 = q0(view);
        if (q02 != null) {
            return q02;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    private boolean n1(@Nullable String str, int i10, int i11) {
        e0(false);
        d0(true);
        Fragment fragment = this.f5594y;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().l1()) {
            return true;
        }
        boolean o12 = o1(this.M, this.N, str, i10, i11);
        if (o12) {
            this.f5571b = true;
            try {
                s1(this.M, this.N);
            } finally {
                t();
            }
        }
        K1();
        Z();
        this.f5572c.b();
        return o12;
    }

    @NonNull
    static FragmentManager p0(@NonNull View view) {
        Fragment q02 = q0(view);
        if (q02 == null) {
            Context context = view.getContext();
            s sVar = null;
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof s) {
                    sVar = (s) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (sVar != null) {
                return sVar.getSupportFragmentManager();
            }
            throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
        } else if (q02.isAdded()) {
            return q02.getChildFragmentManager();
        } else {
            throw new IllegalStateException("The Fragment " + q02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
    }

    @Nullable
    static Fragment q0(@NonNull View view) {
        while (view != null) {
            Fragment I0 = I0(view);
            if (I0 != null) {
                return I0;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    private void r0() {
        for (SpecialEffectsController o10 : x()) {
            o10.o();
        }
    }

    private void s() {
        if (V0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private Set<Fragment> s0(@NonNull a aVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < aVar.f5768c.size(); i10++) {
            Fragment fragment = aVar.f5768c.get(i10).f5786b;
            if (fragment != null && aVar.f5774i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private void s1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i10 < size) {
                    if (!arrayList.get(i10).f5783r) {
                        if (i11 != i10) {
                            h0(arrayList, arrayList2, i11, i10);
                        }
                        i11 = i10 + 1;
                        if (arrayList2.get(i10).booleanValue()) {
                            while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f5783r) {
                                i11++;
                            }
                        }
                        h0(arrayList, arrayList2, i10, i11);
                        i10 = i11 - 1;
                    }
                    i10++;
                }
                if (i11 != size) {
                    h0(arrayList, arrayList2, i11, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    private void t() {
        this.f5571b = false;
        this.N.clear();
        this.M.clear();
    }

    private boolean t0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f5570a) {
            if (this.f5570a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f5570a.size();
                boolean z10 = false;
                for (int i10 = 0; i10 < size; i10++) {
                    z10 |= this.f5570a.get(i10).a(arrayList, arrayList2);
                }
                return z10;
            } finally {
                this.f5570a.clear();
                this.f5591v.g().removeCallbacks(this.R);
            }
        }
    }

    private void u() {
        x<?> xVar = this.f5591v;
        boolean z10 = true;
        if (xVar instanceof b1) {
            z10 = this.f5572c.p().D();
        } else if (xVar.f() instanceof Activity) {
            z10 = true ^ ((Activity) this.f5591v.f()).isChangingConfigurations();
        }
        if (z10) {
            for (c cVar : this.f5579j.values()) {
                for (String e10 : cVar.f5665a) {
                    this.f5572c.p().e(e10);
                }
            }
        }
    }

    private void u1() {
        if (this.f5582m != null) {
            for (int i10 = 0; i10 < this.f5582m.size(); i10++) {
                this.f5582m.get(i10).onBackStackChanged();
            }
        }
    }

    @NonNull
    private k0 v0(@NonNull Fragment fragment) {
        return this.P.h(fragment);
    }

    static int w1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private Set<SpecialEffectsController> x() {
        HashSet hashSet = new HashSet();
        for (p0 k10 : this.f5572c.k()) {
            ViewGroup viewGroup = k10.k().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.s(viewGroup, G0()));
            }
        }
        return hashSet;
    }

    private Set<SpecialEffectsController> y(@NonNull ArrayList<a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<s0.a> it = arrayList.get(i10).f5768c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f5786b;
                if (!(fragment == null || (viewGroup = fragment.mContainer) == null)) {
                    hashSet.add(SpecialEffectsController.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    private ViewGroup y0(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f5592w.d()) {
            View c10 = this.f5592w.c(fragment.mContainerId);
            if (c10 instanceof ViewGroup) {
                return (ViewGroup) c10;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (O0(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.f5572c.u(fragment);
                if (P0(fragment)) {
                    this.H = true;
                }
                F1(fragment);
            }
        }
    }

    @NonNull
    public List<Fragment> A0() {
        return this.f5572c.o();
    }

    /* access modifiers changed from: package-private */
    public void A1(@NonNull Fragment fragment, boolean z10) {
        ViewGroup y02 = y0(fragment);
        if (y02 != null && (y02 instanceof FragmentContainerView)) {
            ((FragmentContainerView) y02).setDrawDisappearingViewsLast(!z10);
        }
    }

    /* access modifiers changed from: package-private */
    public void B() {
        this.I = false;
        this.J = false;
        this.P.F(false);
        W(4);
    }

    @NonNull
    public x<?> B0() {
        return this.f5591v;
    }

    public final void B1(@NonNull String str, @NonNull Bundle bundle) {
        m mVar = this.f5581l.get(str);
        if (mVar == null || !mVar.b(m.b.STARTED)) {
            this.f5580k.put(str, bundle);
        } else {
            mVar.a(str, bundle);
        }
        if (O0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    /* access modifiers changed from: package-private */
    public void C() {
        this.I = false;
        this.J = false;
        this.P.F(false);
        W(0);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LayoutInflater.Factory2 C0() {
        return this.f5575f;
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void C1(@NonNull final String str, @NonNull v vVar, @NonNull final m0 m0Var) {
        final androidx.lifecycle.m lifecycle = vVar.getLifecycle();
        if (lifecycle.b() != m.b.DESTROYED) {
            AnonymousClass6 r02 = new s() {
                public void k(@NonNull v vVar, @NonNull m.a aVar) {
                    Bundle bundle;
                    if (aVar == m.a.ON_START && (bundle = (Bundle) FragmentManager.this.f5580k.get(str)) != null) {
                        m0Var.a(str, bundle);
                        FragmentManager.this.v(str);
                    }
                    if (aVar == m.a.ON_DESTROY) {
                        lifecycle.d(this);
                        FragmentManager.this.f5581l.remove(str);
                    }
                }
            };
            m put = this.f5581l.put(str, new m(lifecycle, m0Var, r02));
            if (put != null) {
                put.c();
            }
            if (O0(2)) {
                Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + m0Var);
            }
            lifecycle.a(r02);
        }
    }

    /* access modifiers changed from: package-private */
    public void D(@NonNull Configuration configuration, boolean z10) {
        if (z10 && (this.f5591v instanceof androidx.core.content.j)) {
            I1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null) {
                next.performConfigurationChanged(configuration);
                if (z10) {
                    next.mChildFragmentManager.D(configuration, true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public b0 D0() {
        return this.f5583n;
    }

    /* access modifiers changed from: package-private */
    public void D1(@NonNull Fragment fragment, @NonNull m.b bVar) {
        if (!fragment.equals(j0(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.mMaxState = bVar;
    }

    /* access modifiers changed from: package-private */
    public boolean E(@NonNull MenuItem menuItem) {
        if (this.f5590u < 1) {
            return false;
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null && next.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment E0() {
        return this.f5593x;
    }

    /* access modifiers changed from: package-private */
    public void E1(@Nullable Fragment fragment) {
        if (fragment == null || (fragment.equals(j0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f5594y;
            this.f5594y = fragment;
            P(fragment2);
            P(this.f5594y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* access modifiers changed from: package-private */
    public void F() {
        this.I = false;
        this.J = false;
        this.P.F(false);
        W(1);
    }

    @Nullable
    public Fragment F0() {
        return this.f5594y;
    }

    /* access modifiers changed from: package-private */
    public boolean G(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f5590u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment next : this.f5572c.o()) {
            if (next != null && S0(next) && next.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(next);
                z10 = true;
            }
        }
        if (this.f5574e != null) {
            for (int i10 = 0; i10 < this.f5574e.size(); i10++) {
                Fragment fragment = this.f5574e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment)) {
                    fragment.onDestroyOptionsMenu();
                }
            }
        }
        this.f5574e = arrayList;
        return z10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public d1 G0() {
        d1 d1Var = this.B;
        if (d1Var != null) {
            return d1Var;
        }
        Fragment fragment = this.f5593x;
        if (fragment != null) {
            return fragment.mFragmentManager.G0();
        }
        return this.C;
    }

    /* access modifiers changed from: package-private */
    public void G1(@NonNull Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* access modifiers changed from: package-private */
    public void H() {
        this.K = true;
        e0(true);
        b0();
        u();
        W(-1);
        x<?> xVar = this.f5591v;
        if (xVar instanceof androidx.core.content.k) {
            ((androidx.core.content.k) xVar).removeOnTrimMemoryListener(this.f5586q);
        }
        x<?> xVar2 = this.f5591v;
        if (xVar2 instanceof androidx.core.content.j) {
            ((androidx.core.content.j) xVar2).removeOnConfigurationChangedListener(this.f5585p);
        }
        x<?> xVar3 = this.f5591v;
        if (xVar3 instanceof f1) {
            ((f1) xVar3).removeOnMultiWindowModeChangedListener(this.f5587r);
        }
        x<?> xVar4 = this.f5591v;
        if (xVar4 instanceof g1) {
            ((g1) xVar4).removeOnPictureInPictureModeChangedListener(this.f5588s);
        }
        x<?> xVar5 = this.f5591v;
        if ((xVar5 instanceof androidx.core.view.i) && this.f5593x == null) {
            ((androidx.core.view.i) xVar5).removeMenuProvider(this.f5589t);
        }
        this.f5591v = null;
        this.f5592w = null;
        this.f5593x = null;
        if (this.f5576g != null) {
            this.f5577h.d();
            this.f5576g = null;
        }
        androidx.activity.result.c<Intent> cVar = this.D;
        if (cVar != null) {
            cVar.c();
            this.E.c();
            this.F.c();
        }
    }

    @Nullable
    public d.c H0() {
        return this.Q;
    }

    /* access modifiers changed from: package-private */
    public void I() {
        W(1);
    }

    /* access modifiers changed from: package-private */
    public void J(boolean z10) {
        if (z10 && (this.f5591v instanceof androidx.core.content.k)) {
            I1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null) {
                next.performLowMemory();
                if (z10) {
                    next.mChildFragmentManager.J(true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a1 J0(@NonNull Fragment fragment) {
        return this.P.C(fragment);
    }

    public void J1(@NonNull k kVar) {
        this.f5583n.p(kVar);
    }

    /* access modifiers changed from: package-private */
    public void K(boolean z10, boolean z11) {
        if (z11 && (this.f5591v instanceof f1)) {
            I1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null) {
                next.performMultiWindowModeChanged(z10);
                if (z11) {
                    next.mChildFragmentManager.K(z10, true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void K0() {
        e0(true);
        if (this.f5577h.c()) {
            l1();
        } else {
            this.f5576g.f();
        }
    }

    /* access modifiers changed from: package-private */
    public void L(@NonNull Fragment fragment) {
        Iterator<l0> it = this.f5584o.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    /* access modifiers changed from: package-private */
    public void L0(@NonNull Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            F1(fragment);
        }
    }

    /* access modifiers changed from: package-private */
    public void M() {
        for (Fragment next : this.f5572c.l()) {
            if (next != null) {
                next.onHiddenChanged(next.isHidden());
                next.mChildFragmentManager.M();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void M0(@NonNull Fragment fragment) {
        if (fragment.mAdded && P0(fragment)) {
            this.H = true;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean N(@NonNull MenuItem menuItem) {
        if (this.f5590u < 1) {
            return false;
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null && next.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean N0() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    public void O(@NonNull Menu menu) {
        if (this.f5590u >= 1) {
            for (Fragment next : this.f5572c.o()) {
                if (next != null) {
                    next.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void Q() {
        W(5);
    }

    /* access modifiers changed from: package-private */
    public void R(boolean z10, boolean z11) {
        if (z11 && (this.f5591v instanceof g1)) {
            I1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null) {
                next.performPictureInPictureModeChanged(z10);
                if (z11) {
                    next.mChildFragmentManager.R(z10, true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean R0(@Nullable Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* access modifiers changed from: package-private */
    public boolean S(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f5590u < 1) {
            return false;
        }
        for (Fragment next : this.f5572c.o()) {
            if (next != null && S0(next) && next.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public boolean S0(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    /* access modifiers changed from: package-private */
    public void T() {
        K1();
        P(this.f5594y);
    }

    /* access modifiers changed from: package-private */
    public boolean T0(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (!fragment.equals(fragmentManager.F0()) || !T0(fragmentManager.f5593x)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void U() {
        this.I = false;
        this.J = false;
        this.P.F(false);
        W(7);
    }

    /* access modifiers changed from: package-private */
    public boolean U0(int i10) {
        return this.f5590u >= i10;
    }

    /* access modifiers changed from: package-private */
    public void V() {
        this.I = false;
        this.J = false;
        this.P.F(false);
        W(5);
    }

    public boolean V0() {
        return this.I || this.J;
    }

    /* access modifiers changed from: package-private */
    public void X() {
        this.J = true;
        this.P.F(true);
        W(4);
    }

    /* access modifiers changed from: package-private */
    public void Y() {
        W(2);
    }

    public void a0(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f5572c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f5574e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f5574e.get(i10).toString());
            }
        }
        ArrayList<a> arrayList2 = this.f5573d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = this.f5573d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.z(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f5578i.get());
        synchronized (this.f5570a) {
            int size3 = this.f5570a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i12 = 0; i12 < size3; i12++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i12);
                    printWriter.print(": ");
                    printWriter.println(this.f5570a.get(i12));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5591v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5592w);
        if (this.f5593x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5593x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5590u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    /* access modifiers changed from: package-private */
    public void b1(@NonNull Fragment fragment, @NonNull String[] strArr, int i10) {
        if (this.F != null) {
            this.G.addLast(new l(fragment.mWho, i10));
            this.F.a(strArr);
            return;
        }
        this.f5591v.k(fragment, strArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void c0(@NonNull o oVar, boolean z10) {
        if (!z10) {
            if (this.f5591v != null) {
                s();
            } else if (this.K) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
        }
        synchronized (this.f5570a) {
            if (this.f5591v != null) {
                this.f5570a.add(oVar);
                z1();
            } else if (!z10) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c1(@NonNull Fragment fragment, @NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        if (this.D != null) {
            this.G.addLast(new l(fragment.mWho, i10));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.D.a(intent);
            return;
        }
        this.f5591v.m(fragment, intent, i10, bundle);
    }

    /* access modifiers changed from: package-private */
    public void d1(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        Fragment fragment2 = fragment;
        Bundle bundle2 = bundle;
        if (this.E != null) {
            if (bundle2 != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                } else {
                    intent2 = intent;
                }
                if (O0(2)) {
                    Log.v("FragmentManager", "ActivityOptions " + bundle2 + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                }
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle2);
            } else {
                intent2 = intent;
            }
            IntentSender intentSender2 = intentSender;
            androidx.activity.result.e a10 = new e.a(intentSender).b(intent2).c(i12, i11).a();
            int i14 = i10;
            this.G.addLast(new l(fragment2.mWho, i10));
            if (O0(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
            }
            this.E.a(a10);
            return;
        }
        IntentSender intentSender3 = intentSender;
        int i15 = i10;
        int i16 = i11;
        int i17 = i12;
        this.f5591v.n(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public boolean e0(boolean z10) {
        d0(z10);
        boolean z11 = false;
        while (t0(this.M, this.N)) {
            this.f5571b = true;
            try {
                s1(this.M, this.N);
                t();
                z11 = true;
            } catch (Throwable th2) {
                t();
                throw th2;
            }
        }
        K1();
        Z();
        this.f5572c.b();
        return z11;
    }

    /* access modifiers changed from: package-private */
    public void e1(int i10, boolean z10) {
        x<?> xVar;
        if (this.f5591v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z10 || i10 != this.f5590u) {
            this.f5590u = i10;
            this.f5572c.t();
            H1();
            if (this.H && (xVar = this.f5591v) != null && this.f5590u == 7) {
                xVar.o();
                this.H = false;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f0(@NonNull o oVar, boolean z10) {
        if (!z10 || (this.f5591v != null && !this.K)) {
            d0(z10);
            if (oVar.a(this.M, this.N)) {
                this.f5571b = true;
                try {
                    s1(this.M, this.N);
                } finally {
                    t();
                }
            }
            K1();
            Z();
            this.f5572c.b();
        }
    }

    /* access modifiers changed from: package-private */
    public void f1() {
        if (this.f5591v != null) {
            this.I = false;
            this.J = false;
            this.P.F(false);
            for (Fragment next : this.f5572c.o()) {
                if (next != null) {
                    next.noteStateNotSaved();
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g1(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (p0 next : this.f5572c.k()) {
            Fragment k10 = next.k();
            if (k10.mContainerId == fragmentContainerView.getId() && (view = k10.mView) != null && view.getParent() == null) {
                k10.mContainer = fragmentContainerView;
                next.b();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h1(@NonNull p0 p0Var) {
        Fragment k10 = p0Var.k();
        if (!k10.mDeferStart) {
            return;
        }
        if (this.f5571b) {
            this.L = true;
            return;
        }
        k10.mDeferStart = false;
        p0Var.m();
    }

    /* access modifiers changed from: package-private */
    public void i(a aVar) {
        if (this.f5573d == null) {
            this.f5573d = new ArrayList<>();
        }
        this.f5573d.add(aVar);
    }

    public boolean i0() {
        boolean e02 = e0(true);
        r0();
        return e02;
    }

    public void i1() {
        c0(new p((String) null, -1, 0), false);
    }

    /* access modifiers changed from: package-private */
    public p0 j(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            k2.d.h(fragment, str);
        }
        if (O0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        p0 z10 = z(fragment);
        fragment.mFragmentManager = this;
        this.f5572c.r(z10);
        if (!fragment.mDetached) {
            this.f5572c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (P0(fragment)) {
                this.H = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment j0(@NonNull String str) {
        return this.f5572c.f(str);
    }

    /* access modifiers changed from: package-private */
    public void j1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            c0(new p((String) null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public void k(@NonNull l0 l0Var) {
        this.f5584o.add(l0Var);
    }

    public void k1(@Nullable String str, int i10) {
        c0(new p(str, -1, i10), false);
    }

    public void l(@NonNull n nVar) {
        if (this.f5582m == null) {
            this.f5582m = new ArrayList<>();
        }
        this.f5582m.add(nVar);
    }

    public boolean l1() {
        return n1((String) null, -1, 0);
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull Fragment fragment) {
        this.P.a(fragment);
    }

    @Nullable
    public Fragment m0(int i10) {
        return this.f5572c.g(i10);
    }

    public boolean m1(int i10, int i11) {
        if (i10 >= 0) {
            return n1((String) null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* access modifiers changed from: package-private */
    public int n() {
        return this.f5578i.getAndIncrement();
    }

    @Nullable
    public Fragment n0(@Nullable String str) {
        return this.f5572c.h(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: androidx.activity.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v31, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: androidx.fragment.app.Fragment} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(@androidx.annotation.NonNull androidx.fragment.app.x<?> r4, @androidx.annotation.NonNull androidx.fragment.app.u r5, @androidx.annotation.Nullable androidx.fragment.app.Fragment r6) {
        /*
            r3 = this;
            androidx.fragment.app.x<?> r0 = r3.f5591v
            if (r0 != 0) goto L_0x016c
            r3.f5591v = r4
            r3.f5592w = r5
            r3.f5593x = r6
            if (r6 == 0) goto L_0x0015
            androidx.fragment.app.FragmentManager$g r5 = new androidx.fragment.app.FragmentManager$g
            r5.<init>(r6)
            r3.k(r5)
            goto L_0x001f
        L_0x0015:
            boolean r5 = r4 instanceof androidx.fragment.app.l0
            if (r5 == 0) goto L_0x001f
            r5 = r4
            androidx.fragment.app.l0 r5 = (androidx.fragment.app.l0) r5
            r3.k(r5)
        L_0x001f:
            androidx.fragment.app.Fragment r5 = r3.f5593x
            if (r5 == 0) goto L_0x0026
            r3.K1()
        L_0x0026:
            boolean r5 = r4 instanceof androidx.activity.o
            if (r5 == 0) goto L_0x003b
            r5 = r4
            androidx.activity.o r5 = (androidx.activity.o) r5
            androidx.activity.OnBackPressedDispatcher r0 = r5.getOnBackPressedDispatcher()
            r3.f5576g = r0
            if (r6 == 0) goto L_0x0036
            r5 = r6
        L_0x0036:
            androidx.activity.l r1 = r3.f5577h
            r0.c(r5, r1)
        L_0x003b:
            if (r6 == 0) goto L_0x0046
            androidx.fragment.app.FragmentManager r4 = r6.mFragmentManager
            androidx.fragment.app.k0 r4 = r4.v0(r6)
            r3.P = r4
            goto L_0x005f
        L_0x0046:
            boolean r5 = r4 instanceof androidx.lifecycle.b1
            if (r5 == 0) goto L_0x0057
            androidx.lifecycle.b1 r4 = (androidx.lifecycle.b1) r4
            androidx.lifecycle.a1 r4 = r4.getViewModelStore()
            androidx.fragment.app.k0 r4 = androidx.fragment.app.k0.i(r4)
            r3.P = r4
            goto L_0x005f
        L_0x0057:
            androidx.fragment.app.k0 r4 = new androidx.fragment.app.k0
            r5 = 0
            r4.<init>(r5)
            r3.P = r4
        L_0x005f:
            androidx.fragment.app.k0 r4 = r3.P
            boolean r5 = r3.V0()
            r4.F(r5)
            androidx.fragment.app.r0 r4 = r3.f5572c
            androidx.fragment.app.k0 r5 = r3.P
            r4.A(r5)
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof b3.d
            if (r5 == 0) goto L_0x0090
            if (r6 != 0) goto L_0x0090
            b3.d r4 = (b3.d) r4
            androidx.savedstate.a r4 = r4.getSavedStateRegistry()
            androidx.fragment.app.g0 r5 = new androidx.fragment.app.g0
            r5.<init>(r3)
            java.lang.String r0 = "android:support:fragments"
            r4.h(r0, r5)
            android.os.Bundle r4 = r4.b(r0)
            if (r4 == 0) goto L_0x0090
            r3.v1(r4)
        L_0x0090:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.activity.result.d
            if (r5 == 0) goto L_0x0128
            androidx.activity.result.d r4 = (androidx.activity.result.d) r4
            androidx.activity.result.ActivityResultRegistry r4 = r4.getActivityResultRegistry()
            if (r6 == 0) goto L_0x00b2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = r6.mWho
            r5.append(r0)
            java.lang.String r0 = ":"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            goto L_0x00b4
        L_0x00b2:
            java.lang.String r5 = ""
        L_0x00b4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "FragmentManager:"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "StartActivityForResult"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            b0.h r1 = new b0.h
            r1.<init>()
            androidx.fragment.app.FragmentManager$h r2 = new androidx.fragment.app.FragmentManager$h
            r2.<init>()
            androidx.activity.result.c r0 = r4.j(r0, r1, r2)
            r3.D = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "StartIntentSenderForResult"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.fragment.app.FragmentManager$j r1 = new androidx.fragment.app.FragmentManager$j
            r1.<init>()
            androidx.fragment.app.FragmentManager$i r2 = new androidx.fragment.app.FragmentManager$i
            r2.<init>()
            androidx.activity.result.c r0 = r4.j(r0, r1, r2)
            r3.E = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "RequestPermissions"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            b0.f r0 = new b0.f
            r0.<init>()
            androidx.fragment.app.FragmentManager$a r1 = new androidx.fragment.app.FragmentManager$a
            r1.<init>()
            androidx.activity.result.c r4 = r4.j(r5, r0, r1)
            r3.F = r4
        L_0x0128:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.core.content.j
            if (r5 == 0) goto L_0x0135
            androidx.core.content.j r4 = (androidx.core.content.j) r4
            androidx.core.util.a<android.content.res.Configuration> r5 = r3.f5585p
            r4.addOnConfigurationChangedListener(r5)
        L_0x0135:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.core.content.k
            if (r5 == 0) goto L_0x0142
            androidx.core.content.k r4 = (androidx.core.content.k) r4
            androidx.core.util.a<java.lang.Integer> r5 = r3.f5586q
            r4.addOnTrimMemoryListener(r5)
        L_0x0142:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.core.app.f1
            if (r5 == 0) goto L_0x014f
            androidx.core.app.f1 r4 = (androidx.core.app.f1) r4
            androidx.core.util.a<androidx.core.app.r> r5 = r3.f5587r
            r4.addOnMultiWindowModeChangedListener(r5)
        L_0x014f:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.core.app.g1
            if (r5 == 0) goto L_0x015c
            androidx.core.app.g1 r4 = (androidx.core.app.g1) r4
            androidx.core.util.a<androidx.core.app.i1> r5 = r3.f5588s
            r4.addOnPictureInPictureModeChangedListener(r5)
        L_0x015c:
            androidx.fragment.app.x<?> r4 = r3.f5591v
            boolean r5 = r4 instanceof androidx.core.view.i
            if (r5 == 0) goto L_0x016b
            if (r6 != 0) goto L_0x016b
            androidx.core.view.i r4 = (androidx.core.view.i) r4
            androidx.core.view.a0 r5 = r3.f5589t
            r4.addMenuProvider(r5)
        L_0x016b:
            return
        L_0x016c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Already attached"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.o(androidx.fragment.app.x, androidx.fragment.app.u, androidx.fragment.app.Fragment):void");
    }

    /* access modifiers changed from: package-private */
    public Fragment o0(@NonNull String str) {
        return this.f5572c.i(str);
    }

    /* access modifiers changed from: package-private */
    public boolean o1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @Nullable String str, int i10, int i11) {
        boolean z10;
        if ((i11 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int k02 = k0(str, i10, z10);
        if (k02 < 0) {
            return false;
        }
        for (int size = this.f5573d.size() - 1; size >= k02; size--) {
            arrayList.add(this.f5573d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.f5572c.a(fragment);
                if (O0(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (P0(fragment)) {
                    this.H = true;
                }
            }
        }
    }

    public void p1(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            I1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    @NonNull
    public s0 q() {
        return new a(this);
    }

    public void q1(@NonNull k kVar, boolean z10) {
        this.f5583n.o(kVar, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean r() {
        boolean z10 = false;
        for (Fragment next : this.f5572c.l()) {
            if (next != null) {
                z10 = P0(next);
                continue;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void r1(@NonNull Fragment fragment) {
        if (O0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z10 = !fragment.isInBackStack();
        if (!fragment.mDetached || z10) {
            this.f5572c.u(fragment);
            if (P0(fragment)) {
                this.H = true;
            }
            fragment.mRemoving = true;
            F1(fragment);
        }
    }

    /* access modifiers changed from: package-private */
    public void t1(@NonNull Fragment fragment) {
        this.P.E(fragment);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f5593x;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
            sb2.append(Integer.toHexString(System.identityHashCode(this.f5593x)));
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        } else {
            x<?> xVar = this.f5591v;
            if (xVar != null) {
                sb2.append(xVar.getClass().getSimpleName());
                sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
                sb2.append(Integer.toHexString(System.identityHashCode(this.f5591v)));
                sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public int u0() {
        ArrayList<a> arrayList = this.f5573d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void v(@NonNull String str) {
        this.f5580k.remove(str);
        if (O0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    /* access modifiers changed from: package-private */
    public void v1(@Nullable Parcelable parcelable) {
        p0 p0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            for (String next : bundle3.keySet()) {
                if (next.startsWith("result_") && (bundle2 = bundle3.getBundle(next)) != null) {
                    bundle2.setClassLoader(this.f5591v.f().getClassLoader());
                    this.f5580k.put(next.substring(7), bundle2);
                }
            }
            HashMap hashMap = new HashMap();
            for (String next2 : bundle3.keySet()) {
                if (next2.startsWith("fragment_") && (bundle = bundle3.getBundle(next2)) != null) {
                    bundle.setClassLoader(this.f5591v.f().getClassLoader());
                    hashMap.put(next2.substring(9), bundle);
                }
            }
            this.f5572c.x(hashMap);
            j0 j0Var = (j0) bundle3.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
            if (j0Var != null) {
                this.f5572c.v();
                Iterator<String> it = j0Var.f5692a.iterator();
                while (it.hasNext()) {
                    Bundle B2 = this.f5572c.B(it.next(), (Bundle) null);
                    if (B2 != null) {
                        Fragment g10 = this.P.g(((n0) B2.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE)).f5729b);
                        if (g10 != null) {
                            if (O0(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + g10);
                            }
                            p0Var = new p0(this.f5583n, this.f5572c, g10, B2);
                        } else {
                            p0Var = new p0(this.f5583n, this.f5572c, this.f5591v.f().getClassLoader(), z0(), B2);
                        }
                        Fragment k10 = p0Var.k();
                        k10.mSavedFragmentState = B2;
                        k10.mFragmentManager = this;
                        if (O0(2)) {
                            Log.v("FragmentManager", "restoreSaveState: active (" + k10.mWho + "): " + k10);
                        }
                        p0Var.o(this.f5591v.f().getClassLoader());
                        this.f5572c.r(p0Var);
                        p0Var.t(this.f5590u);
                    }
                }
                for (Fragment next3 : this.P.B()) {
                    if (!this.f5572c.c(next3.mWho)) {
                        if (O0(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + next3 + " that was not found in the set of active Fragments " + j0Var.f5692a);
                        }
                        this.P.E(next3);
                        next3.mFragmentManager = this;
                        p0 p0Var2 = new p0(this.f5583n, this.f5572c, next3);
                        p0Var2.t(1);
                        p0Var2.m();
                        next3.mRemoving = true;
                        p0Var2.m();
                    }
                }
                this.f5572c.w(j0Var.f5693b);
                if (j0Var.f5694c != null) {
                    this.f5573d = new ArrayList<>(j0Var.f5694c.length);
                    int i10 = 0;
                    while (true) {
                        b[] bVarArr = j0Var.f5694c;
                        if (i10 >= bVarArr.length) {
                            break;
                        }
                        a b10 = bVarArr[i10].b(this);
                        if (O0(2)) {
                            Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + b10.f5638v + "): " + b10);
                            PrintWriter printWriter = new PrintWriter(new y0("FragmentManager"));
                            b10.A("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f5573d.add(b10);
                        i10++;
                    }
                } else {
                    this.f5573d = null;
                }
                this.f5578i.set(j0Var.f5695d);
                String str = j0Var.f5696e;
                if (str != null) {
                    Fragment j02 = j0(str);
                    this.f5594y = j02;
                    P(j02);
                }
                ArrayList<String> arrayList = j0Var.f5697f;
                if (arrayList != null) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        this.f5579j.put(arrayList.get(i11), j0Var.f5698g.get(i11));
                    }
                }
                this.G = new ArrayDeque<>(j0Var.f5699h);
            }
        }
    }

    public final void w(@NonNull String str) {
        m remove = this.f5581l.remove(str);
        if (remove != null) {
            remove.c();
        }
        if (O0(2)) {
            Log.v("FragmentManager", "Clearing FragmentResultListener for key " + str);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public u w0() {
        return this.f5592w;
    }

    @Nullable
    public Fragment x0(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment j02 = j0(string);
        if (j02 == null) {
            I1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return j02;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    /* renamed from: x1 */
    public Bundle W0() {
        int size;
        Bundle bundle = new Bundle();
        r0();
        b0();
        e0(true);
        this.I = true;
        this.P.F(true);
        ArrayList<String> y10 = this.f5572c.y();
        HashMap<String, Bundle> m10 = this.f5572c.m();
        if (!m10.isEmpty()) {
            ArrayList<String> z10 = this.f5572c.z();
            b[] bVarArr = null;
            ArrayList<a> arrayList = this.f5573d;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                bVarArr = new b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bVarArr[i10] = new b(this.f5573d.get(i10));
                    if (O0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f5573d.get(i10));
                    }
                }
            }
            j0 j0Var = new j0();
            j0Var.f5692a = y10;
            j0Var.f5693b = z10;
            j0Var.f5694c = bVarArr;
            j0Var.f5695d = this.f5578i.get();
            Fragment fragment = this.f5594y;
            if (fragment != null) {
                j0Var.f5696e = fragment.mWho;
            }
            j0Var.f5697f.addAll(this.f5579j.keySet());
            j0Var.f5698g.addAll(this.f5579j.values());
            j0Var.f5699h = new ArrayList<>(this.G);
            bundle.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, j0Var);
            for (String next : this.f5580k.keySet()) {
                bundle.putBundle("result_" + next, this.f5580k.get(next));
            }
            for (String next2 : m10.keySet()) {
                bundle.putBundle("fragment_" + next2, m10.get(next2));
            }
        } else if (O0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    @Nullable
    public Fragment.n y1(@NonNull Fragment fragment) {
        p0 n10 = this.f5572c.n(fragment.mWho);
        if (n10 == null || !n10.k().equals(fragment)) {
            I1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return n10.q();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public p0 z(@NonNull Fragment fragment) {
        p0 n10 = this.f5572c.n(fragment.mWho);
        if (n10 != null) {
            return n10;
        }
        p0 p0Var = new p0(this.f5583n, this.f5572c, fragment);
        p0Var.o(this.f5591v.f().getClassLoader());
        p0Var.t(this.f5590u);
        return p0Var;
    }

    @NonNull
    public w z0() {
        w wVar = this.f5595z;
        if (wVar != null) {
            return wVar;
        }
        Fragment fragment = this.f5593x;
        if (fragment != null) {
            return fragment.mFragmentManager.z0();
        }
        return this.A;
    }

    /* access modifiers changed from: package-private */
    public void z1() {
        synchronized (this.f5570a) {
            boolean z10 = true;
            if (this.f5570a.size() != 1) {
                z10 = false;
            }
            if (z10) {
                this.f5591v.g().removeCallbacks(this.R);
                this.f5591v.g().post(this.R);
                K1();
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f5610a;

        /* renamed from: b  reason: collision with root package name */
        int f5611b;

        class a implements Parcelable.Creator<l> {
            a() {
            }

            /* renamed from: a */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            /* renamed from: b */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(@NonNull String str, int i10) {
            this.f5610a = str;
            this.f5611b = i10;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f5610a);
            parcel.writeInt(this.f5611b);
        }

        l(@NonNull Parcel parcel) {
            this.f5610a = parcel.readString();
            this.f5611b = parcel.readInt();
        }
    }
}
