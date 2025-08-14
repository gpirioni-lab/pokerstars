package mm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class d {

    public static final class a extends d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f43993a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f43994b;

        public a(@NotNull String str, @NotNull String str2) {
            super((DefaultConstructorMarker) null);
            this.f43993a = str;
            this.f43994b = str2;
        }

        @NotNull
        public String a() {
            return c() + ':' + b();
        }

        @NotNull
        public String b() {
            return this.f43994b;
        }

        @NotNull
        public String c() {
            return this.f43993a;
        }

        @NotNull
        public final String d() {
            return this.f43993a;
        }

        @NotNull
        public final String e() {
            return this.f43994b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f43993a, aVar.f43993a) && Intrinsics.a(this.f43994b, aVar.f43994b);
        }

        public int hashCode() {
            return (this.f43993a.hashCode() * 31) + this.f43994b.hashCode();
        }
    }

    public static final class b extends d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f43995a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f43996b;

        public b(@NotNull String str, @NotNull String str2) {
            super((DefaultConstructorMarker) null);
            this.f43995a = str;
            this.f43996b = str2;
        }

        @NotNull
        public String a() {
            return c() + b();
        }

        @NotNull
        public String b() {
            return this.f43996b;
        }

        @NotNull
        public String c() {
            return this.f43995a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f43995a, bVar.f43995a) && Intrinsics.a(this.f43996b, bVar.f43996b);
        }

        public int hashCode() {
            return (this.f43995a.hashCode() * 31) + this.f43996b.hashCode();
        }
    }

    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String a();

    @NotNull
    public abstract String b();

    @NotNull
    public abstract String c();

    @NotNull
    public final String toString() {
        return a();
    }
}
