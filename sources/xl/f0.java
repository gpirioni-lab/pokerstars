package xl;

import com.urbanairship.channel.AttributeMutation;
import hn.a;
import java.util.List;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class f0 {
    @NotNull
    public static final List<f> a(@NotNull f fVar) {
        String c10 = fVar.c();
        if (a0.c(c10)) {
            return r.n(b(fVar));
        }
        if (a0.d(c10)) {
            return f(fVar);
        }
        return g.f46817a.b(fVar);
    }

    public static final f b(@NotNull f fVar) {
        f e10 = e(fVar, "get", false, (String) null, 12, (Object) null);
        return e10 == null ? e(fVar, "is", false, (String) null, 8, (Object) null) : e10;
    }

    public static final f c(@NotNull f fVar, boolean z10) {
        return e(fVar, AttributeMutation.ATTRIBUTE_ACTION_SET, false, z10 ? "is" : null, 4, (Object) null);
    }

    private static final f d(f fVar, String str, boolean z10, String str2) {
        if (fVar.n()) {
            return null;
        }
        String g10 = fVar.g();
        boolean z11 = false;
        if (!r.R(g10, str, false, 2, (Object) null) || g10.length() == str.length()) {
            return null;
        }
        char charAt = g10.charAt(str.length());
        if ('a' <= charAt && charAt < '{') {
            z11 = true;
        }
        if (z11) {
            return null;
        }
        if (str2 != null) {
            return f.m(str2 + s.C0(g10, str));
        } else if (!z10) {
            return fVar;
        } else {
            String c10 = a.c(s.C0(g10, str), true);
            if (!f.o(c10)) {
                return null;
            }
            return f.m(c10);
        }
    }

    static /* synthetic */ f e(f fVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return d(fVar, str, z10, str2);
    }

    @NotNull
    public static final List<f> f(@NotNull f fVar) {
        return r.o(c(fVar, false), c(fVar, true));
    }
}
