package sc;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class j implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f28134a;

    public /* synthetic */ j(String str) {
        this.f28134a = str;
    }

    public final Object invoke() {
        return String.format("enqueueRequest() - Could not resolve tag '%s'", new Object[]{this.f28134a});
    }
}
