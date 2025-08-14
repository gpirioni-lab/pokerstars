package gm;

import km.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lm.a;
import mm.d;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class v {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f41713b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f41714a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final v a(@NotNull String str, @NotNull String str2) {
            return new v(str + '#' + str2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final v b(@NotNull d dVar) {
            if (dVar instanceof d.b) {
                return d(dVar.c(), dVar.b());
            }
            if (dVar instanceof d.a) {
                return a(dVar.c(), dVar.b());
            }
            throw new r();
        }

        @NotNull
        public final v c(@NotNull c cVar, @NotNull a.c cVar2) {
            return d(cVar.getString(cVar2.s()), cVar.getString(cVar2.r()));
        }

        @NotNull
        public final v d(@NotNull String str, @NotNull String str2) {
            return new v(str + str2, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final v e(@NotNull v vVar, int i10) {
            return new v(vVar.a() + '@' + i10, (DefaultConstructorMarker) null);
        }
    }

    private v(String str) {
        this.f41714a = str;
    }

    public /* synthetic */ v(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String a() {
        return this.f41714a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.a(this.f41714a, ((v) obj).f41714a);
    }

    public int hashCode() {
        return this.f41714a.hashCode();
    }

    @NotNull
    public String toString() {
        return "MemberSignature(signature=" + this.f41714a + ')';
    }
}
