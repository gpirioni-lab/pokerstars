package com.ngapp.dependencies.onetrust;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.e;
import com.pokerstars.mf.k1;
import com.pokerstars.mpsrv.mpsrvConstants;
import gf.f;
import gf.j;
import gf.p;
import java.util.ArrayList;
import java.util.Iterator;
import jf.l;
import jf.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import le.i0;
import org.jetbrains.annotations.NotNull;

public final class a implements j {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final C0298a f21292g = new C0298a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final f f21293a;

    /* renamed from: b  reason: collision with root package name */
    private final p f21294b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<i0> f21295c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private OTPublishersHeadlessSDK f21296d;

    /* renamed from: e  reason: collision with root package name */
    private int f21297e = -1;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public tc.a f21298f;

    /* renamed from: com.ngapp.dependencies.onetrust.a$a  reason: collision with other inner class name */
    public static final class C0298a {
        private C0298a() {
        }

        public /* synthetic */ C0298a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f21299l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(boolean z10) {
            super(0);
            this.f21299l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f21299l;
            return "Mf - OneTrust : googleAnalytics optOut = " + z10;
        }
    }

    public static final class c extends tc.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f21300a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21301b;

        c(a aVar, Function0<Unit> function0) {
            this.f21300a = aVar;
            this.f21301b = function0;
        }

        public void allSDKViewsDismissed(String str) {
            l.a aVar = l.f38944o;
            if (aVar.a().i0() instanceof n0) {
                aVar.a().g0(n0.class);
            }
            this.f21300a.o();
            this.f21300a.f21298f = null;
            this.f21301b.invoke();
        }

        public void onBannerClickedAcceptAll() {
            this.f21300a.o();
        }

        public void onBannerClickedRejectAll() {
            this.f21300a.o();
        }

        public void onPreferenceCenterAcceptAll() {
            this.f21300a.o();
        }

        public void onPreferenceCenterConfirmChoices() {
            this.f21300a.o();
        }

        public void onPreferenceCenterRejectAll() {
            this.f21300a.o();
        }
    }

    public static final class d implements OTCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f21302a;

        /* renamed from: com.ngapp.dependencies.onetrust.a$d$a  reason: collision with other inner class name */
        static final class C0299a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ OTResponse f21303l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0299a(OTResponse oTResponse) {
                super(0);
                this.f21303l = oTResponse;
            }

            @NotNull
            public final String invoke() {
                OTResponse oTResponse = this.f21303l;
                return "OneTrust SDK Initialization Failed: " + oTResponse;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21304l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "OneTrust SDK Start";
            }
        }

        d(a aVar) {
            this.f21302a = aVar;
        }

        public void onFailure(@NotNull OTResponse oTResponse) {
            int responseCode = oTResponse.getResponseCode();
            if (responseCode == 3 || responseCode == 6) {
                a3.J(a3.f30956a, this, (com.pokerstars.mf.f) null, (e) null, (com.pokerstars.mf.f[]) null, new C0299a(oTResponse), 7, (Object) null);
            } else {
                d1.f(new Throwable("OneTrust SDK Initialization Failed: " + oTResponse));
            }
            l.a aVar = l.f38944o;
            if (aVar.b()) {
                aVar.a().g0(n0.class);
            }
            Iterator it = this.f21302a.f21295c.iterator();
            while (it.hasNext()) {
                ((i0) it.next()).Q();
            }
        }

        public void onSuccess(@NotNull OTResponse oTResponse) {
            a3.J(a3.f30956a, this, (com.pokerstars.mf.f) null, (e) null, (com.pokerstars.mf.f[]) null, b.f21304l, 7, (Object) null);
            this.f21302a.o();
        }
    }

    public a(f fVar, p pVar) {
        this.f21293a = fVar;
        this.f21294b = pVar;
    }

    /* access modifiers changed from: private */
    public final void o() {
        boolean z10;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null && k1.ONE_TRUST.on() && this.f21293a != null) {
            int consentStatusForGroupId = oTPublishersHeadlessSDK.getConsentStatusForGroupId("C0002", AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
            this.f21297e = consentStatusForGroupId;
            if (consentStatusForGroupId == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (e) null, (com.pokerstars.mf.f[]) null, new b(z10), 7, (Object) null);
            this.f21293a.d(z10);
            sd.e G0 = f0.A0().G0();
            if (k1.TRACKER_ENABLED.on() && G0 != null) {
                if (!this.f21293a.c()) {
                    G0.resume();
                } else {
                    G0.pause();
                }
            }
        }
    }

    public void a() {
        String str;
        if (this.f21296d == null && k1.ONE_TRUST.on()) {
            this.f21296d = new OTPublishersHeadlessSDK(f0.y0());
            p pVar = this.f21294b;
            String str2 = null;
            if (pVar != null) {
                str = pVar.g();
            } else {
                str = null;
            }
            p pVar2 = this.f21294b;
            if (pVar2 != null) {
                str2 = pVar2.d();
            }
            String str3 = str2;
            if (str != null && str3 != null) {
                OTSdkParams.SdkParamsBuilder shouldCreateProfile = OTSdkParams.SdkParamsBuilder.newInstance().shouldCreateProfile(mpsrvConstants.PYRC2LTrue);
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
                if (oTPublishersHeadlessSDK != null) {
                    oTPublishersHeadlessSDK.startSDK(str, str3, f0.E0(), shouldCreateProfile.build(), new d(this));
                }
            }
        }
    }

    public void b(@NotNull i0 i0Var) {
        this.f21295c.add(i0Var);
    }

    @NotNull
    public Fragment c() {
        return OneTrustWrapperFragment.S.a(false);
    }

    public void d(@NotNull s sVar, @NotNull Function0<Unit> function0) {
        c cVar = new c(this, function0);
        this.f21298f = cVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.addEventListener(sVar, cVar);
        }
    }

    public void e(@NotNull s sVar) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.showBannerUI(sVar);
        }
    }

    public boolean f() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null) {
            return oTPublishersHeadlessSDK.shouldShowBanner();
        }
        return false;
    }

    @NotNull
    public Fragment g() {
        return OneTrustWrapperFragment.S.a(true);
    }

    public void h(@NotNull i0 i0Var) {
        this.f21295c.remove(i0Var);
    }

    public void i(@NotNull String str) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.overrideDataSubjectIdentifier(str);
        }
    }

    public int j() {
        return this.f21297e;
    }

    public void k(@NotNull s sVar) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f21296d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.showPreferenceCenterUI(sVar);
        }
    }
}
