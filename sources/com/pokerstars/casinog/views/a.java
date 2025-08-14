package com.pokerstars.casinog.views;

import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlayer;
import ld.f0;
import ze.h;

public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ JackpotMustGoJackpotView f30686a;

    a(JackpotMustGoJackpotView jackpotMustGoJackpotView) {
        this.f30686a = jackpotMustGoJackpotView;
    }

    /* access modifiers changed from: private */
    public static final void b(TransitionDrawable transitionDrawable) {
        transitionDrawable.reverseTransition(1000);
    }

    public void run() {
        TransitionDrawable hotTransition = this.f30686a.getHotTransition();
        if (hotTransition != null) {
            hotTransition.setCrossFadeEnabled(true);
            hotTransition.startTransition(1000);
            Handler handler = f0.M;
            handler.postDelayed(new h(hotTransition), 1000);
            handler.postDelayed(this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}
