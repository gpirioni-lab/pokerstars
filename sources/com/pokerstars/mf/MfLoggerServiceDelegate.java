package com.pokerstars.mf;

import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.SendLogsInfo;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public class MfLoggerServiceDelegate {
    public MfLoggerServiceDelegate() {
        f0.M.post(new d3(this));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfLoggerServiceDelegate mfLoggerServiceDelegate) {
        c3.f31031d.a().a(mfLoggerServiceDelegate);
    }

    public final void b() {
        c3.f31031d.a().c(this);
    }

    public void c(long j10) {
    }

    public void d(@NotNull Error error, @NotNull SendLogsInfo sendLogsInfo) {
    }
}
