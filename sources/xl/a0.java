package xl;

import com.urbanairship.channel.AttributeMutation;
import hn.a;
import kotlin.jvm.internal.Intrinsics;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f46752a = new a0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final c f46753b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f46754c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final b f46755d = b.m(new c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final b f46756e = b.e("kotlin/jvm/internal/RepeatableContainer");

    static {
        c cVar = new c("kotlin.jvm.JvmField");
        f46753b = cVar;
        f46754c = b.m(cVar);
    }

    private a0() {
    }

    @NotNull
    public static final String b(@NotNull String str) {
        if (f(str)) {
            return str;
        }
        return "get" + a.a(str);
    }

    public static final boolean c(@NotNull String str) {
        return r.R(str, "get", false, 2, (Object) null) || r.R(str, "is", false, 2, (Object) null);
    }

    public static final boolean d(@NotNull String str) {
        return r.R(str, AttributeMutation.ATTRIBUTE_ACTION_SET, false, 2, (Object) null);
    }

    @NotNull
    public static final String e(@NotNull String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AttributeMutation.ATTRIBUTE_ACTION_SET);
        if (f(str)) {
            str2 = str.substring(2);
        } else {
            str2 = a.a(str);
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public static final boolean f(@NotNull String str) {
        if (!r.R(str, "is", false, 2, (Object) null) || str.length() == 2) {
            return false;
        }
        char charAt = str.charAt(2);
        if (Intrinsics.b(97, charAt) > 0 || Intrinsics.b(charAt, 122) > 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final b a() {
        return f46756e;
    }
}
