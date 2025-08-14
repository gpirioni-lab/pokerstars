package kotlin.reflect.jvm.internal.impl.types;

import gn.c;
import gn.e;
import gn.s;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b1 extends e<z0<?>, z0<?>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f42936b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b1 f42937c = new b1((List<? extends z0<?>>) r.j());

    public static final class a extends s<z0<?>, z0<?>> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public int b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String str, @NotNull Function1<? super String, Integer> function1) {
            int intValue;
            Integer num = concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                Integer num2 = concurrentHashMap.get(str);
                if (num2 == null) {
                    Integer invoke = function1.invoke(str);
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(invoke.intValue()));
                    num2 = invoke;
                }
                intValue = num2.intValue();
            }
            return intValue;
        }

        @NotNull
        public final b1 g(@NotNull List<? extends z0<?>> list) {
            if (list.isEmpty()) {
                return h();
            }
            return new b1(list, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b1 h() {
            return b1.f42937c;
        }
    }

    private b1(List<? extends z0<?>> list) {
        for (z0 z0Var : list) {
            d(z0Var.b(), z0Var);
        }
    }

    public /* synthetic */ b1(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends z0<?>>) list);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public s<z0<?>, z0<?>> c() {
        return f42936b;
    }

    @NotNull
    public final b1 f(@NotNull b1 b1Var) {
        z0 z0Var;
        if (isEmpty() && b1Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        for (Number intValue : f42936b.e()) {
            int intValue2 = intValue.intValue();
            z0 z0Var2 = (z0) b().get(intValue2);
            z0 z0Var3 = (z0) b1Var.b().get(intValue2);
            if (z0Var2 != null) {
                z0Var = z0Var2.a(z0Var3);
            } else if (z0Var3 != null) {
                z0Var = z0Var3.a(z0Var2);
            } else {
                z0Var = null;
            }
            jn.a.a(arrayList, z0Var);
        }
        return f42936b.g(arrayList);
    }

    public final boolean g(@NotNull z0<?> z0Var) {
        if (b().get(f42936b.d(z0Var.b())) != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final b1 h(@NotNull b1 b1Var) {
        z0 z0Var;
        if (isEmpty() && b1Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        for (Number intValue : f42936b.e()) {
            int intValue2 = intValue.intValue();
            z0 z0Var2 = (z0) b().get(intValue2);
            z0 z0Var3 = (z0) b1Var.b().get(intValue2);
            if (z0Var2 != null) {
                z0Var = z0Var2.c(z0Var3);
            } else if (z0Var3 != null) {
                z0Var = z0Var3.c(z0Var2);
            } else {
                z0Var = null;
            }
            jn.a.a(arrayList, z0Var);
        }
        return f42936b.g(arrayList);
    }

    @NotNull
    public final b1 i(@NotNull z0<?> z0Var) {
        if (g(z0Var)) {
            return this;
        }
        if (isEmpty()) {
            return new b1(z0Var);
        }
        return f42936b.g(z.D0(z.T0(this), z0Var));
    }

    @NotNull
    public final b1 j(@NotNull z0<?> z0Var) {
        if (isEmpty()) {
            return this;
        }
        c b10 = b();
        ArrayList arrayList = new ArrayList();
        for (Object next : b10) {
            if (!Intrinsics.a((z0) next, z0Var)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() == b().b()) {
            return this;
        }
        return f42936b.g(arrayList);
    }

    private b1(z0<?> z0Var) {
        this((List<? extends z0<?>>) q.e(z0Var));
    }
}
