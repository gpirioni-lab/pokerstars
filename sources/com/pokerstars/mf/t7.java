package com.pokerstars.mf;

import org.jetbrains.annotations.NotNull;

public final class t7 extends i3<MfStompServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final t7 f31716c = new t7();

    public static final class a extends i3<MfStompServiceDelegate>.a {
        a() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfStompServiceDelegate mfStompServiceDelegate) {
            mfStompServiceDelegate.b();
        }
    }

    public static final class b extends i3<MfStompServiceDelegate>.a {
        b() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfStompServiceDelegate mfStompServiceDelegate) {
            mfStompServiceDelegate.c();
        }
    }

    public static final class c extends i3<MfStompServiceDelegate>.a {
        c() {
            super();
        }

        /* renamed from: b */
        public void a(@NotNull MfStompServiceDelegate mfStompServiceDelegate) {
            mfStompServiceDelegate.d();
        }
    }

    private t7() {
    }

    public final void d() {
        b(new a());
    }

    public final void e() {
        b(new b());
    }

    public final void f() {
        b(new c());
    }
}
