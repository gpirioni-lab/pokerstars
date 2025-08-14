package h6;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.b;
import com.bumptech.glide.j;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
public class k extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    private final a f11576a;

    /* renamed from: b  reason: collision with root package name */
    private final n f11577b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<k> f11578c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private j f11579d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private k f11580e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Fragment f11581f;

    private class a implements n {
        a() {
        }

        @NonNull
        public Set<j> a() {
            Set<k> b10 = k.this.b();
            HashSet hashSet = new HashSet(b10.size());
            for (k next : b10) {
                if (next.e() != null) {
                    hashSet.add(next.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    public k() {
        this(new a());
    }

    private void a(k kVar) {
        this.f11578c.add(kVar);
    }

    @TargetApi(17)
    @Nullable
    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        return this.f11581f;
    }

    @TargetApi(17)
    private boolean g(@NonNull Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(@NonNull Activity activity) {
        l();
        k p10 = b.c(activity).k().p(activity);
        this.f11580e = p10;
        if (!equals(p10)) {
            this.f11580e.a(this);
        }
    }

    private void i(k kVar) {
        this.f11578c.remove(kVar);
    }

    private void l() {
        k kVar = this.f11580e;
        if (kVar != null) {
            kVar.i(this);
            this.f11580e = null;
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(17)
    @NonNull
    public Set<k> b() {
        if (equals(this.f11580e)) {
            return Collections.unmodifiableSet(this.f11578c);
        }
        if (this.f11580e == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (k next : this.f11580e.b()) {
            if (g(next.getParentFragment())) {
                hashSet.add(next);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a c() {
        return this.f11576a;
    }

    @Nullable
    public j e() {
        return this.f11579d;
    }

    @NonNull
    public n f() {
        return this.f11577b;
    }

    /* access modifiers changed from: package-private */
    public void j(@Nullable Fragment fragment) {
        this.f11581f = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            h(fragment.getActivity());
        }
    }

    public void k(@Nullable j jVar) {
        this.f11579d = jVar;
    }

    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e10);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f11576a.c();
        l();
    }

    public void onDetach() {
        super.onDetach();
        l();
    }

    public void onStart() {
        super.onStart();
        this.f11576a.d();
    }

    public void onStop() {
        super.onStop();
        this.f11576a.e();
    }

    public String toString() {
        return super.toString() + "{parent=" + d() + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    @VisibleForTesting
    @SuppressLint({"ValidFragment"})
    k(@NonNull a aVar) {
        this.f11577b = new a();
        this.f11578c = new HashSet();
        this.f11576a = aVar;
    }
}
