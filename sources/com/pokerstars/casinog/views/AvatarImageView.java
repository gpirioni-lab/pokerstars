package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.URLUtil;
import androidx.appcompat.widget.AppCompatImageView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.t6;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.squareup.picasso.e;
import com.squareup.picasso.u;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import we.o0;
import we.p;

public final class AvatarImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private t6 f30457a;

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AvatarImageView f30458a;

        a(AvatarImageView avatarImageView) {
            this.f30458a = avatarImageView;
        }

        public void N(long j10, long j11) {
            this.f30458a.d(MfRAMService.R1().Q1(j11));
        }
    }

    public AvatarImageView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public final void d(String str) {
        if (!MfRAMService.R1().B3() || !URLUtil.isValidUrl(str)) {
            u i10 = u.i();
            int i11 = k1.profile_default_icon;
            i10.m(i11).x(new p()).r(i11).l(this, (e) null);
            return;
        }
        o0.h(str).x(new p()).r(k1.profile_default_icon).l(this, o0.e(str));
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        d(MfRAMService.R1().P1(StyleConstants.SystemFontNames.DEFAULT));
        this.f30457a = new a(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f30457a = null;
        super.onDetachedFromWindow();
    }
}
