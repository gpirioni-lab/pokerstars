package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class x1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20315a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20316b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f20317c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20318d;

    private x1(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f20315a = constraintLayout;
        this.f20316b = button;
        this.f20317c = recyclerView;
        this.f20318d = textView;
    }

    @NonNull
    public static x1 a(@NonNull View view) {
        int i10 = m1.btnAction;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.list;
            RecyclerView recyclerView = (RecyclerView) b.a(view, i10);
            if (recyclerView != null) {
                i10 = m1.tvStepDescription;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    return new x1((ConstraintLayout) view, button, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_register_to_deposit_step, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f20315a;
    }
}
