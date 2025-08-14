package gm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final z f41716a = new z();

    static final class a extends t implements Function1<String, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41717l = new a();

        a() {
            super(1);
        }

        @NotNull
        public final CharSequence invoke(@NotNull String str) {
            return z.f41716a.c(str);
        }
    }

    private z() {
    }

    /* access modifiers changed from: private */
    public final String c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return Matrix.MATRIX_TYPE_RANDOM_LT + str + ';';
    }

    @NotNull
    public final String[] b(@NotNull String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @NotNull
    public final Set<String> d(@NotNull String str, @NotNull String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + '.' + str2);
        }
        return linkedHashSet;
    }

    @NotNull
    public final Set<String> e(@NotNull String str, @NotNull String... strArr) {
        return d(h(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final Set<String> f(@NotNull String str, @NotNull String... strArr) {
        return d(i(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final String g(@NotNull String str) {
        return "java/util/function/" + str;
    }

    @NotNull
    public final String h(@NotNull String str) {
        return "java/lang/" + str;
    }

    @NotNull
    public final String i(@NotNull String str) {
        return "java/util/" + str;
    }

    @NotNull
    public final String j(@NotNull String str, @NotNull List<String> list, @NotNull String str2) {
        return str + '(' + z.r0(list, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f41717l, 30, (Object) null) + ')' + c(str2);
    }

    @NotNull
    public final String k(@NotNull String str, @NotNull String str2) {
        return str + '.' + str2;
    }
}
