package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j3.a;
import ld.o1;
import org.cocos2dx.lib.ResizeLayout;

public final class t1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ResizeLayout f20197a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ResizeLayout f20198b;

    private t1(@NonNull ResizeLayout resizeLayout, @NonNull ResizeLayout resizeLayout2) {
        this.f20197a = resizeLayout;
        this.f20198b = resizeLayout2;
    }

    @NonNull
    public static t1 a(@NonNull View view) {
        if (view != null) {
            ResizeLayout resizeLayout = (ResizeLayout) view;
            return new t1(resizeLayout, resizeLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static t1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_poker_table, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ResizeLayout b() {
        return this.f20197a;
    }
}
