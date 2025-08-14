package wf;

import android.text.InputFilter;
import android.text.Spanned;
import com.pokerstars.mf.j4;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qe.h;
import we.i1;
import wf.d1;

public final class j0 implements a1, w0 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f40653d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private j f40654a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f40655b = j4.f31247a.z();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d1.b.a f40656c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(h hVar, char c10, String str) {
            return hVar.b() && c10 == '-' && !s.V(str, '-', false, 2, (Object) null);
        }

        private final boolean b(h hVar, String str, String str2, int i10) {
            String p10 = i1.f28685a.p(str2, hVar.getPrefix());
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < p10.length(); i11++) {
                char charAt = p10.charAt(i11);
                if (!CharsKt__CharJVMKt.b(charAt)) {
                    sb2.append(charAt);
                }
            }
            int max = (hVar.getMax() - sb2.toString().length()) - i10;
            if (hVar.d() && s.V(str, ' ', false, 2, (Object) null)) {
                max++;
            }
            if (hVar.getPrefix() != null && r.R(str, hVar.getPrefix(), false, 2, (Object) null)) {
                max += hVar.getPrefix().length();
            }
            if (max > 0) {
                return true;
            }
            return false;
        }

        private final boolean c(h hVar, char c10, String str) {
            return hVar.d() && c10 == ' ' && !s.V(str, ' ', false, 2, (Object) null);
        }

        @NotNull
        public final String d(@NotNull h hVar, @NotNull String str, @NotNull String str2, j jVar) {
            boolean z10;
            h hVar2 = hVar;
            String str3 = str;
            String str4 = str2;
            j jVar2 = jVar;
            if (str.length() > 1 && Intrinsics.a(str, str2)) {
                return "";
            }
            String upperCase = str3.toUpperCase(Locale.ROOT);
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            int i11 = 0;
            while (i10 < upperCase.length()) {
                char charAt = upperCase.charAt(i10);
                int i12 = i11 + 1;
                i1 i1Var = i1.f28685a;
                boolean g10 = i1Var.g(hVar.a(), charAt);
                a aVar = j0.f40653d;
                boolean c10 = aVar.c(hVar2, charAt, str4);
                boolean a10 = aVar.a(hVar2, charAt, str4);
                boolean i13 = i1Var.i(hVar.getPrefix(), charAt, str3);
                boolean b10 = aVar.b(hVar2, str3, str4, i11);
                if ((g10 || c10 || a10 || i13) && b10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sb2.append(charAt);
                }
                i10++;
                i11 = i12;
            }
            String sb3 = sb2.toString();
            if (b(hVar2, str3, str4, 0) && jVar2 != null) {
                jVar2.a(str3, sb3);
            }
            return sb3;
        }
    }

    public j0() {
        d1.b.a aVar;
        if (Intrinsics.a(getConfig().a(), "numbers")) {
            aVar = d1.b.a.PostcodeNumeric;
        } else {
            aVar = d1.b.a.Postcode;
        }
        this.f40656c = aVar;
    }

    /* access modifiers changed from: private */
    public static final CharSequence h(j0 j0Var, CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        return f40653d.d(j0Var.getConfig(), charSequence.toString(), spanned.toString(), j0Var.f());
    }

    public void a(j jVar) {
        this.f40654a = jVar;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        i1 i1Var = i1.f28685a;
        return i1Var.r(i1Var.o(i1Var.p(str, getConfig().getPrefix()), getConfig()), getConfig());
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[]{new i0(this)};
    }

    @NotNull
    /* renamed from: e */
    public h getConfig() {
        return this.f40655b;
    }

    public j f() {
        return this.f40654a;
    }

    @NotNull
    public final d1.b.a g() {
        return this.f40656c;
    }
}
