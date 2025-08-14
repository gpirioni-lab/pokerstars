package se;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class f1 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Throwable f28200a;

    public /* synthetic */ f1(Throwable th2) {
        this.f28200a = th2;
    }

    public final Object invoke() {
        return String.format("Mf - onFailure  - acceptRacesTerms: %s", new Object[]{this.f28200a.getMessage()});
    }
}
