package com.pokerstars.mf;

import com.pokerstars.casinog.network.GeoComplyEmulatorClient;
import com.pokerstars.mpbba.api.utils.UrlOverrideUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.GeoComplyRequest;
import com.pokerstars.mpsrv.GeoLocateResponse;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRBrand;
import com.pokerstars.mpsrv.SrvDelegate;
import com.pokerstars.mpsrv.impl.GeoLocationChecker;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import sk.m;
import zf.p;

public final class c7 extends SrvDelegate {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f31042a = o.a(a.f31044l);

    /* renamed from: b  reason: collision with root package name */
    private GeoLocationChecker f31043b;

    static final class a extends t implements Function0<GeoComplyEmulatorClient> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31044l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final GeoComplyEmulatorClient invoke() {
            return new GeoComplyEmulatorClient();
        }
    }

    @NotNull
    public final GeoComplyEmulatorClient a() {
        return (GeoComplyEmulatorClient) this.f31042a.getValue();
    }

    public final void b(GeoLocationChecker geoLocationChecker) {
        this.f31043b = geoLocationChecker;
    }

    public void emulateGeoComply(GeoComplyRequest geoComplyRequest) {
        if (geoComplyRequest != null) {
            a().a(geoComplyRequest);
        }
    }

    public boolean getAppCfgBool(@NotNull String str, boolean z10) {
        return w1.p(MfLobbyService.n1().t0(), str, z10);
    }

    public long getAppCfgLong(@NotNull String str, long j10) {
        return w1.w(MfLobbyService.n1().t0(), str, j10);
    }

    @NotNull
    public String getAppCfgString(@NotNull String str, @NotNull String str2) {
        String z10 = w1.z(MfLobbyService.n1().t0(), str);
        return z10 == null ? str2 : z10;
    }

    @NotNull
    public String getAppName() {
        return f0.A0().getAppName();
    }

    @NotNull
    public String getConfigIni() {
        return f0.A0().A1();
    }

    @NotNull
    public String getCustomHrefTagUrl(@NotNull String str) {
        if (!r.R(str, "help-center", false, 2, (Object) null)) {
            return super.getCustomHrefTagUrl(str);
        }
        String urlSchemeName = Configuration.getUrlSchemeName();
        return urlSchemeName + "://help-center";
    }

    public boolean isVegasTranslationBrandActive() {
        return MfRAMService.R1().a7();
    }

    @NotNull
    public String overrideUrl(@NotNull String str, @NotNull String str2) {
        return UrlOverrideUtils.overrideUrl(str, p.f40970e.h(str2, true));
    }

    public void reportErrorDetails(Error error) {
        boolean z10;
        String str;
        String str2;
        if (error != null) {
            c cVar = c.f28159a;
            c.a i10 = cVar.i(error.getRequestId());
            if (i10 != null) {
                z10 = i10.d();
            } else {
                z10 = false;
            }
            if (!z10) {
                String error2 = error.getDetails().getError();
                String reason = error.getDetails().getReason();
                if (i10 == null || (str = i10.a()) == null) {
                    str = error.getDetails().getContext();
                }
                if (i10 == null || (str2 = i10.b()) == null) {
                    str2 = "";
                }
                cVar.w(error2, reason, str, str2);
            }
        }
    }

    public GeoLocateResponse requestGeoLocate(@NotNull GeoComplyRequest geoComplyRequest) {
        try {
            GeoLocationChecker geoLocationChecker = this.f31043b;
            if (geoLocationChecker != null) {
                return geoLocationChecker.geoLocate(geoComplyRequest);
            }
        } catch (Throwable th2) {
            String message = th2.getMessage();
            Logger.reportError("requestGeoLocate() failed - " + message);
        }
        GeoLocateResponse geoLocateResponse = new GeoLocateResponse();
        geoLocateResponse.setRetCode(-100);
        return geoLocateResponse;
    }

    @NotNull
    public PYRBrand transformResolverBrand(@NotNull String str, @NotNull PYRBrand pYRBrand) {
        PYRBrand pYRBrand2;
        ArrayList<String> l10 = z2.f31909a.l();
        if (l10 == null) {
            return pYRBrand;
        }
        if (!MfRAMService.R1().W6() || !l10.contains(str)) {
            pYRBrand2 = pYRBrand;
        } else {
            pYRBrand2 = PYRBrand.PYRB_PokerStarsVegas;
        }
        if (pYRBrand2 == null) {
            return pYRBrand;
        }
        return pYRBrand2;
    }

    @NotNull
    public String transformTag(@NotNull String str) {
        Map<String, String> e10 = z2.f31909a.e();
        if (e10 == null) {
            return str;
        }
        String str2 = e10.get(str);
        if (str2 == null) {
            str2 = str;
        }
        String str3 = str2;
        return str3 == null ? str : str3;
    }
}
