package hl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c extends a implements f<Character> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f38715e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final c f38716f = new c(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(char c10, char c11) {
        super(c10, c11, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (!(d() == cVar.d() && e() == cVar.e())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean g(char c10) {
        return Intrinsics.b(d(), c10) <= 0 && Intrinsics.b(c10, e()) <= 0;
    }

    @NotNull
    /* renamed from: h */
    public Character c() {
        return Character.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    @NotNull
    /* renamed from: i */
    public Character getStart() {
        return Character.valueOf(d());
    }

    public boolean isEmpty() {
        return Intrinsics.b(d(), e()) > 0;
    }

    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}
