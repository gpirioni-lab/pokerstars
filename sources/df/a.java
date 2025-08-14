package df;

import b5.d;
import b5.i;
import b5.s;
import b5.w;
import f5.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

public final class a implements w<b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0658a f38156a = new C0658a((DefaultConstructorMarker) null);

    /* renamed from: df.a$a  reason: collision with other inner class name */
    public static final class C0658a {
        private C0658a() {
        }

        public /* synthetic */ C0658a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return "subscription GetLargePrizeNotifications { getLargePrizeNotifications { id } }";
        }
    }

    public static final class b implements s.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f38157a;

        public b(@NotNull c cVar) {
            this.f38157a = cVar;
        }

        @NotNull
        public final c a() {
            return this.f38157a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.a(this.f38157a, ((b) obj).f38157a);
        }

        public int hashCode() {
            return this.f38157a.hashCode();
        }

        @NotNull
        public String toString() {
            c cVar = this.f38157a;
            return "Data(getLargePrizeNotifications=" + cVar + ")";
        }
    }

    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f38158a;

        public c(@NotNull String str) {
            this.f38158a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f38158a, ((c) obj).f38158a);
        }

        public int hashCode() {
            return this.f38158a.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.f38158a;
            return "GetLargePrizeNotifications(id=" + str + ")";
        }
    }

    public void a(@NotNull g gVar, @NotNull i iVar) {
    }

    @NotNull
    public b5.b<b> b() {
        return d.d(ef.a.f38284a, false, 1, (Object) null);
    }

    @NotNull
    public String c() {
        return f38156a.a();
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == a.class;
    }

    public int hashCode() {
        return n0.b(a.class).hashCode();
    }

    @NotNull
    public String id() {
        return "44980064e58f612127e67c7fa2e1830784fdf49008952a8254a79434a0d6dbf9";
    }

    @NotNull
    public String name() {
        return "GetLargePrizeNotifications";
    }
}
