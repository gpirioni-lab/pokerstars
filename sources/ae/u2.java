package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class u2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f20238a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f20239b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f20240c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f20241d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20242e;

    private u2(@NonNull MaterialCardView materialCardView, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull MaterialCardView materialCardView2, @NonNull TextView textView) {
        this.f20238a = materialCardView;
        this.f20239b = constraintLayout;
        this.f20240c = imageView;
        this.f20241d = materialCardView2;
        this.f20242e = textView;
    }

    @NonNull
    public static u2 a(@NonNull View view) {
        int i10 = m1.clSuggestedAddress;
        ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view, i10);
        if (constraintLayout != null) {
            i10 = m1.ivIcon;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                MaterialCardView materialCardView = (MaterialCardView) view;
                i10 = m1.tvSuggestedValue;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    return new u2(materialCardView, constraintLayout, imageView, materialCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.layout_suggested_address_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public MaterialCardView b() {
        return this.f20238a;
    }
}
