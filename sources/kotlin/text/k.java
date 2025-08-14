package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

class k extends j {

    static final class a extends t implements Function1<String, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f43393l = new a();

        a() {
            super(1);
        }

        @NotNull
        public final String invoke(@NotNull String str) {
            return str;
        }
    }

    static final class b extends t implements Function1<String, String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f43394l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f43394l = str;
        }

        @NotNull
        public final String invoke(@NotNull String str) {
            return this.f43394l + str;
        }
    }

    private static final Function1<String, String> b(String str) {
        boolean z10;
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return a.f43393l;
        }
        return new b(str);
    }

    private static final int c(String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (!CharsKt__CharJVMKt.b(str.charAt(i10))) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    @NotNull
    public static final String d(@NotNull String str, @NotNull String str2) {
        int i10;
        String invoke;
        List t02 = s.t0(str);
        ArrayList<String> arrayList = new ArrayList<>();
        for (Object next : t02) {
            if (!r.E((String) next)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
        for (String c10 : arrayList) {
            arrayList2.add(Integer.valueOf(c(c10)));
        }
        Integer num = (Integer) z.x0(arrayList2);
        int i11 = 0;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        int length = str.length() + (str2.length() * t02.size());
        Function1<String, String> b10 = b(str2);
        int l10 = r.l(t02);
        ArrayList arrayList3 = new ArrayList();
        for (Object next2 : t02) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            String str3 = (String) next2;
            if ((i11 == 0 || i11 == l10) && r.E(str3)) {
                str3 = null;
            } else {
                String s12 = u.s1(str3, i10);
                if (!(s12 == null || (invoke = b10.invoke(s12)) == null)) {
                    str3 = invoke;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i11 = i12;
        }
        return ((StringBuilder) z.p0(arrayList3, new StringBuilder(length), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 124, (Object) null)).toString();
    }

    @NotNull
    public static final String e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        int i10;
        String invoke;
        if (!r.E(str3)) {
            List t02 = s.t0(str);
            int length = str.length() + (str2.length() * t02.size());
            Function1<String, String> b10 = b(str2);
            int l10 = r.l(t02);
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            for (Object next : t02) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                String str4 = (String) next;
                String str5 = null;
                if ((i11 == 0 || i11 == l10) && r.E(str4)) {
                    str4 = null;
                } else {
                    int length2 = str4.length();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length2) {
                            i10 = -1;
                            break;
                        } else if (!CharsKt__CharJVMKt.b(str4.charAt(i13))) {
                            i10 = i13;
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i10 != -1 && r.Q(str4, str3, i10, false, 4, (Object) null)) {
                        str5 = str4.substring(i10 + str3.length());
                    }
                    if (!(str5 == null || (invoke = b10.invoke(str5)) == null)) {
                        str4 = invoke;
                    }
                }
                if (str4 != null) {
                    arrayList.add(str4);
                }
                i11 = i12;
            }
            return ((StringBuilder) z.p0(arrayList, new StringBuilder(length), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 124, (Object) null)).toString();
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    @NotNull
    public static String f(@NotNull String str) {
        return d(str, "");
    }

    @NotNull
    public static final String g(@NotNull String str, @NotNull String str2) {
        return e(str, "", str2);
    }

    public static /* synthetic */ String h(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return g(str, str2);
    }
}
