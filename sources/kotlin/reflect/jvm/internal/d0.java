package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import ul.d;

public final class d0 {

    static final class a extends t implements Function1<Class<?>, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f42615l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(Class<?> cls) {
            return d.b(cls);
        }
    }

    /* access modifiers changed from: private */
    public static final String b(Method method) {
        return method.getName() + m.Z(method.getParameterTypes(), "", "(", ")", 0, (CharSequence) null, a.f42615l, 24, (Object) null) + d.b(method.getReturnType());
    }
}
