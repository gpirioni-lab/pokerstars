package ae;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji.widget.EmojiTextView;
import com.google.android.flexbox.FlexboxLayout;
import j3.a;
import j3.b;
import ld.m1;

public final class s3 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f20179a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FlexboxLayout f20180b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final EmojiTextView f20181c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f20182d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f20183e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20184f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20185g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f20186h;

    private s3(@NonNull LinearLayout linearLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull EmojiTextView emojiTextView, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout4) {
        this.f20179a = linearLayout;
        this.f20180b = flexboxLayout;
        this.f20181c = emojiTextView;
        this.f20182d = linearLayout2;
        this.f20183e = linearLayout3;
        this.f20184f = textView;
        this.f20185g = textView2;
        this.f20186h = linearLayout4;
    }

    @NonNull
    public static s3 a(@NonNull View view) {
        int i10 = m1.badgeContainer;
        FlexboxLayout flexboxLayout = (FlexboxLayout) b.a(view, i10);
        if (flexboxLayout != null) {
            i10 = m1.buyInLabel;
            EmojiTextView emojiTextView = (EmojiTextView) b.a(view, i10);
            if (emojiTextView != null) {
                i10 = m1.firstBuyInBar;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i10);
                if (linearLayout != null) {
                    LinearLayout linearLayout2 = (LinearLayout) view;
                    i10 = m1.satelliteLabel;
                    TextView textView = (TextView) b.a(view, i10);
                    if (textView != null) {
                        i10 = m1.satelliteLink;
                        TextView textView2 = (TextView) b.a(view, i10);
                        if (textView2 != null) {
                            i10 = m1.secondBuyInBar;
                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i10);
                            if (linearLayout3 != null) {
                                return new s3(linearLayout2, flexboxLayout, emojiTextView, linearLayout, linearLayout2, textView, textView2, linearLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
