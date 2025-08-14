package com.pokerstars.mf;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class x0 extends i3<MfCasinoRacesServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final x0 f31785c = new x0();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final c f31786d = new c();

    public static final class a extends i3<MfCasinoRacesServiceDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31787b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super();
            this.f31787b = str;
        }

        /* renamed from: b */
        public void a(@NotNull MfCasinoRacesServiceDelegate mfCasinoRacesServiceDelegate) {
            mfCasinoRacesServiceDelegate.d(this.f31787b);
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f31788l = new b();

        public static final class a extends i3<MfCasinoRacesServiceDelegate>.a {
            a() {
                super();
            }

            /* renamed from: b */
            public void a(@NotNull MfCasinoRacesServiceDelegate mfCasinoRacesServiceDelegate) {
                mfCasinoRacesServiceDelegate.c();
            }
        }

        b() {
            super(0);
        }

        public final void invoke() {
            x0.f31785c.b(new a());
        }
    }

    private x0() {
    }

    public final void d(@NotNull String str) {
        b(new a(str));
    }

    public final void e() {
        c.b(f31786d, 0, b.f31788l, 1, (Object) null);
    }
}
