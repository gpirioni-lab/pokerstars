package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

final class k0 extends u0 {
    private static final x0.b Q = new a();
    private final HashMap<String, Fragment> B = new HashMap<>();
    private final HashMap<String, k0> C = new HashMap<>();
    private final HashMap<String, a1> I = new HashMap<>();
    private final boolean K;
    private boolean L = false;
    private boolean O = false;
    private boolean P = false;

    class a implements x0.b {
        a() {
        }

        @NonNull
        public <T extends u0> T create(@NonNull Class<T> cls) {
            return new k0(true);
        }

        public /* synthetic */ u0 create(Class cls, o2.a aVar) {
            return y0.b(this, cls, aVar);
        }
    }

    k0(boolean z10) {
        this.K = z10;
    }

    private void f(@NonNull String str) {
        k0 k0Var = this.C.get(str);
        if (k0Var != null) {
            k0Var.onCleared();
            this.C.remove(str);
        }
        a1 a1Var = this.I.get(str);
        if (a1Var != null) {
            a1Var.a();
            this.I.remove(str);
        }
    }

    @NonNull
    static k0 i(a1 a1Var) {
        return (k0) new x0(a1Var, Q).a(k0.class);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Collection<Fragment> B() {
        return new ArrayList(this.B.values());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a1 C(@NonNull Fragment fragment) {
        a1 a1Var = this.I.get(fragment.mWho);
        if (a1Var != null) {
            return a1Var;
        }
        a1 a1Var2 = new a1();
        this.I.put(fragment.mWho, a1Var2);
        return a1Var2;
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        return this.L;
    }

    /* access modifiers changed from: package-private */
    public void E(@NonNull Fragment fragment) {
        boolean z10;
        if (!this.P) {
            if (this.B.remove(fragment.mWho) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        } else if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    /* access modifiers changed from: package-private */
    public void F(boolean z10) {
        this.P = z10;
    }

    /* access modifiers changed from: package-private */
    public boolean G(@NonNull Fragment fragment) {
        if (!this.B.containsKey(fragment.mWho)) {
            return true;
        }
        if (this.K) {
            return this.L;
        }
        return !this.O;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Fragment fragment) {
        if (this.P) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (!this.B.containsKey(fragment.mWho)) {
            this.B.put(fragment.mWho, fragment);
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Fragment fragment) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        f(fragment.mWho);
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull String str) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        f(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        if (!this.B.equals(k0Var.B) || !this.C.equals(k0Var.C) || !this.I.equals(k0Var.I)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment g(String str) {
        return this.B.get(str);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public k0 h(@NonNull Fragment fragment) {
        k0 k0Var = this.C.get(fragment.mWho);
        if (k0Var != null) {
            return k0Var;
        }
        k0 k0Var2 = new k0(this.K);
        this.C.put(fragment.mWho, k0Var2);
        return k0Var2;
    }

    public int hashCode() {
        return (((this.B.hashCode() * 31) + this.C.hashCode()) * 31) + this.I.hashCode();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.L = true;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.B.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.C.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.I.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
