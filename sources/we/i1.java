package we;

import ag.g;
import android.view.View;
import cf.i0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import qe.h;
import sk.y;
import wf.b1;
import wf.r0;
import wf.u0;

public final class i1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i1 f28685a = new i1();

    public interface a {
        void a();

        void b();

        void c();
    }

    static final class b extends t implements Function1<MatchResult, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f28686l = new b();

        b() {
            super(1);
        }

        /* renamed from: b */
        public final String invoke(@NotNull MatchResult matchResult) {
            return (String) z.k0(matchResult.b(), 1);
        }
    }

    private i1() {
    }

    private final <T> T b(List<? extends Pair<? extends T, Boolean>> list) {
        Object obj;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (Pair pair : list) {
            arrayList.add(y.a(pair.a(), Boolean.valueOf(((Boolean) pair.b()).booleanValue())));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!((Boolean) ((Pair) obj).b()).booleanValue()) {
                break;
            }
        }
        Pair pair2 = (Pair) obj;
        if (pair2 != null) {
            return pair2.c();
        }
        return null;
    }

    private final void d(i0 i0Var) {
        r0 r0Var = (r0) b(q(i0Var.O()));
        if (r0Var != null) {
            r0Var.d();
        }
    }

    private final boolean j(char c10) {
        return Pattern.matches("\\p{P}", String.valueOf(c10));
    }

    private final boolean k(char c10) {
        return Pattern.matches("\\p{S}", String.valueOf(c10));
    }

    private final List<Pair<r0, Boolean>> q(List<? extends r0> list) {
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (r0 r0Var : list) {
            arrayList.add(y.a(r0Var, Boolean.valueOf(r0Var.f().isValid())));
        }
        return arrayList;
    }

    @NotNull
    public final List<String> a(@NotNull Regex regex, @NotNull String str) {
        return q.I(q.C(Regex.e(regex, str, 0, 2, (Object) null), b.f28686l));
    }

    public final String c(@NotNull Regex regex, @NotNull String str) {
        List<String> b10;
        MatchResult c10 = Regex.c(regex, str, 0, 2, (Object) null);
        if (c10 == null || (b10 = c10.b()) == null) {
            return null;
        }
        return (String) z.k0(b10, 1);
    }

    public final void e(@NotNull List<? extends Pair<? extends i0, Boolean>> list) {
        i0 i0Var = (i0) b(list);
        if (i0Var != null) {
            d(i0Var);
        }
    }

    public final boolean f(@NotNull List<? extends r0> list, View view) {
        T t10;
        if (view == null) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((r0) t10).a(), view)) {
                break;
            }
        }
        int m02 = z.m0(list, (r0) t10);
        if (!(m02 == -1 || m02 == r.l(list))) {
            for (r0 r0Var : z.Z(list, m02 + 1)) {
                if (r0Var.c() && r0Var.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g(@NotNull String str, char c10) {
        switch (str.hashCode()) {
            case -2000515510:
                if (str.equals("numbers")) {
                    return Character.isDigit(c10);
                }
                break;
            case -1743438373:
                if (str.equals("symbols")) {
                    return k(c10);
                }
                break;
            case -1310775452:
                if (str.equals("punctuationCharacters")) {
                    return j(c10);
                }
                break;
            case -5670506:
                if (str.equals("whitespaces")) {
                    return CharsKt__CharJVMKt.b(c10);
                }
                break;
            case 68378893:
                if (str.equals("letters")) {
                    return Character.isLetter(c10);
                }
                break;
            case 1136473388:
                if (str.equals("alpha_numeric")) {
                    return Character.isLetterOrDigit(c10);
                }
                break;
        }
        return true;
    }

    public final boolean h(Regex regex, @NotNull List<String> list, char c10) {
        boolean z10;
        if (regex == null || regex.g(String.valueOf(c10))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        if (list.isEmpty()) {
            list = q.e("none");
        }
        ArrayList<Boolean> arrayList = new ArrayList<>(s.u(list, 10));
        for (String g10 : list) {
            arrayList.add(Boolean.valueOf(f28685a.g(g10, c10)));
        }
        if (!arrayList.isEmpty()) {
            for (Boolean booleanValue : arrayList) {
                if (booleanValue.booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(String str, char c10, @NotNull String str2) {
        return str != null && r.R(str2, str, false, 2, (Object) null) && s.V(str, c10, false, 2, (Object) null);
    }

    @NotNull
    public final qe.b l(@NotNull JsonElement jsonElement, @NotNull String str) {
        String str2;
        JsonElement jsonElement2 = jsonElement;
        String z10 = w1.z(jsonElement, "title");
        String z11 = w1.z(jsonElement, OTUXParamsKeys.OT_UX_DESCRIPTION);
        if (z11 != null) {
            str2 = r.L(z11, "\n", "", false, 4, (Object) null);
        } else {
            str2 = null;
        }
        return new qe.b(str, (String) null, z10, (String) null, (String) null, str2);
    }

    @NotNull
    public final qe.b m(@NotNull JsonElement jsonElement, @NotNull String str) {
        Regex regex;
        Regex regex2;
        Regex regex3;
        Regex regex4;
        Regex regex5;
        Regex regex6;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List<String> a10;
        JsonElement jsonElement2 = jsonElement;
        String str7 = str;
        String z10 = w1.z(jsonElement2, "bonusCodeRegex");
        String str8 = null;
        if (z10 != null) {
            regex = new Regex(z10);
        } else {
            regex = null;
        }
        String z11 = w1.z(jsonElement2, "backgroundImageRegex");
        if (z11 != null) {
            regex2 = new Regex(z11);
        } else {
            regex2 = null;
        }
        String z12 = w1.z(jsonElement2, "infoParagraphRegex");
        if (z12 != null) {
            regex3 = new Regex(z12);
        } else {
            regex3 = null;
        }
        String z13 = w1.z(jsonElement2, "termsDivRegex");
        if (z13 != null) {
            regex4 = new Regex(z13);
        } else {
            regex4 = null;
        }
        String z14 = w1.z(jsonElement2, "headerRegex");
        if (z14 != null) {
            regex5 = new Regex(z14);
        } else {
            regex5 = null;
        }
        String z15 = w1.z(jsonElement2, "termsParagraphsRegex");
        if (z15 != null) {
            regex6 = new Regex(z15);
        } else {
            regex6 = null;
        }
        if (regex4 == null || (str2 = c(regex4, str7)) == null) {
            str2 = "";
        }
        if (regex != null) {
            str3 = c(regex, str7);
        } else {
            str3 = null;
        }
        if (regex2 != null) {
            str4 = c(regex2, str7);
        } else {
            str4 = null;
        }
        if (regex3 != null) {
            str5 = c(regex3, str7);
        } else {
            str5 = null;
        }
        if (regex5 != null) {
            str6 = c(regex5, str2);
        } else {
            str6 = null;
        }
        if (!(regex6 == null || (a10 = a(regex6, str2)) == null)) {
            str8 = z.r0(a10, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        return new qe.b(str3, str4, (String) null, str5, str6, str8);
    }

    @NotNull
    public final JsonArray n(@NotNull JsonArray jsonArray) {
        w1 w1Var = w1.f31774a;
        IntRange r10 = m.r(0, jsonArray.size());
        ArrayList arrayList = new ArrayList(s.u(r10, 10));
        Iterator it = r10.iterator();
        while (it.hasNext()) {
            arrayList.add(w1.f(w1.L(jsonArray.get(((h0) it).nextInt()))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (g.c(((JsonObject) next).get("visibility"), false, 2, (Object) null)) {
                arrayList2.add(next);
            }
        }
        return w1Var.S(arrayList2);
    }

    @NotNull
    public final String o(@NotNull CharSequence charSequence, @NotNull h hVar) {
        boolean z10;
        String obj = charSequence.toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < obj.length(); i10++) {
            char charAt = obj.charAt(i10);
            if (!hVar.d() || !hVar.c() || !CharsKt__CharJVMKt.b(charAt)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    @NotNull
    public final String p(@NotNull CharSequence charSequence, String str) {
        boolean z10;
        String obj = charSequence.toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < obj.length(); i10++) {
            char charAt = obj.charAt(i10);
            if (str != null) {
                z10 = s.V(str, charAt, false, 2, (Object) null);
            } else {
                z10 = false;
            }
            if (!z10) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    @NotNull
    public final b1 r(@NotNull String str, @NotNull u0 u0Var) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && u0Var.getMin() > 0) {
            return b1.Empty;
        }
        if (str.length() < u0Var.getMin()) {
            return b1.Min;
        }
        if (str.length() > u0Var.getMax()) {
            return b1.Max;
        }
        return b1.Valid;
    }
}
