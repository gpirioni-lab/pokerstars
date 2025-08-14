package wf;

import com.pokerstars.mf.l8;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.text.ParseException;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qe.e;
import we.y;

public class x extends y {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final e f40777c;

    public x(@NotNull e eVar) {
        super(eVar);
        this.f40777c = eVar;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || Intrinsics.a(str, this.f40777c.b())) {
            l8.f31330a.w("FIELD_CANNOT_BE_EMPTY", "", mpsrvConstants.PYRErrorContextSignUp, "dateOfBirth");
            return b1.Empty;
        }
        try {
            Date parse = this.f40777c.a().parse(str);
            if (parse == null) {
                return b1.Invalid;
            }
            Date date = new Date();
            if (y.a(date, parse) < 0) {
                l8.f31330a.w("PLEASE_TRY_AGAIN", "", mpsrvConstants.PYRErrorContextSignUp, "dateOfBirth");
                return b1.Invalid;
            } else if (y.c(date, parse) < ((long) this.f40777c.d())) {
                l8.f31330a.w("NEED_TO_BE_OVER_18", "", mpsrvConstants.PYRErrorContextSignUp, "dateOfBirth");
                return b1.Min;
            } else if (y.c(date, parse) <= ((long) this.f40777c.c())) {
                return b1.Valid;
            } else {
                l8.f31330a.w("PLEASE_TRY_AGAIN", "", mpsrvConstants.PYRErrorContextSignUp, "dateOfBirth");
                return b1.Invalid;
            }
        } catch (ParseException unused) {
            l8.f31330a.w("PLEASE_TRY_AGAIN", "", mpsrvConstants.PYRErrorContextSignUp, "dateOfBirth");
            return b1.Invalid;
        }
    }
}
