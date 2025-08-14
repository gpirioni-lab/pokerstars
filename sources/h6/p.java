package h6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.b;
import com.bumptech.glide.j;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class p extends Fragment {
    private final a I;
    private final n K;
    private final Set<p> L;
    @Nullable
    private p O;
    @Nullable
    private j P;
    @Nullable
    private Fragment Q;

    private class a implements n {
        a() {
        }

        @NonNull
        public Set<j> a() {
            Set<p> z02 = p.this.z0();
            HashSet hashSet = new HashSet(z02.size());
            for (p next : z02) {
                if (next.C0() != null) {
                    hashSet.add(next.C0());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + p.this + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    public p() {
        this(new a());
    }

    @Nullable
    private Fragment B0() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        return this.Q;
    }

    @Nullable
    private static FragmentManager E0(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean F0(@NonNull Fragment fragment) {
        Fragment B0 = B0();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(B0)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void G0(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        K0();
        p r10 = b.c(context).k().r(context, fragmentManager);
        this.O = r10;
        if (!equals(r10)) {
            this.O.y0(this);
        }
    }

    private void H0(p pVar) {
        this.L.remove(pVar);
    }

    private void K0() {
        p pVar = this.O;
        if (pVar != null) {
            pVar.H0(this);
            this.O = null;
        }
    }

    private void y0(p pVar) {
        this.L.add(pVar);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a A0() {
        return this.I;
    }

    @Nullable
    public j C0() {
        return this.P;
    }

    @NonNull
    public n D0() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    public void I0(@Nullable Fragment fragment) {
        FragmentManager E0;
        this.Q = fragment;
        if (fragment != null && fragment.getContext() != null && (E0 = E0(fragment)) != null) {
            G0(fragment.getContext(), E0);
        }
    }

    public void J0(@Nullable j jVar) {
        this.P = jVar;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager E0 = E0(this);
        if (E0 != null) {
            try {
                G0(getContext(), E0);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e10);
                }
            }
        } else if (Log.isLoggable("SupportRMFragment", 5)) {
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.I.c();
        K0();
    }

    public void onDetach() {
        super.onDetach();
        this.Q = null;
        K0();
    }

    public void onStart() {
        super.onStart();
        this.I.d();
    }

    public void onStop() {
        super.onStop();
        this.I.e();
    }

    public String toString() {
        return super.toString() + "{parent=" + B0() + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Set<p> z0() {
        p pVar = this.O;
        if (pVar == null) {
            return Collections.emptySet();
        }
        if (equals(pVar)) {
            return Collections.unmodifiableSet(this.L);
        }
        HashSet hashSet = new HashSet();
        for (p next : this.O.z0()) {
            if (F0(next.B0())) {
                hashSet.add(next);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @VisibleForTesting
    @SuppressLint({"ValidFragment"})
    public p(@NonNull a aVar) {
        this.K = new a();
        this.L = new HashSet();
        this.I = aVar;
    }
}
