package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import com.google.android.material.card.MaterialCardView;
import com.pokerstars.casinog.views.AspectRatioImageView;
import j3.a;
import j3.b;
import ld.m1;

public final class q implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f20052a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final EmojiTextView f20053b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatTextView f20054c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f20055d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f20056e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AspectRatioImageView f20057f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f20058g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f20059h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final EmojiTextView f20060i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EmojiTextView f20061j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final EmojiTextView f20062k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final EmojiTextView f20063l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f20064m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f20065n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Barrier f20066o;

    private q(@NonNull MaterialCardView materialCardView, @NonNull EmojiTextView emojiTextView, @NonNull AppCompatTextView appCompatTextView, @NonNull MaterialCardView materialCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull AspectRatioImageView aspectRatioImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull EmojiTextView emojiTextView2, @NonNull EmojiTextView emojiTextView3, @NonNull EmojiTextView emojiTextView4, @NonNull EmojiTextView emojiTextView5, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull Barrier barrier) {
        this.f20052a = materialCardView;
        this.f20053b = emojiTextView;
        this.f20054c = appCompatTextView;
        this.f20055d = materialCardView2;
        this.f20056e = constraintLayout;
        this.f20057f = aspectRatioImageView;
        this.f20058g = constraintLayout2;
        this.f20059h = imageView;
        this.f20060i = emojiTextView2;
        this.f20061j = emojiTextView3;
        this.f20062k = emojiTextView4;
        this.f20063l = emojiTextView5;
        this.f20064m = imageView2;
        this.f20065n = textView;
        this.f20066o = barrier;
    }

    @NonNull
    public static q a(@NonNull View view) {
        View view2 = view;
        int i10 = m1.badge_container;
        EmojiTextView emojiTextView = (EmojiTextView) b.a(view2, i10);
        if (emojiTextView != null) {
            i10 = m1.bottom_panel;
            AppCompatTextView appCompatTextView = (AppCompatTextView) b.a(view2, i10);
            if (appCompatTextView != null) {
                MaterialCardView materialCardView = (MaterialCardView) view2;
                i10 = m1.content_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) b.a(view2, i10);
                if (constraintLayout != null) {
                    i10 = m1.f26671f6;
                    AspectRatioImageView aspectRatioImageView = (AspectRatioImageView) b.a(view2, i10);
                    if (aspectRatioImageView != null) {
                        i10 = m1.mainLayout;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) b.a(view2, i10);
                        if (constraintLayout2 != null) {
                            i10 = m1.overlay_image;
                            ImageView imageView = (ImageView) b.a(view2, i10);
                            if (imageView != null) {
                                i10 = m1.text_center;
                                EmojiTextView emojiTextView2 = (EmojiTextView) b.a(view2, i10);
                                if (emojiTextView2 != null) {
                                    i10 = m1.text_left;
                                    EmojiTextView emojiTextView3 = (EmojiTextView) b.a(view2, i10);
                                    if (emojiTextView3 != null) {
                                        i10 = m1.text_right;
                                        EmojiTextView emojiTextView4 = (EmojiTextView) b.a(view2, i10);
                                        if (emojiTextView4 != null) {
                                            i10 = m1.text_title;
                                            EmojiTextView emojiTextView5 = (EmojiTextView) b.a(view2, i10);
                                            if (emojiTextView5 != null) {
                                                i10 = m1.tickets_image;
                                                ImageView imageView2 = (ImageView) b.a(view2, i10);
                                                if (imageView2 != null) {
                                                    i10 = m1.top_right_icon_banner;
                                                    TextView textView = (TextView) b.a(view2, i10);
                                                    if (textView != null) {
                                                        i10 = m1.values_barrier;
                                                        Barrier barrier = (Barrier) b.a(view2, i10);
                                                        if (barrier != null) {
                                                            return new q(materialCardView, emojiTextView, appCompatTextView, materialCardView, constraintLayout, aspectRatioImageView, constraintLayout2, imageView, emojiTextView2, emojiTextView3, emojiTextView4, emojiTextView5, imageView2, textView, barrier);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
