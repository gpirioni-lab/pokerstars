package se;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class e1 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Throwable f28193a;

    public /* synthetic */ e1(Throwable th2) {
        this.f28193a = th2;
    }

    public final Object invoke() {
        return String.format("Mf - onFailure  - getPlayerAppData: %s", new Object[]{this.f28193a.getMessage()});
    }
}
