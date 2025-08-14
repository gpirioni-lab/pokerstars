package ae;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;

public final class r3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f20144a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f20145b;

    private r3(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.f20144a = recyclerView;
        this.f20145b = recyclerView2;
    }

    @NonNull
    public static r3 a(@NonNull View view) {
        if (view != null) {
            RecyclerView recyclerView = (RecyclerView) view;
            return new r3(recyclerView, recyclerView);
        }
        throw new NullPointerException("rootView");
    }
}
