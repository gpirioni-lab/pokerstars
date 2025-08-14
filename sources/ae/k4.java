package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.SpriteImageView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class k4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f19780a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f19781b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final SpriteImageView f19782c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final SpriteImageView f19783d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final SpriteImageView f19784e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final SpriteImageView f19785f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final SpriteImageView f19786g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final SpriteImageView f19787h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f19788i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f19789j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RelativeLayout f19790k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final FrameLayout f19791l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19792m;

    private k4(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull SpriteImageView spriteImageView, @NonNull SpriteImageView spriteImageView2, @NonNull SpriteImageView spriteImageView3, @NonNull SpriteImageView spriteImageView4, @NonNull SpriteImageView spriteImageView5, @NonNull SpriteImageView spriteImageView6, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout2, @NonNull TextView textView) {
        this.f19780a = frameLayout;
        this.f19781b = linearLayout;
        this.f19782c = spriteImageView;
        this.f19783d = spriteImageView2;
        this.f19784e = spriteImageView3;
        this.f19785f = spriteImageView4;
        this.f19786g = spriteImageView5;
        this.f19787h = spriteImageView6;
        this.f19788i = imageView;
        this.f19789j = imageView2;
        this.f19790k = relativeLayout;
        this.f19791l = frameLayout2;
        this.f19792m = textView;
    }

    @NonNull
    public static k4 a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.btnCardsLayout;
        LinearLayout linearLayout = (LinearLayout) b.a(view2, i10);
        if (linearLayout != null) {
            i10 = m1.btnImage1;
            SpriteImageView spriteImageView = (SpriteImageView) b.a(view2, i10);
            if (spriteImageView != null) {
                i10 = m1.btnImage2;
                SpriteImageView spriteImageView2 = (SpriteImageView) b.a(view2, i10);
                if (spriteImageView2 != null) {
                    i10 = m1.btnImage3;
                    SpriteImageView spriteImageView3 = (SpriteImageView) b.a(view2, i10);
                    if (spriteImageView3 != null) {
                        i10 = m1.btnImage4;
                        SpriteImageView spriteImageView4 = (SpriteImageView) b.a(view2, i10);
                        if (spriteImageView4 != null) {
                            i10 = m1.btnImage5;
                            SpriteImageView spriteImageView5 = (SpriteImageView) b.a(view2, i10);
                            if (spriteImageView5 != null) {
                                i10 = m1.btnImage6;
                                SpriteImageView spriteImageView6 = (SpriteImageView) b.a(view2, i10);
                                if (spriteImageView6 != null) {
                                    i10 = m1.btnImageTemplate;
                                    ImageView imageView = (ImageView) b.a(view2, i10);
                                    if (imageView != null) {
                                        i10 = m1.btnTableBg;
                                        ImageView imageView2 = (ImageView) b.a(view2, i10);
                                        if (imageView2 != null) {
                                            i10 = m1.btnTableLayout;
                                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view2, i10);
                                            if (relativeLayout != null) {
                                                FrameLayout frameLayout = (FrameLayout) view2;
                                                i10 = m1.tvCompactTag;
                                                TextView textView = (TextView) b.a(view2, i10);
                                                if (textView != null) {
                                                    return new k4(frameLayout, linearLayout, spriteImageView, spriteImageView2, spriteImageView3, spriteImageView4, spriteImageView5, spriteImageView6, imageView, imageView2, relativeLayout, frameLayout, textView);
                                                }
                                            }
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

    @NonNull
    public static k4 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.table_icon, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
