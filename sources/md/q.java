package md;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class q implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f27102a;

    public /* synthetic */ q(long j10) {
        this.f27102a = j10;
    }

    public final Object invoke(Object obj) {
        return ((MfAppHealthClient) obj).u(b.AppRestarted, (long) g.a(this.f27102a), new HashMap(), (String) null);
    }
}
