package ae;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.emoji.widget.EmojiTextView;
import com.pokerstars.casinog.views.ImageViewWithTopRightNudge;
import j3.a;
import j3.b;
import ld.m1;

public final class z3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f20414a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f20415b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatImageView f20416c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20417d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageViewWithTopRightNudge f20418e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f20419f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EmojiTextView f20420g;

    private z3(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull AppCompatImageView appCompatImageView, @NonNull TextView textView2, @NonNull ImageViewWithTopRightNudge imageViewWithTopRightNudge, @NonNull RelativeLayout relativeLayout2, @NonNull EmojiTextView emojiTextView) {
        this.f20414a = relativeLayout;
        this.f20415b = textView;
        this.f20416c = appCompatImageView;
        this.f20417d = textView2;
        this.f20418e = imageViewWithTopRightNudge;
        this.f20419f = relativeLayout2;
        this.f20420g = emojiTextView;
    }

    @NonNull
    public static z3 a(@NonNull View view) {
        int i10 = m1.f26670b3;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.customIcon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) b.a(view, i10);
            if (appCompatImageView != null) {
                i10 = m1.f26674p3;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    i10 = m1.f26671f6;
                    ImageViewWithTopRightNudge imageViewWithTopRightNudge = (ImageViewWithTopRightNudge) b.a(view, i10);
                    if (imageViewWithTopRightNudge != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i10 = m1.Eg;
                        EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
                        if (emojiTextView != null) {
                            return new z3(relativeLayout, textView, appCompatImageView, textView2, imageViewWithTopRightNudge, relativeLayout, emojiTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
