package ol;

import gm.z;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import ml.k;
import nm.b;
import nm.d;
import org.jetbrains.annotations.NotNull;
import um.e;

public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f44356a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f44357b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Set<String> f44358c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Set<String> f44359d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Set<String> f44360e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Set<String> f44361f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Set<String> f44362g;

    static {
        k kVar = new k();
        f44356a = kVar;
        z zVar = z.f41716a;
        f44357b = u0.m(zVar.f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f44358c = u0.l(u0.l(u0.l(u0.l(u0.l(u0.l(kVar.b(), zVar.f("List", "sort(Ljava/util/Comparator;)V")), zVar.e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), zVar.e("Double", "isInfinite()Z", "isNaN()Z")), zVar.e("Float", "isInfinite()Z", "isNaN()Z")), zVar.e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), zVar.e("CharSequence", "isEmpty()Z"));
        f44359d = u0.l(u0.l(u0.l(u0.l(u0.l(u0.l(zVar.e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), zVar.f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), zVar.e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), zVar.e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), zVar.f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), zVar.f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), zVar.f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f44360e = u0.l(u0.l(zVar.f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), zVar.f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), zVar.f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set<String> a10 = kVar.a();
        String[] b10 = zVar.b("D");
        Set l10 = u0.l(a10, zVar.e("Float", (String[]) Arrays.copyOf(b10, b10.length)));
        String[] b11 = zVar.b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f44361f = u0.l(l10, zVar.e("String", (String[]) Arrays.copyOf(b11, b11.length)));
        String[] b12 = zVar.b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f44362g = zVar.e("Throwable", (String[]) Arrays.copyOf(b12, b12.length));
    }

    private k() {
    }

    private final Set<String> a() {
        z zVar = z.f41716a;
        e eVar = e.BYTE;
        List<e> m10 = r.m(e.BOOLEAN, eVar, e.DOUBLE, e.FLOAT, eVar, e.INT, e.LONG, e.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (e wrapperFqName : m10) {
            String c10 = wrapperFqName.getWrapperFqName().g().c();
            String[] b10 = zVar.b("Ljava/lang/String;");
            boolean unused = w.z(linkedHashSet, zVar.e(c10, (String[]) Arrays.copyOf(b10, b10.length)));
        }
        return linkedHashSet;
    }

    private final Set<String> b() {
        z zVar = z.f41716a;
        List<e> m10 = r.m(e.BOOLEAN, e.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (e eVar : m10) {
            String c10 = eVar.getWrapperFqName().g().c();
            boolean unused = w.z(linkedHashSet, zVar.e(c10, eVar.getJavaKeywordName() + "Value()" + eVar.getDesc()));
        }
        return linkedHashSet;
    }

    @NotNull
    public final Set<String> c() {
        return f44357b;
    }

    @NotNull
    public final Set<String> d() {
        return f44361f;
    }

    @NotNull
    public final Set<String> e() {
        return f44358c;
    }

    @NotNull
    public final Set<String> f() {
        return f44360e;
    }

    @NotNull
    public final Set<String> g() {
        return f44362g;
    }

    @NotNull
    public final Set<String> h() {
        return f44359d;
    }

    public final boolean i(@NotNull d dVar) {
        return Intrinsics.a(dVar, k.a.f43941i) || ml.k.e(dVar);
    }

    public final boolean j(@NotNull d dVar) {
        if (i(dVar)) {
            return true;
        }
        b n10 = c.f44290a.n(dVar);
        if (n10 == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(n10.b().b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
