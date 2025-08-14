package com.pokerstars.mf;

import org.jetbrains.annotations.NotNull;

public final class h1 extends i3<MfDialogServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final h1 f31215c = new h1();

    public static final class a extends i3<MfDialogServiceDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f31216b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f31217c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(int i10, String str) {
            super();
            this.f31216b = i10;
            this.f31217c = str;
        }

        /* renamed from: b */
        public void a(@NotNull MfDialogServiceDelegate mfDialogServiceDelegate) {
            mfDialogServiceDelegate.c(this.f31216b, this.f31217c);
        }
    }

    private h1() {
    }

    public static final void d(int i10, @NotNull String str) {
        f31215c.b(new a(i10, str));
    }
}
