package com.pokerstars.casinog.network;

import androidx.annotation.Keep;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.GeoComplyRequest;
import com.pokerstars.mpsrv.PYRPlatformErrors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.d;
import retrofit2.u;
import retrofit2.v;
import we.j;
import we.n0;
import we.p1;
import wo.k;

public final class GeoComplyEmulatorClient {

    /* renamed from: a  reason: collision with root package name */
    private a f24830a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d<String> f24831b = new b();

    @Keep
    public static final class EmulatorRequest {
        @NotNull
        private final String geolocationReason;
        @NotNull
        private final String license;
        @NotNull
        private final String phone;
        @NotNull
        private final String userId;

        public EmulatorRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            this.userId = str;
            this.license = str2;
            this.geolocationReason = str3;
            this.phone = str4;
        }

        public static /* synthetic */ EmulatorRequest copy$default(EmulatorRequest emulatorRequest, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = emulatorRequest.userId;
            }
            if ((i10 & 2) != 0) {
                str2 = emulatorRequest.license;
            }
            if ((i10 & 4) != 0) {
                str3 = emulatorRequest.geolocationReason;
            }
            if ((i10 & 8) != 0) {
                str4 = emulatorRequest.phone;
            }
            return emulatorRequest.copy(str, str2, str3, str4);
        }

        @NotNull
        public final String component1() {
            return this.userId;
        }

        @NotNull
        public final String component2() {
            return this.license;
        }

        @NotNull
        public final String component3() {
            return this.geolocationReason;
        }

        @NotNull
        public final String component4() {
            return this.phone;
        }

        @NotNull
        public final EmulatorRequest copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            return new EmulatorRequest(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmulatorRequest)) {
                return false;
            }
            EmulatorRequest emulatorRequest = (EmulatorRequest) obj;
            return Intrinsics.a(this.userId, emulatorRequest.userId) && Intrinsics.a(this.license, emulatorRequest.license) && Intrinsics.a(this.geolocationReason, emulatorRequest.geolocationReason) && Intrinsics.a(this.phone, emulatorRequest.phone);
        }

        @NotNull
        public final String getGeolocationReason() {
            return this.geolocationReason;
        }

        @NotNull
        public final String getLicense() {
            return this.license;
        }

        @NotNull
        public final String getPhone() {
            return this.phone;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return (((((this.userId.hashCode() * 31) + this.license.hashCode()) * 31) + this.geolocationReason.hashCode()) * 31) + this.phone.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.userId;
            String str2 = this.license;
            String str3 = this.geolocationReason;
            String str4 = this.phone;
            return "EmulatorRequest(userId=" + str + ", license=" + str2 + ", geolocationReason=" + str3 + ", phone=" + str4 + ")";
        }
    }

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f24832l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f24832l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f24832l;
            return "source " + str;
        }
    }

    public static final class b implements d<String> {

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f24833l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "onResponse() - about to call callback";
            }
        }

        /* renamed from: com.pokerstars.casinog.network.GeoComplyEmulatorClient$b$b  reason: collision with other inner class name */
        static final class C0351b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0351b f24834l = new C0351b();

            C0351b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "onResponse() - body is null";
            }
        }

        b() {
        }

        public void onFailure(@NotNull retrofit2.b<String> bVar, @NotNull Throwable th2) {
            f0.A0().F0().reportLocationData("", PYRPlatformErrors.PYRPE_GeoLocateError.swigValue());
        }

        public void onResponse(@NotNull retrofit2.b<String> bVar, @NotNull u<String> uVar) {
            a3 a3Var = a3.f30956a;
            a3.f(a3Var, this, (f) null, (e) null, (f[]) null, a.f24833l, 7, (Object) null);
            String a10 = uVar.a();
            if (a10 != null) {
                f0.A0().F0().reportLocationData(a10);
                return;
            }
            a3.M(a3Var, this, (f) null, e.SUCCESS, (f[]) null, C0351b.f24834l, 5, (Object) null);
        }
    }

    public GeoComplyEmulatorClient() {
        OkHttpClient f10 = n0.f();
        String uri = MfRAMService.R1().E1().toString();
        a3.f(a3.f30956a, this, (f) null, (e) null, (f[]) null, new a(uri), 7, (Object) null);
        j.f(p1.u(uri));
        this.f24830a = (a) new v.b().g(f10).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(uri).e().b(a.class);
    }

    public final void a(@NotNull GeoComplyRequest geoComplyRequest) {
        retrofit2.b<String> a10;
        EmulatorRequest emulatorRequest = new EmulatorRequest(geoComplyRequest.getUserId(), geoComplyRequest.getLicense(), geoComplyRequest.getGeolocationReason(), geoComplyRequest.getPhone());
        a aVar = this.f24830a;
        if (aVar != null && (a10 = aVar.a(a.f24835a.a(), w1.R(emulatorRequest))) != null) {
            a10.enqueue(this.f24831b);
        }
    }
}
