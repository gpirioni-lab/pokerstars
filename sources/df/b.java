package df;

import b5.d;
import b5.i;
import b5.s;
import b5.v;
import f5.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

public final class b implements v<C0659b> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f38159a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return "query GetUnreadNotifications { getUnreadNotifications { id } }";
        }
    }

    /* renamed from: df.b$b  reason: collision with other inner class name */
    public static final class C0659b implements s.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f38160a;

        public C0659b(@NotNull List<c> list) {
            this.f38160a = list;
        }

        @NotNull
        public final List<c> a() {
            return this.f38160a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0659b) && Intrinsics.a(this.f38160a, ((C0659b) obj).f38160a);
        }

        public int hashCode() {
            return this.f38160a.hashCode();
        }

        @NotNull
        public String toString() {
            List<c> list = this.f38160a;
            return "Data(getUnreadNotifications=" + list + ")";
        }
    }

    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f38161a;

        public c(@NotNull String str) {
            this.f38161a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f38161a, ((c) obj).f38161a);
        }

        public int hashCode() {
            return this.f38161a.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.f38161a;
            return "GetUnreadNotification(id=" + str + ")";
        }
    }

    public void a(@NotNull g gVar, @NotNull i iVar) {
    }

    @NotNull
    public b5.b<C0659b> b() {
        return d.d(ef.c.f38288a, false, 1, (Object) null);
    }

    @NotNull
    public String c() {
        return f38159a.a();
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == b.class;
    }

    public int hashCode() {
        return n0.b(b.class).hashCode();
    }

    @NotNull
    public String id() {
        return "0c62c92484f974df4ece493e124ed8e38c048b465a8e9b687b7623b10c355d81";
    }

    @NotNull
    public String name() {
        return "GetUnreadNotifications";
    }
}
