package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class d4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19381a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19382b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19383c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19384d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageSwitcher f19385e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f19386f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final e4 f19387g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f19388h;

    private d4(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageSwitcher imageSwitcher, @NonNull ConstraintLayout constraintLayout2, @NonNull e4 e4Var, @NonNull ImageView imageView4) {
        this.f19381a = constraintLayout;
        this.f19382b = imageView;
        this.f19383c = imageView2;
        this.f19384d = imageView3;
        this.f19385e = imageSwitcher;
        this.f19386f = constraintLayout2;
        this.f19387g = e4Var;
        this.f19388h = imageView4;
    }

    @NonNull
    public static d4 a(@NonNull View view) {
        int i10 = m1.f26671f6;
        ImageView imageView = (ImageView) b.a(view, i10);
        if (imageView != null) {
            i10 = m1.imageIn;
            ImageView imageView2 = (ImageView) b.a(view, i10);
            if (imageView2 != null) {
                i10 = m1.imageOut;
                ImageView imageView3 = (ImageView) b.a(view, i10);
                if (imageView3 != null) {
                    i10 = m1.imageSwitcher;
                    ImageSwitcher imageSwitcher = (ImageSwitcher) b.a(view, i10);
                    if (imageSwitcher != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = m1.responsibleGamingMessageTextView;
                        View a10 = b.a(view, i10);
                        if (a10 != null) {
                            e4 a11 = e4.a(a10);
                            i10 = m1.secondaryIcon;
                            ImageView imageView4 = (ImageView) b.a(view, i10);
                            if (imageView4 != null) {
                                return new d4(constraintLayout, imageView, imageView2, imageView3, imageSwitcher, constraintLayout, a11, imageView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d4 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.responsible_gaming_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
