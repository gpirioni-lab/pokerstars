package md;

import com.pokerstars.casinog.activities.MainActivityBase;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mf.f4;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class u implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivityBase f27105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f27106b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f4 f27107c;

    public /* synthetic */ u(MainActivityBase mainActivityBase, long j10, f4 f4Var) {
        this.f27105a = mainActivityBase;
        this.f27106b = j10;
        this.f27107c = f4Var;
    }

    public final Object invoke(Object obj) {
        return this.f27105a.a0(this.f27106b, this.f27107c, (MfAppHealthClient) obj);
    }
}
