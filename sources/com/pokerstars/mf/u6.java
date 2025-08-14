package com.pokerstars.mf;

import com.google.android.gms.common.GoogleApiAvailability;
import com.pokerstars.mpsrv.Authentication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import xf.d;

public final class u6 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final u6 f31725a = new u6();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f31726b = o.a(a.f31727l);

    static final class a extends t implements Function0<MfRAMService> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31727l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final MfRAMService invoke() {
            return MfRAMService.R1();
        }
    }

    private u6() {
    }

    public static final void a() {
        c(false, 1, (Object) null);
    }

    public static final void b(boolean z10) {
        if (f31725a.f().B3()) {
            d.k(!z10);
            Authentication.requestLogout(true);
            f0 A0 = f0.A0();
            if (A0.w()) {
                A0.r();
            }
        }
    }

    public static /* synthetic */ void c(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        b(z10);
    }

    @NotNull
    public static final String d() {
        return GoogleApiAvailability.getInstance().getErrorString(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(f0.y0()));
    }

    public static final int e() {
        return GoogleApiAvailability.getInstance().getApkVersion(f0.y0());
    }

    private final MfRAMService f() {
        return (MfRAMService) f31726b.getValue();
    }
}
