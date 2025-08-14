package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import org.jetbrains.annotations.NotNull;

public abstract class c {

    public static final class a extends c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f42870a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final int f42871b;

        static {
            d.a aVar = d.f42873c;
            f42871b = (~(aVar.i() | aVar.d())) & aVar.b();
        }

        private a() {
        }

        public int a() {
            return f42871b;
        }
    }

    public static final class b extends c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f42872a = new b();

        private b() {
        }

        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
