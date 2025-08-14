package ae;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;

public final class t implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f20187a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f20188b;

    private t(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.f20187a = recyclerView;
        this.f20188b = recyclerView2;
    }

    @NonNull
    public static t a(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new t(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }
}
