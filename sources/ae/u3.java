package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class u3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20243a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f20244b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f20245c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f20246d;

    private u3(@NonNull ConstraintLayout constraintLayout, @Nullable ImageView imageView, @NonNull RecyclerView recyclerView, @Nullable NestedScrollView nestedScrollView) {
        this.f20243a = constraintLayout;
        this.f20244b = imageView;
        this.f20245c = recyclerView;
        this.f20246d = nestedScrollView;
    }

    @NonNull
    public static u3 a(@NonNull View view) {
        ImageView imageView = (ImageView) b.a(view, m1.landBg);
        int i10 = m1.recyclerView;
        RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
        if (recyclerView != null) {
            return new u3((ConstraintLayout) view, imageView, recyclerView, (NestedScrollView) b.a(view, m1.statsLayout));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u3 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.poker_pp_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20243a;
    }
}
