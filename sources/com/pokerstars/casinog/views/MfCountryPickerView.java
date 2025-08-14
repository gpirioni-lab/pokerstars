package com.pokerstars.casinog.views;

import ae.a0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import be.h;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import we.f0;
import ze.o;
import ze.p;
import ze.q;
import ze.r;
import ze.s;

public final class MfCountryPickerView extends FrameLayout {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a0 f30581a = a0.b(LayoutInflater.from(getContext()), this, true);

    /* renamed from: b  reason: collision with root package name */
    private String f30582b;

    public static final class a implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfCountryPickerView f30583a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f30584b;

        a(MfCountryPickerView mfCountryPickerView, Function0<Unit> function0) {
            this.f30583a = mfCountryPickerView;
            this.f30584b = function0;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f30583a.f30581a.f19174c.setEnabled(true);
            this.f30584b.invoke();
        }
    }

    public MfCountryPickerView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static /* synthetic */ void h(MfCountryPickerView mfCountryPickerView, boolean z10, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        mfCountryPickerView.g(z10, str, function0);
    }

    /* access modifiers changed from: private */
    public static final void i(MfCountryPickerView mfCountryPickerView, View view) {
        mfCountryPickerView.n();
    }

    /* access modifiers changed from: private */
    public static final void j(MfCountryPickerView mfCountryPickerView, View view) {
        mfCountryPickerView.n();
    }

    /* access modifiers changed from: private */
    public static final void k(MfCountryPickerView mfCountryPickerView, View view) {
        mfCountryPickerView.n();
    }

    /* access modifiers changed from: private */
    public static final void l(MfCountryPickerView mfCountryPickerView, View view) {
        mfCountryPickerView.n();
    }

    /* access modifiers changed from: private */
    public static final void m(MfCountryPickerView mfCountryPickerView, Function0 function0, View view) {
        mfCountryPickerView.f30581a.f19174c.setEnabled(false);
        g3.F(h.f20635h0.a(), Navigator.AnimationType.DEFAULT, new a(mfCountryPickerView, function0));
    }

    private final void n() {
        f0.o(f0.f28664a, z2.r("TXTMOB_Country_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f30582b, 30, (Object) null);
    }

    public final void g(boolean z10, String str, Function0<Unit> function0) {
        this.f30582b = str;
        if (z10) {
            a0 a0Var = this.f30581a;
            a0Var.f19174c.setOnClickListener(new o(this));
            a0Var.f19177f.setOnClickListener(new p(this));
            a0Var.f19178g.setOnClickListener(new q(this));
            a0Var.f19175d.setOnClickListener(new r(this));
        } else if (function0 != null) {
            this.f30581a.f19174c.setOnClickListener(new s(this, function0));
        }
        o();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r4 == true) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
            r5 = this;
            com.pokerstars.mf.MfRAMService r0 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.UserInfo r0 = r0.F2()
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getCountryCode()
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            com.pokerstars.mf.MfRAMService r1 = com.pokerstars.mf.MfRAMService.R1()
            le.i r1 = r1.q2()
            java.lang.String r1 = r1.c()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x002c
            int r4 = r0.length()
            if (r4 <= 0) goto L_0x0028
            r4 = 1
            goto L_0x0029
        L_0x0028:
            r4 = 0
        L_0x0029:
            if (r4 != r2) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r2 = 0
        L_0x002d:
            if (r2 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            le.i r1 = new le.i
            r1.<init>(r0)
            ae.a0 r2 = r5.f30581a
            android.widget.TextView r2 = r2.f19177f
            java.lang.String r1 = r1.c()
            java.lang.String r1 = we.a.f(r1)
            r2.setText(r1)
            java.lang.String r0 = we.p1.k(r0)
            ae.a0 r1 = r5.f30581a
            androidx.emoji.widget.EmojiTextView r1 = r1.f19178g
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.MfCountryPickerView.o():void");
    }
}
