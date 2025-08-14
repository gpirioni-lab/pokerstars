package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import j3.a;
import ld.o1;

public final class d1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f19342a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CardView f19343b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f19344c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f19345d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final SwitchCompat f19346e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final SwitchCompat f19347f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final SwitchCompat f19348g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final SwitchCompat f19349h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final SwitchCompat f19350i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EditText f19351j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f19352k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f19353l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final View f19354m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final SwitchCompat f19355n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f19356o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f19357p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final CoordinatorLayout f19358q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f19359r;

    private d1(@NonNull CoordinatorLayout coordinatorLayout, @NonNull CardView cardView, @NonNull ImageView imageView, @NonNull Button button, @NonNull SwitchCompat switchCompat, @NonNull SwitchCompat switchCompat2, @NonNull SwitchCompat switchCompat3, @NonNull SwitchCompat switchCompat4, @NonNull SwitchCompat switchCompat5, @NonNull EditText editText, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull SwitchCompat switchCompat6, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TextView textView5) {
        this.f19342a = coordinatorLayout;
        this.f19343b = cardView;
        this.f19344c = imageView;
        this.f19345d = button;
        this.f19346e = switchCompat;
        this.f19347f = switchCompat2;
        this.f19348g = switchCompat3;
        this.f19349h = switchCompat4;
        this.f19350i = switchCompat5;
        this.f19351j = editText;
        this.f19352k = textView;
        this.f19353l = textView2;
        this.f19354m = view;
        this.f19355n = switchCompat6;
        this.f19356o = textView3;
        this.f19357p = textView4;
        this.f19358q = coordinatorLayout2;
        this.f19359r = textView5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r1 = ld.m1.gdpr_safer_gambling_divider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.d1 a(@androidx.annotation.NonNull android.view.View r22) {
        /*
            r0 = r22
            int r1 = ld.m1.cvPlayMoneyInfo
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            androidx.cardview.widget.CardView r5 = (androidx.cardview.widget.CardView) r5
            if (r5 == 0) goto L_0x00c0
            int r1 = ld.m1.gdprBadges
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_done_button
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_eula
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            androidx.appcompat.widget.SwitchCompat r8 = (androidx.appcompat.widget.SwitchCompat) r8
            if (r8 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_game_rules
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            androidx.appcompat.widget.SwitchCompat r9 = (androidx.appcompat.widget.SwitchCompat) r9
            if (r9 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_gaming_account
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            androidx.appcompat.widget.SwitchCompat r10 = (androidx.appcompat.widget.SwitchCompat) r10
            if (r10 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_marketing
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            androidx.appcompat.widget.SwitchCompat r11 = (androidx.appcompat.widget.SwitchCompat) r11
            if (r11 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_privacy
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            androidx.appcompat.widget.SwitchCompat r12 = (androidx.appcompat.widget.SwitchCompat) r12
            if (r12 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_promo_code
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.EditText r13 = (android.widget.EditText) r13
            if (r13 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_protection
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_safer_gambling
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_safer_gambling_divider
            android.view.View r16 = j3.b.a(r0, r1)
            if (r16 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_select_all
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            androidx.appcompat.widget.SwitchCompat r17 = (androidx.appcompat.widget.SwitchCompat) r17
            if (r17 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_tap_to_learn
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00c0
            int r1 = ld.m1.gdpr_title
            android.view.View r2 = j3.b.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00c0
            r20 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r20 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r20
            int r1 = ld.m1.tvInfo
            android.view.View r2 = j3.b.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x00c0
            ae.d1 r0 = new ae.d1
            r3 = r0
            r4 = r20
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        L_0x00c0:
            android.content.res.Resources r0 = r22.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.d1.a(android.view.View):ae.d1");
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_gdpr, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.f19342a;
    }
}
