package ld;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import java.util.AbstractMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class a0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f26583a;

    public /* synthetic */ a0(String str) {
        this.f26583a = str;
    }

    public final Object invoke(Object obj) {
        return ((MfAppHealthClient) obj).u(b.Ram1ScreenShown, 1, b.a(new Map.Entry[]{new AbstractMap.SimpleEntry("sn", this.f26583a)}), (String) null);
    }
}
