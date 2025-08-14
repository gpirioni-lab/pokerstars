package sc;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class l implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Throwable f28136a;

    public /* synthetic */ l(Throwable th2) {
        this.f28136a = th2;
    }

    public final Object invoke() {
        return String.format("OAuth onFailure error() -> %s ", new Object[]{this.f28136a.getMessage()});
    }
}
