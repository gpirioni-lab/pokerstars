package com.pokerstars.mf;

import android.net.Uri;
import com.google.android.exoplayer2.ExoPlayer;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import ld.q1;
import org.jetbrains.annotations.NotNull;

public final class o1 extends x3 {

    /* renamed from: r  reason: collision with root package name */
    private final String f31434r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f31435s;

    public o1(@NotNull String str, String str2, boolean z10) {
        super(str, b4.GAME_LOADER);
        this.f31434r = str2;
        this.f31435s = z10;
    }

    /* access modifiers changed from: protected */
    public ExoPlayer s() {
        return null;
    }

    @NotNull
    public Uri t() {
        String a10 = w.f31748c.a();
        int i10 = q1.interstitial_animation;
        return UrlUtils.safeParseUri("MfGameTableOverlayProxy", "android.resource://" + a10 + "/" + i10);
    }

    public String u() {
        boolean z10;
        String str = this.f31434r;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return super.u();
        }
        return str;
    }

    public boolean v() {
        return true;
    }
}
