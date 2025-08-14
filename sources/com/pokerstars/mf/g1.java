package com.pokerstars.mf;

import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public final class g1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g1 f31174a = new g1();

    /* renamed from: b  reason: collision with root package name */
    private static final long f31175b = TimeUnit.MILLISECONDS.toSeconds((long) TimeZone.getTimeZone("US/Eastern").getOffset(System.currentTimeMillis()));

    private g1() {
    }

    public final long a(long j10) {
        return j10 - f31175b;
    }

    @NotNull
    public final String b(int i10) {
        boolean z10 = true;
        boolean z11 = (i10 & 2) != 0;
        boolean z12 = (i10 & 4) != 0;
        boolean z13 = (i10 & 32) != 0;
        boolean z14 = (i10 & 16) != 0;
        boolean z15 = (i10 & 64) != 0;
        boolean z16 = (i10 & 8) != 0;
        if ((i10 & 128) == 0) {
            z10 = false;
        }
        return z2.r(z16 ? "TXTMOB_Late_Registration_ends_in" : z12 ? "TXTMOB_Registration_ends_in" : z14 ? "TXTCLI_Seating" : (z13 || z10) ? "TXTCLI_Running_for" : z15 ? "TXTCLI_Completed" : z11 ? "TXTCLI_Start_Time" : "", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }
}
