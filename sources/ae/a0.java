package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class a0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19172a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f19173b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f19174c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19175d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19176e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19177f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EmojiTextView f19178g;

    private a0(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EmojiTextView emojiTextView) {
        this.f19172a = constraintLayout;
        this.f19173b = barrier;
        this.f19174c = constraintLayout2;
        this.f19175d = imageView;
        this.f19176e = textView;
        this.f19177f = textView2;
        this.f19178g = emojiTextView;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = m1.Q;
        Barrier barrier = (Barrier) b.a(view, i10);
        if (barrier != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = m1.ivLock;
            ImageView imageView = (ImageView) b.a(view, i10);
            if (imageView != null) {
                i10 = m1.tvChangeLabel;
                TextView textView = (TextView) b.a(view, i10);
                if (textView != null) {
                    i10 = m1.tvCountry;
                    TextView textView2 = (TextView) b.a(view, i10);
                    if (textView2 != null) {
                        i10 = m1.tvFlag;
                        EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
                        if (emojiTextView != null) {
                            return new a0(constraintLayout, barrier, constraintLayout, imageView, textView, textView2, emojiTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a0 b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.country_picker_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }
}
