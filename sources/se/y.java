package se;

import kotlin.jvm.functions.Function0;

public final /* synthetic */ class y implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f28322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h1 f28323b;

    public /* synthetic */ y(int i10, h1 h1Var) {
        this.f28322a = i10;
        this.f28323b = h1Var;
    }

    public final Object invoke() {
        return String.format("Mf - UGC - handleError() err: %d - %s - Please check what does this error code stands for?", new Object[]{Integer.valueOf(this.f28322a), this.f28323b.getErrorMsg()});
    }
}
