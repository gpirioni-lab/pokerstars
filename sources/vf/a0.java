package vf;

import com.pokerstars.mppoker.PKRBettingButtonPosition;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f40084a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PKRBettingButtonPosition f40085b;

    public /* synthetic */ a0(b0 b0Var, PKRBettingButtonPosition pKRBettingButtonPosition) {
        this.f40084a = b0Var;
        this.f40085b = pKRBettingButtonPosition;
    }

    public final void run() {
        b0.u(this.f40084a, this.f40085b);
    }
}
