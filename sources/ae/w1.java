package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class w1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20284a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f20285b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f20286c;

    private w1(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar, @NonNull ViewPager2 viewPager2) {
        this.f20284a = constraintLayout;
        this.f20285b = progressBar;
        this.f20286c = viewPager2;
    }

    @NonNull
    public static w1 a(@NonNull View view) {
        int i10 = m1.progress;
        ProgressBar progressBar = (ProgressBar) b.a(view, i10);
        if (progressBar != null) {
            i10 = m1.viewPager;
            ViewPager2 viewPager2 = (ViewPager2) b.a(view, i10);
            if (viewPager2 != null) {
                return new w1((ConstraintLayout) view, progressBar, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_register_to_deposit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20284a;
    }
}
