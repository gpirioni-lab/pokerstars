package com.pokerstars.mf;

import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.SendLogsInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class c3 extends i3<MfLoggerServiceDelegate> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f31031d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final c3 f31032e = new c3();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Logger.Listener f31033c = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c3 a() {
            return c3.f31032e;
        }
    }

    public static final class b extends Logger.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c3 f31034a;

        public static final class a extends i3<MfLoggerServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f31035b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c3 c3Var, long j10) {
                super();
                this.f31035b = j10;
            }

            /* renamed from: b */
            public void a(@NotNull MfLoggerServiceDelegate mfLoggerServiceDelegate) {
                mfLoggerServiceDelegate.c(this.f31035b);
            }
        }

        /* renamed from: com.pokerstars.mf.c3$b$b  reason: collision with other inner class name */
        public static final class C0481b extends i3<MfLoggerServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31036b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ SendLogsInfo f31037c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0481b(c3 c3Var, Error error, SendLogsInfo sendLogsInfo) {
                super();
                this.f31036b = error;
                this.f31037c = sendLogsInfo;
            }

            /* renamed from: b */
            public void a(@NotNull MfLoggerServiceDelegate mfLoggerServiceDelegate) {
                mfLoggerServiceDelegate.d(this.f31036b, this.f31037c);
            }
        }

        b(c3 c3Var) {
            this.f31034a = c3Var;
        }

        public void onLogsSent(long j10) {
            super.onLogsSent(j10);
            c3 c3Var = this.f31034a;
            c3Var.b(new a(c3Var, j10));
        }

        public void onLogsSentError(@NotNull Error error, @NotNull SendLogsInfo sendLogsInfo) {
            super.onLogsSentError(error, sendLogsInfo);
            c3 c3Var = this.f31034a;
            c3Var.b(new C0481b(c3Var, error, sendLogsInfo));
        }
    }

    private c3() {
    }
}
