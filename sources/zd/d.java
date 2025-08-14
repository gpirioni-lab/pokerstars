package zd;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nf.a;
import org.jetbrains.annotations.NotNull;

public final class d extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f29141c = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull String str) {
            if (r.A(str, "sports/", false, 2, (Object) null) || !s.W(str, "sports/", false, 2, (Object) null)) {
                return str;
            }
            return ((String) s.O0(str, new String[]{"sports/"}, false, 0, 6, (Object) null).get(0)) + "sports/";
        }
    }

    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return false;
    }

    public void dispatchEventToStars(@NotNull String str, String str2) {
        if (!Intrinsics.a(str, WebComponentsConstants.StarsWebConstants.STARS_PAUSE) || !b2.k("with-disable-starspause-event-isp", false, false, 4, (Object) null)) {
            super.dispatchEventToStars(str, str2);
        }
    }

    /* access modifiers changed from: protected */
    public Map<String, String> getCustomHeaders() {
        boolean z10;
        w.a aVar = w.f31748c;
        if (aVar.b().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        JsonObject L = w1.L(new JsonParser().parse(aVar.b()));
        HashMap hashMap = new HashMap();
        for (String str : L.keySet()) {
            String N = w1.N(L.get(str));
            if (N == null) {
                N = "";
            }
            hashMap.put(str, N);
        }
        return hashMap;
    }

    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public boolean hasSupportForAuthAndNonAuthMode() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean interceptBackClicked() {
        return true;
    }

    @NotNull
    public String k(@NotNull String str, String str2, @NotNull URL url) {
        boolean z10;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && s.W(url.getPath(), str, false, 2, (Object) null)) {
            return "";
        }
        String a10 = f29141c.a(url.getPath());
        String protocol = url.getProtocol();
        String host = url.getHost();
        String query = url.getQuery();
        return protocol + "://" + host + a10 + str + "?" + query;
    }

    public a.C0688a m() {
        return pf.a.f39427d.g();
    }
}
