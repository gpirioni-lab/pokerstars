package com.pokerstars.casinog.views.viewholders;

import ae.h;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import cf.l;
import cf.t0;
import cf.u0;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.squareup.picasso.u;
import hf.i;
import kotlin.jvm.internal.Intrinsics;
import ld.k1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import rk.a;
import tf.q;
import tf.y;
import we.g0;
import we.o0;

public final class RacesHeaderViewHolder extends l {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f30724d;

    public RacesHeaderViewHolder(@NotNull View view, boolean z10) {
        super(view);
        boolean z11;
        h a10 = h.a(view);
        this.f30724d = a10;
        d.K(view, w1.L(y7.e().h("races_header")));
        MfLobbyService n12 = MfLobbyService.n1();
        int i10 = 0;
        if (n12.I2() || n12.u3()) {
            z11 = true;
        } else {
            z11 = false;
        }
        a10.f19586b.setVisibility((!z10 || z11) ? 8 : i10);
        a10.f19586b.setOnClickListener(new u0());
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(View view) {
        i.j().g(g3.r(), hf.u0.I("sn.casinoraces.lobby"));
    }

    private final String r() {
        return g0.d() ? "_dark" : "";
    }

    private final int s() {
        if (g0.D()) {
            return k1.races_banner_uk;
        }
        return k1.races_banner_uk_tablet;
    }

    private final void t() {
        String str;
        h hVar = this.f30724d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) hVar.f19590f.getLayoutParams();
        ImageView imageView = hVar.f19587c;
        if (MfRAMService.R1().a7()) {
            str = "&ic_vegas_races_logo" + r();
        } else {
            str = "&ic_casino_races_logo" + r();
        }
        imageView.setImageResource(o0.m(str));
        if (Intrinsics.a(q.f39874p0.c(), y.f39956v0)) {
            u.i().m(s()).x(new a(25, 0, a.b.ALL)).k(hVar.f19591g);
        }
        if (g0.D()) {
            if (hVar.f19586b.getVisibility() == 0) {
                layoutParams.addRule(16, m1.btnSeeAllRaces);
            } else {
                layoutParams.addRule(21);
            }
            hVar.f19590f.setText(z2.r("TXTMOB_TXC", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (hVar.f19590f.getText().length() > 7) {
                layoutParams.addRule(17, m1.casinoRacesLogo);
            } else {
                layoutParams.removeRule(17);
            }
        } else {
            layoutParams.addRule(1, m1.casinoRacesLogo);
            hVar.f19590f.setText(z2.r("TXTCLI_Terms_X_Conditions", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        hVar.f19590f.setLayoutParams(layoutParams);
        hVar.f19590f.setOnClickListener(new t0());
    }

    /* access modifiers changed from: private */
    public static final void u(View view) {
        MfCasinoRacesProvider.f31049a.f0();
    }

    public final void q() {
        int i10;
        t();
        ImageView imageView = this.f30724d.f19591g;
        if (com.pokerstars.mf.k1.UK_RACES_BANNER.on()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        imageView.setVisibility(i10);
    }
}
