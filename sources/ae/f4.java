package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import j3.a;
import j3.b;
import ld.m1;
import ld.o1;

public final class f4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19469a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f19470b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final EmojiTextView f19471c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19472d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f19473e;

    private f4(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull EmojiTextView emojiTextView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f19469a = constraintLayout;
        this.f19470b = constraintLayout2;
        this.f19471c = emojiTextView;
        this.f19472d = textView;
        this.f19473e = textView2;
    }

    @NonNull
    public static f4 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = m1.tvFlag;
        EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
        if (emojiTextView != null) {
            i10 = m1.tvHint;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = m1.tvLabel;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new f4(constraintLayout, constraintLayout, emojiTextView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f4 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.selection_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19469a;
    }
}
