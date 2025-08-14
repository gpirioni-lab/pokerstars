package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class k2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19765a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final i1 f19766b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f19767c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f19768d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f19769e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f19770f;

    private k2(@NonNull FrameLayout frameLayout, @NonNull i1 i1Var, @NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView, @NonNull Button button) {
        this.f19765a = frameLayout;
        this.f19766b = i1Var;
        this.f19767c = constraintLayout;
        this.f19768d = frameLayout2;
        this.f19769e = recyclerView;
        this.f19770f = button;
    }

    @NonNull
    public static k2 a(@NonNull View view) {
        int i10 = m1.includeMaintenance;
        View a10 = b.a(view, i10);
        if (a10 != null) {
            i1 a11 = i1.a(a10);
            i10 = m1.mainLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
            if (constraintLayout != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i10 = m1.recyclerView;
                RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
                if (recyclerView != null) {
                    i10 = m1.register;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        return new k2(frameLayout, a11, constraintLayout, frameLayout, recyclerView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_tournament_details, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public FrameLayout b() {
        return this.f19765a;
    }
}
