package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.emoji.widget.EmojiTextView;
import com.pokerstars.casinog.views.RefillChipsButtonView;
import j3.a;
import ld.o1;

public final class f implements a {
    @NonNull
    public final TextView A;
    @NonNull
    public final ConstraintLayout B;
    @NonNull
    public final CardView C;
    @NonNull
    public final RefillChipsButtonView D;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19424a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f19425b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f19426c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageButton f19427d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f19428e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f19429f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19430g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f19431h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f19432i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EmojiTextView f19433j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f19434k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f19435l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f19436m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f19437n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19438o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f19439p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final FrameLayout f19440q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f19441r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ProgressBar f19442s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Group f19443t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f19444u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final SeekBar f19445v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f19446w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f19447x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final View f19448y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final EmojiTextView f19449z;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Button button, @NonNull ImageButton imageButton, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button2, @NonNull EmojiTextView emojiTextView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull FrameLayout frameLayout, @NonNull Button button3, @NonNull ProgressBar progressBar, @NonNull Group group, @NonNull TextView textView7, @NonNull SeekBar seekBar, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull View view, @NonNull EmojiTextView emojiTextView2, @NonNull TextView textView10, @NonNull ConstraintLayout constraintLayout4, @NonNull CardView cardView, @NonNull RefillChipsButtonView refillChipsButtonView) {
        this.f19424a = constraintLayout;
        this.f19425b = barrier;
        this.f19426c = button;
        this.f19427d = imageButton;
        this.f19428e = imageView;
        this.f19429f = linearLayout;
        this.f19430g = textView;
        this.f19431h = textView2;
        this.f19432i = button2;
        this.f19433j = emojiTextView;
        this.f19434k = constraintLayout2;
        this.f19435l = constraintLayout3;
        this.f19436m = textView3;
        this.f19437n = textView4;
        this.f19438o = textView5;
        this.f19439p = textView6;
        this.f19440q = frameLayout;
        this.f19441r = button3;
        this.f19442s = progressBar;
        this.f19443t = group;
        this.f19444u = textView7;
        this.f19445v = seekBar;
        this.f19446w = textView8;
        this.f19447x = textView9;
        this.f19448y = view;
        this.f19449z = emojiTextView2;
        this.A = textView10;
        this.B = constraintLayout4;
        this.C = cardView;
        this.D = refillChipsButtonView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0103, code lost:
        r1 = ld.m1.buyInTitleSeparator;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.f a(@androidx.annotation.NonNull android.view.View r34) {
        /*
            r0 = r34
            int r1 = ld.m1.buttonsBarrier
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Barrier r5 = (androidx.constraintlayout.widget.Barrier) r5
            if (r5 == 0) goto L_0x014f
            int r1 = ld.m1.buyInButton
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.Button r6 = (android.widget.Button) r6
            if (r6 == 0) goto L_0x014f
            int r1 = ld.m1.buyInCancel
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.ImageButton r7 = (android.widget.ImageButton) r7
            if (r7 == 0) goto L_0x014f
            int r1 = ld.m1.buyInCheck
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x014f
            int r1 = ld.m1.buyInCurBalanceLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            if (r9 == 0) goto L_0x014f
            int r1 = ld.m1.buyInCurBalanceTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x014f
            int r1 = ld.m1.buyInCurBalanceValue
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x014f
            int r1 = ld.m1.buyInDeposit
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            android.widget.Button r12 = (android.widget.Button) r12
            if (r12 == 0) goto L_0x014f
            int r1 = ld.m1.buyInInfo
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            androidx.emoji.widget.EmojiTextView r13 = (androidx.emoji.widget.EmojiTextView) r13
            if (r13 == 0) goto L_0x014f
            int r1 = ld.m1.buyInLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            if (r14 == 0) goto L_0x014f
            r15 = r0
            androidx.constraintlayout.widget.ConstraintLayout r15 = (androidx.constraintlayout.widget.ConstraintLayout) r15
            int r1 = ld.m1.buyInMaxText
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x014f
            int r1 = ld.m1.buyInMaxValue
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x014f
            int r1 = ld.m1.buyInMinText
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x014f
            int r1 = ld.m1.buyInMinValue
            android.view.View r2 = j3.b.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x014f
            int r1 = ld.m1.buyInMiniGameView
            android.view.View r2 = j3.b.a(r0, r1)
            r20 = r2
            android.widget.FrameLayout r20 = (android.widget.FrameLayout) r20
            if (r20 == 0) goto L_0x014f
            int r1 = ld.m1.buyInOk
            android.view.View r2 = j3.b.a(r0, r1)
            r21 = r2
            android.widget.Button r21 = (android.widget.Button) r21
            if (r21 == 0) goto L_0x014f
            int r1 = ld.m1.buyInProgressLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r22 = r2
            android.widget.ProgressBar r22 = (android.widget.ProgressBar) r22
            if (r22 == 0) goto L_0x014f
            int r1 = ld.m1.buyInRestrictedLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r23 = r2
            androidx.constraintlayout.widget.Group r23 = (androidx.constraintlayout.widget.Group) r23
            if (r23 == 0) goto L_0x014f
            int r1 = ld.m1.buyInRestrictedText
            android.view.View r2 = j3.b.a(r0, r1)
            r24 = r2
            android.widget.TextView r24 = (android.widget.TextView) r24
            if (r24 == 0) goto L_0x014f
            int r1 = ld.m1.buyInSlider
            android.view.View r2 = j3.b.a(r0, r1)
            r25 = r2
            android.widget.SeekBar r25 = (android.widget.SeekBar) r25
            if (r25 == 0) goto L_0x014f
            int r1 = ld.m1.buyInText
            android.view.View r2 = j3.b.a(r0, r1)
            r26 = r2
            android.widget.TextView r26 = (android.widget.TextView) r26
            if (r26 == 0) goto L_0x014f
            int r1 = ld.m1.buyInTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r27 = r2
            android.widget.TextView r27 = (android.widget.TextView) r27
            if (r27 == 0) goto L_0x014f
            int r1 = ld.m1.buyInTitleSeparator
            android.view.View r28 = j3.b.a(r0, r1)
            if (r28 == 0) goto L_0x014f
            int r1 = ld.m1.buyInTmoneyBalanceValue
            android.view.View r2 = j3.b.a(r0, r1)
            r29 = r2
            androidx.emoji.widget.EmojiTextView r29 = (androidx.emoji.widget.EmojiTextView) r29
            if (r29 == 0) goto L_0x014f
            int r1 = ld.m1.buyInValue
            android.view.View r2 = j3.b.a(r0, r1)
            r30 = r2
            android.widget.TextView r30 = (android.widget.TextView) r30
            if (r30 == 0) goto L_0x014f
            int r1 = ld.m1.buyInValuesLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r31 = r2
            androidx.constraintlayout.widget.ConstraintLayout r31 = (androidx.constraintlayout.widget.ConstraintLayout) r31
            if (r31 == 0) goto L_0x014f
            int r1 = ld.m1.buyInWarningLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r32 = r2
            androidx.cardview.widget.CardView r32 = (androidx.cardview.widget.CardView) r32
            if (r32 == 0) goto L_0x014f
            int r1 = ld.m1.refillChips
            android.view.View r2 = j3.b.a(r0, r1)
            r33 = r2
            com.pokerstars.casinog.views.RefillChipsButtonView r33 = (com.pokerstars.casinog.views.RefillChipsButtonView) r33
            if (r33 == 0) goto L_0x014f
            ae.f r0 = new ae.f
            r3 = r0
            r4 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
        L_0x014f:
            android.content.res.Resources r0 = r34.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.f.a(android.view.View):ae.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.buy_in_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19424a;
    }
}
