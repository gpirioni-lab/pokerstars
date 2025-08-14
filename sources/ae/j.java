package ae;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import com.pokerstars.casinog.views.ImageViewWithTopRightNudge;
import j3.a;
import j3.b;
import ld.m1;

public final class j implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19665a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19666b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19667c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageViewWithTopRightNudge f19668d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EmojiTextView f19669e;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ImageViewWithTopRightNudge imageViewWithTopRightNudge, @NonNull EmojiTextView emojiTextView) {
        this.f19665a = constraintLayout;
        this.f19666b = constraintLayout2;
        this.f19667c = textView;
        this.f19668d = imageViewWithTopRightNudge;
        this.f19669e = emojiTextView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = m1.f26674p3;
        TextView textView = (TextView) b.a(view, i10);
        if (textView != null) {
            i10 = m1.f26671f6;
            ImageViewWithTopRightNudge imageViewWithTopRightNudge = (ImageViewWithTopRightNudge) b.a(view, i10);
            if (imageViewWithTopRightNudge != null) {
                i10 = m1.Eg;
                EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
                if (emojiTextView != null) {
                    return new j(constraintLayout, constraintLayout, textView, imageViewWithTopRightNudge, emojiTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
