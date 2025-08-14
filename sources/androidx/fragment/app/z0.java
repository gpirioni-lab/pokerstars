package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.annotation.NonNull;

public abstract class z0 extends q0 {
    public z0(FragmentManager fragmentManager, int i10) {
        super(fragmentManager, i10);
    }

    @NonNull
    public Object i(@NonNull ViewGroup viewGroup, int i10) {
        Fragment fragment = (Fragment) super.i(viewGroup, i10);
        o0.a(fragment);
        return fragment;
    }
}
