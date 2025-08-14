package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import ld.o1;

public final class e0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f19391a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f19392b;

    private e0(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.f19391a = recyclerView;
        this.f19392b = recyclerView2;
    }

    @NonNull
    public static e0 a(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new e0(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.environment_switch_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RecyclerView b() {
        return this.f19391a;
    }
}
