package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.b;
import ld.m1;

public final class a implements j3.a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19162a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19163b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19164c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f19165d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19166e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f19167f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final AppCompatImageView f19168g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f19169h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f19170i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f19171j;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView4, @NonNull LinearLayout linearLayout3) {
        this.f19162a = constraintLayout;
        this.f19163b = imageView;
        this.f19164c = imageView2;
        this.f19165d = linearLayout;
        this.f19166e = imageView3;
        this.f19167f = linearLayout2;
        this.f19168g = appCompatImageView;
        this.f19169h = relativeLayout;
        this.f19170i = imageView4;
        this.f19171j = linearLayout3;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = m1.back;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            i10 = m1.backgroundView;
            ImageView imageView2 = (ImageView) b.a(view, i10);
            if (imageView2 != null) {
                i10 = m1.baseLayout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
                if (linearLayout != null) {
                    i10 = m1.btnAddAvatar;
                    ImageView imageView3 = (ImageView) b.a(view, i10);
                    if (imageView3 != null) {
                        i10 = m1.buttonsLayout;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i10);
                        if (linearLayout2 != null) {
                            i10 = m1.f26671f6;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
                            if (appCompatImageView != null) {
                                i10 = m1.iconLayout;
                                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i10);
                                if (relativeLayout != null) {
                                    i10 = m1.iconOverlay;
                                    ImageView imageView4 = (ImageView) b.a(view, i10);
                                    if (imageView4 != null) {
                                        i10 = m1.infoLayout;
                                        LinearLayout linearLayout3 = (LinearLayout) b.a(view, i10);
                                        if (linearLayout3 != null) {
                                            return new a((ConstraintLayout) view, imageView, imageView2, linearLayout, imageView3, linearLayout2, appCompatImageView, relativeLayout, imageView4, linearLayout3);
                                        }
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
}
