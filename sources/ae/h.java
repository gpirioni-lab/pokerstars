package ae;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class h implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19585a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f19586b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19587c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f19588d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CardView f19589e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f19590f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19591g;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull CardView cardView, @NonNull Button button, @NonNull ImageView imageView2) {
        this.f19585a = constraintLayout;
        this.f19586b = imageButton;
        this.f19587c = imageView;
        this.f19588d = constraintLayout2;
        this.f19589e = cardView;
        this.f19590f = button;
        this.f19591g = imageView2;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = m1.btnSeeAllRaces;
        ImageButton imageButton = (ImageButton) b.a(view, i10);
        if (imageButton != null) {
            i10 = m1.casinoRacesLogo;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.tcWidget;
                CardView cardView = (CardView) b.a(view, i10);
                if (cardView != null) {
                    i10 = m1.termsConditions;
                    Button button = (Button) b.a(view, i10);
                    if (button != null) {
                        i10 = m1.ukBanner;
                        ImageView imageView2 = (ImageView) b.a(view, i10);
                        if (imageView2 != null) {
                            return new h(constraintLayout, imageButton, imageView, constraintLayout, cardView, button, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
