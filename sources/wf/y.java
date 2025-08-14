package wf;

import android.text.InputFilter;
import java.text.ParseException;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qe.e;

public class y implements a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f40778a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f40779b = new a();

    public y(@NotNull e eVar) {
        this.f40778a = eVar;
    }

    @NotNull
    /* renamed from: a */
    public a getConfig() {
        return this.f40779b;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || Intrinsics.a(str, this.f40778a.b())) {
            return b1.Empty;
        }
        try {
            Date parse = this.f40778a.a().parse(str);
            if (parse == null) {
                return b1.Invalid;
            }
            if (we.y.c(new Date(), parse) > ((long) getConfig().getMax())) {
                return b1.Invalid;
            }
            return b1.Valid;
        } catch (ParseException unused) {
            return b1.Invalid;
        }
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[0];
    }

    @NotNull
    public final b1 d(@NotNull String str, int i10) {
        boolean z10;
        if (i10 == this.f40778a.f().length()) {
            try {
                this.f40778a.a().parse(str);
            } catch (ParseException unused) {
                return b1.Invalid;
            }
        } else {
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || Intrinsics.a(str, this.f40778a.f())) {
                return b1.Empty;
            }
            if (we.y.b(this.f40778a, str, i10)) {
                return b1.Invalid;
            }
        }
        return b1.Valid;
    }
}
