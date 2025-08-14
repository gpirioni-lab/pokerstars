package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import androidx.lifecycle.m;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import k2.d;

public abstract class s0 {

    /* renamed from: a  reason: collision with root package name */
    private final w f5766a;

    /* renamed from: b  reason: collision with root package name */
    private final ClassLoader f5767b;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<a> f5768c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    int f5769d;

    /* renamed from: e  reason: collision with root package name */
    int f5770e;

    /* renamed from: f  reason: collision with root package name */
    int f5771f;

    /* renamed from: g  reason: collision with root package name */
    int f5772g;

    /* renamed from: h  reason: collision with root package name */
    int f5773h;

    /* renamed from: i  reason: collision with root package name */
    boolean f5774i;

    /* renamed from: j  reason: collision with root package name */
    boolean f5775j = true;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    String f5776k;

    /* renamed from: l  reason: collision with root package name */
    int f5777l;

    /* renamed from: m  reason: collision with root package name */
    CharSequence f5778m;

    /* renamed from: n  reason: collision with root package name */
    int f5779n;

    /* renamed from: o  reason: collision with root package name */
    CharSequence f5780o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<String> f5781p;

    /* renamed from: q  reason: collision with root package name */
    ArrayList<String> f5782q;

    /* renamed from: r  reason: collision with root package name */
    boolean f5783r = false;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Runnable> f5784s;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f5785a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f5786b;

        /* renamed from: c  reason: collision with root package name */
        boolean f5787c;

        /* renamed from: d  reason: collision with root package name */
        int f5788d;

        /* renamed from: e  reason: collision with root package name */
        int f5789e;

        /* renamed from: f  reason: collision with root package name */
        int f5790f;

        /* renamed from: g  reason: collision with root package name */
        int f5791g;

        /* renamed from: h  reason: collision with root package name */
        m.b f5792h;

        /* renamed from: i  reason: collision with root package name */
        m.b f5793i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f5785a = i10;
            this.f5786b = fragment;
            this.f5787c = false;
            m.b bVar = m.b.RESUMED;
            this.f5792h = bVar;
            this.f5793i = bVar;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f5785a = i10;
            this.f5786b = fragment;
            this.f5787c = z10;
            m.b bVar = m.b.RESUMED;
            this.f5792h = bVar;
            this.f5793i = bVar;
        }

        a(int i10, @NonNull Fragment fragment, m.b bVar) {
            this.f5785a = i10;
            this.f5786b = fragment;
            this.f5787c = false;
            this.f5792h = fragment.mMaxState;
            this.f5793i = bVar;
        }
    }

    s0(@NonNull w wVar, @Nullable ClassLoader classLoader) {
        this.f5766a = wVar;
        this.f5767b = classLoader;
    }

    @NonNull
    public s0 b(int i10, @NonNull Fragment fragment) {
        n(i10, fragment, (String) null, 1);
        return this;
    }

    @NonNull
    public s0 c(int i10, @NonNull Fragment fragment, @Nullable String str) {
        n(i10, fragment, str, 1);
        return this;
    }

    /* access modifiers changed from: package-private */
    public s0 d(@NonNull ViewGroup viewGroup, @NonNull Fragment fragment, @Nullable String str) {
        fragment.mContainer = viewGroup;
        return c(viewGroup.getId(), fragment, str);
    }

    @NonNull
    public s0 e(@NonNull Fragment fragment, @Nullable String str) {
        n(0, fragment, str, 1);
        return this;
    }

    /* access modifiers changed from: package-private */
    public void f(a aVar) {
        this.f5768c.add(aVar);
        aVar.f5788d = this.f5769d;
        aVar.f5789e = this.f5770e;
        aVar.f5790f = this.f5771f;
        aVar.f5791g = this.f5772g;
    }

    @NonNull
    public s0 g(@NonNull View view, @NonNull String str) {
        if (t0.f()) {
            String O = n0.O(view);
            if (O != null) {
                if (this.f5781p == null) {
                    this.f5781p = new ArrayList<>();
                    this.f5782q = new ArrayList<>();
                } else if (this.f5782q.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                } else if (this.f5781p.contains(O)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + O + "' has already been added to the transaction.");
                }
                this.f5781p.add(O);
                this.f5782q.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    @NonNull
    public s0 h(@Nullable String str) {
        if (this.f5775j) {
            this.f5774i = true;
            this.f5776k = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public abstract int i();

    public abstract int j();

    public abstract void k();

    public abstract void l();

    @NonNull
    public s0 m() {
        if (!this.f5774i) {
            this.f5775j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* access modifiers changed from: package-private */
    public void n(int i10, Fragment fragment, @Nullable String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            d.h(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 == null || str.equals(str3)) {
                fragment.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
        }
        if (i10 != 0) {
            if (i10 != -1) {
                int i12 = fragment.mFragmentId;
                if (i12 == 0 || i12 == i10) {
                    fragment.mFragmentId = i10;
                    fragment.mContainerId = i10;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        f(new a(i11, fragment));
    }

    public abstract boolean o();

    @NonNull
    public s0 p(@NonNull Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    @NonNull
    public s0 q(int i10, @NonNull Fragment fragment) {
        return r(i10, fragment, (String) null);
    }

    @NonNull
    public s0 r(int i10, @NonNull Fragment fragment, @Nullable String str) {
        if (i10 != 0) {
            n(i10, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    public s0 s(int i10, int i11) {
        return t(i10, i11, 0, 0);
    }

    @NonNull
    public s0 t(int i10, int i11, int i12, int i13) {
        this.f5769d = i10;
        this.f5770e = i11;
        this.f5771f = i12;
        this.f5772g = i13;
        return this;
    }

    @NonNull
    public s0 u(@NonNull Fragment fragment, @NonNull m.b bVar) {
        f(new a(10, fragment, bVar));
        return this;
    }

    @NonNull
    public s0 v(boolean z10) {
        this.f5783r = z10;
        return this;
    }

    @NonNull
    public s0 w(@NonNull Fragment fragment) {
        f(new a(5, fragment));
        return this;
    }
}
