package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import ld.o1;

public final class n2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f19909a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f19910b;

    private n2(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.f19909a = recyclerView;
        this.f19910b = recyclerView2;
    }

    @NonNull
    public static n2 a(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new n2(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static n2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_tournament_tickets, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RecyclerView b() {
        return this.f19909a;
    }
}
