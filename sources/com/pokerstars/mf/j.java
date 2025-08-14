package com.pokerstars.mf;

import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.PYRLocationPermissionMissing;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class j extends i3<MfAuthorizationServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final j f31236c = new j();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a f31237d = new a();

    public static final class a extends Authorization.Listener {

        /* renamed from: com.pokerstars.mf.j$a$a  reason: collision with other inner class name */
        public static final class C0486a extends i3<MfAuthorizationServiceDelegate>.a {
            C0486a() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfAuthorizationServiceDelegate mfAuthorizationServiceDelegate) {
                mfAuthorizationServiceDelegate.c();
            }
        }

        a() {
        }

        /* access modifiers changed from: private */
        public static final void c() {
            MfLobbyService.n1().Q(new i());
        }

        /* access modifiers changed from: private */
        public static final void d() {
            j.f31236c.b(new C0486a());
        }

        public void onFeatureListChanged() {
            f0.M.post(new h());
        }

        public void onGeoLocationError(@NotNull PYRGeoLocationError pYRGeoLocationError, @NotNull String str) {
            super.onGeoLocationError(pYRGeoLocationError, str);
        }

        public void onGeoLocationSuccess() {
            super.onGeoLocationSuccess();
        }

        public void onLocationPermissionMissing(@NotNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
            super.onLocationPermissionMissing(pYRLocationPermissionMissing);
        }
    }

    private j() {
    }
}
