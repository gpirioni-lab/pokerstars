package se;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class s0 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Throwable f28310a;

    public /* synthetic */ s0(Throwable th2) {
        this.f28310a = th2;
    }

    public final Object invoke() {
        return String.format(" Mf - onFailure  - playerLogin: %s", new Object[]{this.f28310a.getMessage()});
    }
}
