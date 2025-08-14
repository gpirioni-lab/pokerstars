package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import j3.a;
import ld.o1;

public final class q1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ScrollView f20077a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f20078b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f20079c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f20080d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20081e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20082f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20083g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final EditText f20084h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final EditText f20085i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ScrollView f20086j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f20087k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f20088l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f20089m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f20090n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f20091o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f20092p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f20093q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f20094r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f20095s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final View f20096t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final View f20097u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final View f20098v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final View f20099w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final View f20100x;

    private q1(@NonNull ScrollView scrollView, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull EditText editText, @NonNull EditText editText2, @NonNull ScrollView scrollView2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5) {
        this.f20077a = scrollView;
        this.f20078b = barrier;
        this.f20079c = barrier2;
        this.f20080d = textView;
        this.f20081e = textView2;
        this.f20082f = textView3;
        this.f20083g = textView4;
        this.f20084h = editText;
        this.f20085i = editText2;
        this.f20086j = scrollView2;
        this.f20087k = textView5;
        this.f20088l = textView6;
        this.f20089m = textView7;
        this.f20090n = textView8;
        this.f20091o = textView9;
        this.f20092p = textView10;
        this.f20093q = textView11;
        this.f20094r = textView12;
        this.f20095s = textView13;
        this.f20096t = view;
        this.f20097u = view2;
        this.f20098v = view3;
        this.f20099w = view4;
        this.f20100x = view5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c7, code lost:
        r1 = ld.m1.vBigBlinds;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cf, code lost:
        r1 = ld.m1.vMax;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d7, code lost:
        r1 = ld.m1.vMin;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00df, code lost:
        r1 = ld.m1.vPot;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e7, code lost:
        r1 = ld.m1.vPotPercent;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.q1 a(@androidx.annotation.NonNull android.view.View r28) {
        /*
            r0 = r28
            int r1 = ld.m1.bBigBlinds
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            androidx.constraintlayout.widget.Barrier r5 = (androidx.constraintlayout.widget.Barrier) r5
            if (r5 == 0) goto L_0x00f7
            int r1 = ld.m1.bPotPercent
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            androidx.constraintlayout.widget.Barrier r6 = (androidx.constraintlayout.widget.Barrier) r6
            if (r6 == 0) goto L_0x00f7
            int r1 = ld.m1.button1
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00f7
            int r1 = ld.m1.button2
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x00f7
            int r1 = ld.m1.button3
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00f7
            int r1 = ld.m1.button4
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00f7
            int r1 = ld.m1.etBigBlinds
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.EditText r11 = (android.widget.EditText) r11
            if (r11 == 0) goto L_0x00f7
            int r1 = ld.m1.etPotPercent
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            android.widget.EditText r12 = (android.widget.EditText) r12
            if (r12 == 0) goto L_0x00f7
            r13 = r0
            android.widget.ScrollView r13 = (android.widget.ScrollView) r13
            int r1 = ld.m1.postFlop
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x00f7
            int r1 = ld.m1.preFlop
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00f7
            int r1 = ld.m1.tvBigBlinds
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00f7
            int r1 = ld.m1.tvBigBlindsError
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00f7
            int r1 = ld.m1.tvMax
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00f7
            int r1 = ld.m1.tvMin
            android.view.View r2 = j3.b.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00f7
            int r1 = ld.m1.tvPot
            android.view.View r2 = j3.b.a(r0, r1)
            r20 = r2
            android.widget.TextView r20 = (android.widget.TextView) r20
            if (r20 == 0) goto L_0x00f7
            int r1 = ld.m1.tvPotPercent
            android.view.View r2 = j3.b.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x00f7
            int r1 = ld.m1.tvPotPercentError
            android.view.View r2 = j3.b.a(r0, r1)
            r22 = r2
            android.widget.TextView r22 = (android.widget.TextView) r22
            if (r22 == 0) goto L_0x00f7
            int r1 = ld.m1.vBigBlinds
            android.view.View r23 = j3.b.a(r0, r1)
            if (r23 == 0) goto L_0x00f7
            int r1 = ld.m1.vMax
            android.view.View r24 = j3.b.a(r0, r1)
            if (r24 == 0) goto L_0x00f7
            int r1 = ld.m1.vMin
            android.view.View r25 = j3.b.a(r0, r1)
            if (r25 == 0) goto L_0x00f7
            int r1 = ld.m1.vPot
            android.view.View r26 = j3.b.a(r0, r1)
            if (r26 == 0) goto L_0x00f7
            int r1 = ld.m1.vPotPercent
            android.view.View r27 = j3.b.a(r0, r1)
            if (r27 == 0) goto L_0x00f7
            ae.q1 r0 = new ae.q1
            r3 = r0
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r0
        L_0x00f7:
            android.content.res.Resources r0 = r28.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.q1.a(android.view.View):ae.q1");
    }

    @NonNull
    public static q1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_poker_betting_buttons, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ScrollView b() {
        return this.f20077a;
    }
}
