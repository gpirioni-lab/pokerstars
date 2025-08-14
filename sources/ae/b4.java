package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class b4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f19280a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f19281b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19282c;

    private b4(@NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull TextView textView) {
        this.f19280a = materialCardView;
        this.f19281b = materialCardView2;
        this.f19282c = textView;
    }

    @NonNull
    public static b4 a(@NonNull View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i10 = m1.tvLimit;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            return new b4(materialCardView, materialCardView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b4 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.quick_limit_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public MaterialCardView b() {
        return this.f19280a;
    }
}
