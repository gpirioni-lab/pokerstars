package wf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import le.j0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.p1;
import we.v;

public final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f40645a = new h0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f40646b = "1534";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f40647c = "JE";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final m f40648d = o.a(b.f40651l);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final m f40649e = o.a(a.f40650l);

    static final class a extends t implements Function0<List<? extends j0>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f40650l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final List<j0> invoke() {
            String[] iSOCountries = Locale.getISOCountries();
            ArrayList arrayList = new ArrayList(iSOCountries.length);
            for (String str : iSOCountries) {
                arrayList.add(new j0(str, "+" + h0.f40645a.h().getCountryCodeForRegion(str)));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object next : arrayList) {
                if (!Intrinsics.a(((j0) next).d(), "+0")) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
    }

    static final class b extends t implements Function0<PhoneNumberUtil> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f40651l = new b();

        b() {
            super(0);
        }

        /* renamed from: b */
        public final PhoneNumberUtil invoke() {
            return PhoneNumberUtil.getInstance();
        }
    }

    private h0() {
    }

    private final List<j0> g() {
        return (List) f40649e.getValue();
    }

    /* access modifiers changed from: private */
    public final PhoneNumberUtil h() {
        return (PhoneNumberUtil) f40648d.getValue();
    }

    public final String b(String str) {
        List<String> b10;
        MatchResult c10 = Regex.c(new Regex("\\d+"), p1.C(str), 0, 2, (Object) null);
        if (c10 == null || (b10 = c10.b()) == null) {
            return null;
        }
        return (String) z.j0(b10);
    }

    public final j0 c(@NotNull Phonenumber.PhoneNumber phoneNumber) {
        Object obj;
        List<j0> g10 = g();
        ArrayList arrayList = new ArrayList();
        for (T next : g10) {
            String d10 = ((j0) next).d();
            int countryCode = phoneNumber.getCountryCode();
            if (Intrinsics.a(d10, "+" + countryCode)) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (f40645a.h().isValidNumberForRegion(phoneNumber, ((j0) obj).c())) {
                break;
            }
        }
        return (j0) obj;
    }

    public final j0 d(@NotNull String str) {
        T t10;
        Iterator<T> it = g().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((j0) t10).c(), str)) {
                break;
            }
        }
        return (j0) t10;
    }

    @NotNull
    public final String e() {
        return f40646b;
    }

    @NotNull
    public final String f() {
        return f40647c;
    }

    public final Phonenumber.PhoneNumber i(@NotNull String str) {
        try {
            PhoneNumberUtil instance = PhoneNumberUtil.getInstance();
            return instance.parse("+" + str, "");
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final List<j0> j() {
        j4 j4Var = j4.f31247a;
        if (w1.o(j4Var.q(), new String[0]).size() == 0) {
            return z.K0(g());
        }
        JsonArray<JsonElement> o10 = w1.o(j4Var.q(), new String[0]);
        ArrayList arrayList = new ArrayList(s.u(o10, 10));
        for (JsonElement O : o10) {
            arrayList.add(w1.O(O, ""));
        }
        List<j0> g10 = g();
        ArrayList arrayList2 = new ArrayList();
        for (T next : g10) {
            if (arrayList.contains(((j0) next).c())) {
                arrayList2.add(next);
            }
        }
        return z.K0(arrayList2);
    }

    @NotNull
    public final List<j0> k(j0 j0Var) {
        List<String> b10 = v.f28792a.b();
        ArrayList arrayList = new ArrayList();
        for (String d10 : b10) {
            j0 d11 = f40645a.d(d10);
            if (d11 != null) {
                arrayList.add(d11);
            }
        }
        List V0 = z.V0(arrayList);
        if (j0Var != null && !V0.contains(j0Var)) {
            V0.add(j0Var);
        }
        return z.K0(V0);
    }
}
