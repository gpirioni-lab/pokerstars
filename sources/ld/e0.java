package ld;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class e0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f26599a;

    public /* synthetic */ e0(boolean z10) {
        this.f26599a = z10;
    }

    public final Object invoke(Object obj) {
        return ((MfAppHealthClient) obj).A(b.PkrPlayMoneyModeEnabled, this.f26599a);
    }
}
