package vf;

import com.pokerstars.mppoker.PKRTimeBankTriggerOption;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f40552a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PKRTimeBankTriggerOption f40553b;

    public /* synthetic */ z(b0 b0Var, PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        this.f40552a = b0Var;
        this.f40553b = pKRTimeBankTriggerOption;
    }

    public final void run() {
        b0.A(this.f40552a, this.f40553b);
    }
}
