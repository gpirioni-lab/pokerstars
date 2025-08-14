package ae;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import j3.a;
import j3.b;
import ld.m1;

public final class y3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f20355a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final EmojiTextView f20356b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f20357c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f20358d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20359e;

    private y3(@NonNull ConstraintLayout constraintLayout, @NonNull EmojiTextView emojiTextView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f20355a = constraintLayout;
        this.f20356b = emojiTextView;
        this.f20357c = imageView;
        this.f20358d = constraintLayout2;
        this.f20359e = textView;
    }

    @NonNull
    public static y3 a(@NonNull View view) {
        int i10 = m1.f26674p3;
        EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
        if (emojiTextView != null) {
            i10 = m1.f26671f6;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = m1.Eg;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    return new y3(constraintLayout, emojiTextView, imageView, constraintLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
