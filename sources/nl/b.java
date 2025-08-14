package nl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ml.k;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public enum b {
    Function(k.f43920v, "Function", false, false),
    SuspendFunction(k.f43912n, "SuspendFunction", true, false),
    KFunction(r4, "KFunction", false, true),
    KSuspendFunction(r4, "KSuspendFunction", true, true);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String classNamePrefix;
    private final boolean isReflectType;
    private final boolean isSuspendType;
    @NotNull
    private final c packageFqName;

    public static final class a {

        /* renamed from: nl.b$a$a  reason: collision with other inner class name */
        public static final class C0819a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final b f44035a;

            /* renamed from: b  reason: collision with root package name */
            private final int f44036b;

            public C0819a(@NotNull b bVar, int i10) {
                this.f44035a = bVar;
                this.f44036b = i10;
            }

            @NotNull
            public final b a() {
                return this.f44035a;
            }

            public final int b() {
                return this.f44036b;
            }

            @NotNull
            public final b c() {
                return this.f44035a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0819a)) {
                    return false;
                }
                C0819a aVar = (C0819a) obj;
                return this.f44035a == aVar.f44035a && this.f44036b == aVar.f44036b;
            }

            public int hashCode() {
                return (this.f44035a.hashCode() * 31) + this.f44036b;
            }

            @NotNull
            public String toString() {
                return "KindWithArity(kind=" + this.f44035a + ", arity=" + this.f44036b + ')';
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Integer d(String str) {
            boolean z10;
            boolean z11;
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            int length = str.length();
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                int charAt = str.charAt(i11) - '0';
                if (charAt < 0 || charAt >= 10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    return null;
                }
                i10 = (i10 * 10) + charAt;
            }
            return Integer.valueOf(i10);
        }

        public final b a(@NotNull c cVar, @NotNull String str) {
            boolean z10;
            for (b bVar : b.values()) {
                if (!Intrinsics.a(bVar.getPackageFqName(), cVar) || !r.R(str, bVar.getClassNamePrefix(), false, 2, (Object) null)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    return bVar;
                }
            }
            return null;
        }

        public final b b(@NotNull String str, @NotNull c cVar) {
            C0819a c10 = c(str, cVar);
            if (c10 != null) {
                return c10.c();
            }
            return null;
        }

        public final C0819a c(@NotNull String str, @NotNull c cVar) {
            Integer d10;
            b a10 = a(cVar, str);
            if (a10 == null || (d10 = d(str.substring(a10.getClassNamePrefix().length()))) == null) {
                return null;
            }
            return new C0819a(a10, d10.intValue());
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private b(c cVar, String str, boolean z10, boolean z11) {
        this.packageFqName = cVar;
        this.classNamePrefix = str;
        this.isSuspendType = z10;
        this.isReflectType = z11;
    }

    @NotNull
    public final String getClassNamePrefix() {
        return this.classNamePrefix;
    }

    @NotNull
    public final c getPackageFqName() {
        return this.packageFqName;
    }

    @NotNull
    public final f numberedClassName(int i10) {
        return f.m(this.classNamePrefix + i10);
    }
}
