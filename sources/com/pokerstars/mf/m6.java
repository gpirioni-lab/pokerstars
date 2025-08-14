package com.pokerstars.mf;

import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpsrv.StarsRewardInfo;

public final /* synthetic */ class m6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfRAMService.AnonymousClass15 f31381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ StarsRewardInfo f31382b;

    public /* synthetic */ m6(MfRAMService.AnonymousClass15 r12, StarsRewardInfo starsRewardInfo) {
        this.f31381a = r12;
        this.f31382b = starsRewardInfo;
    }

    public final void run() {
        this.f31381a.z(this.f31382b);
    }
}
