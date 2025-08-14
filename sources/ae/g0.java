package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.pokerstars.casinog.views.MfCountryPickerView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class g0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19513a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19514b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f19515c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f19516d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MfCountryPickerView f19517e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f19518f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f19519g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19520h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f19521i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19522j;

    private g0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull MfCountryPickerView mfCountryPickerView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f19513a = constraintLayout;
        this.f19514b = button;
        this.f19515c = linearLayout;
        this.f19516d = materialCardView;
        this.f19517e = mfCountryPickerView;
        this.f19518f = imageView;
        this.f19519g = constraintLayout2;
        this.f19520h = textView;
        this.f19521i = textView2;
        this.f19522j = textView3;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        int i10 = m1.btnOk;
        Button button = (Button) b.a(view, i10);
        if (button != null) {
            i10 = m1.contentLayout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
            if (linearLayout != null) {
                i10 = m1.countryPickerLayout;
                MaterialCardView materialCardView = (MaterialCardView) b.a(view, i10);
                if (materialCardView != null) {
                    i10 = m1.cpvCountryPickerView;
                    MfCountryPickerView mfCountryPickerView = (MfCountryPickerView) b.a(view, i10);
                    if (mfCountryPickerView != null) {
                        i10 = m1.ivBanner;
                        ImageView imageView = (ImageView) b.a(view, i10);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i10 = m1.tvBottomText;
                            TextView textView = (TextView) b.a(view, i10);
                            if (textView != null) {
                                i10 = m1.tvTitle;
                                TextView textView2 = (TextView) b.a(view, i10);
                                if (textView2 != null) {
                                    i10 = m1.tvTopText;
                                    TextView textView3 = (TextView) b.a(view, i10);
                                    if (textView3 != null) {
                                        return new g0(constraintLayout, button, linearLayout, materialCardView, mfCountryPickerView, imageView, constraintLayout, textView, textView2, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_address_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19513a;
    }
}
