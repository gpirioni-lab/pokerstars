package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.emoji.widget.EmojiTextView;
import j3.a;
import ld.o1;

public final class n4 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19917a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f19918b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19919c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f19920d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CardView f19921e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageButton f19922f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f19923g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Barrier f19924h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19925i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19926j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final EmojiTextView f19927k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final EmojiTextView f19928l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f19929m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19930n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final EditText f19931o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ProgressBar f19932p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f19933q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final View f19934r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final EmojiTextView f19935s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Button f19936t;

    private n4(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Button button, @NonNull TextView textView, @NonNull CardView cardView, @NonNull ImageButton imageButton, @NonNull ImageView imageView, @NonNull Barrier barrier2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull EmojiTextView emojiTextView, @NonNull EmojiTextView emojiTextView2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView3, @NonNull EditText editText, @NonNull ProgressBar progressBar, @NonNull TextView textView4, @NonNull View view, @NonNull EmojiTextView emojiTextView3, @NonNull Button button2) {
        this.f19917a = constraintLayout;
        this.f19918b = barrier;
        this.f19919c = button;
        this.f19920d = textView;
        this.f19921e = cardView;
        this.f19922f = imageButton;
        this.f19923g = imageView;
        this.f19924h = barrier2;
        this.f19925i = constraintLayout2;
        this.f19926j = textView2;
        this.f19927k = emojiTextView;
        this.f19928l = emojiTextView2;
        this.f19929m = constraintLayout3;
        this.f19930n = textView3;
        this.f19931o = editText;
        this.f19932p = progressBar;
        this.f19933q = textView4;
        this.f19934r = view;
        this.f19935s = emojiTextView3;
        this.f19936t = button2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00af, code lost:
        r1 = ld.m1.titleSeparator;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.n4 a(@androidx.annotation.NonNull android.view.View r24) {
        /*
            r0 = r24
            int r1 = ld.m1.balanceBarrier
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Barrier r5 = (androidx.constraintlayout.widget.Barrier) r5
            if (r5 == 0) goto L_0x00d8
            int r1 = ld.m1.bottomButton
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.Button r6 = (android.widget.Button) r6
            if (r6 == 0) goto L_0x00d8
            int r1 = ld.m1.buyInLimitInfo
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00d8
            int r1 = ld.m1.buyInWarningLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            androidx.cardview.widget.CardView r8 = (androidx.cardview.widget.CardView) r8
            if (r8 == 0) goto L_0x00d8
            int r1 = ld.m1.cancel
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.ImageButton r9 = (android.widget.ImageButton) r9
            if (r9 == 0) goto L_0x00d8
            int r1 = ld.m1.check
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            if (r10 == 0) goto L_0x00d8
            int r1 = ld.m1.contentBarrier
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            androidx.constraintlayout.widget.Barrier r11 = (androidx.constraintlayout.widget.Barrier) r11
            if (r11 == 0) goto L_0x00d8
            int r1 = ld.m1.contentLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            if (r12 == 0) goto L_0x00d8
            int r1 = ld.m1.curBalanceTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x00d8
            int r1 = ld.m1.curBalanceValue
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            androidx.emoji.widget.EmojiTextView r14 = (androidx.emoji.widget.EmojiTextView) r14
            if (r14 == 0) goto L_0x00d8
            int r1 = ld.m1.C6
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            androidx.emoji.widget.EmojiTextView r15 = (androidx.emoji.widget.EmojiTextView) r15
            if (r15 == 0) goto L_0x00d8
            r16 = r0
            androidx.constraintlayout.widget.ConstraintLayout r16 = (androidx.constraintlayout.widget.ConstraintLayout) r16
            int r1 = ld.m1.option
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00d8
            int r1 = ld.m1.password
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            android.widget.EditText r18 = (android.widget.EditText) r18
            if (r18 == 0) goto L_0x00d8
            int r1 = ld.m1.progress
            android.view.View r2 = j3.b.a(r0, r1)
            r19 = r2
            android.widget.ProgressBar r19 = (android.widget.ProgressBar) r19
            if (r19 == 0) goto L_0x00d8
            int r1 = ld.m1.Eg
            android.view.View r2 = j3.b.a(r0, r1)
            r20 = r2
            android.widget.TextView r20 = (android.widget.TextView) r20
            if (r20 == 0) goto L_0x00d8
            int r1 = ld.m1.titleSeparator
            android.view.View r21 = j3.b.a(r0, r1)
            if (r21 == 0) goto L_0x00d8
            int r1 = ld.m1.tmoneyBalanceValue
            android.view.View r2 = j3.b.a(r0, r1)
            r22 = r2
            androidx.emoji.widget.EmojiTextView r22 = (androidx.emoji.widget.EmojiTextView) r22
            if (r22 == 0) goto L_0x00d8
            int r1 = ld.m1.topButton
            android.view.View r2 = j3.b.a(r0, r1)
            r23 = r2
            android.widget.Button r23 = (android.widget.Button) r23
            if (r23 == 0) goto L_0x00d8
            ae.n4 r0 = new ae.n4
            r3 = r0
            r4 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
        L_0x00d8:
            android.content.res.Resources r0 = r24.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.n4.a(android.view.View):ae.n4");
    }

    @NonNull
    public static n4 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.tournament_buy_in_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19917a;
    }
}
