package com.pokerstars.mf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public abstract class k3 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f31309b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31310a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String str) {
            if (str == null || !r.R(str, "poker-", false, 2, (Object) null) || e(str) || d(str)) {
                return false;
            }
            return true;
        }

        public final boolean b(String str) {
            return str != null && new Regex(".+\\.search-.+").g(str);
        }

        public final boolean c(String str) {
            return str != null && s.W(str, "tournamentSatellites", false, 2, (Object) null);
        }

        public final boolean d(String str) {
            return str != null && Intrinsics.a(str, "tickets");
        }

        public final boolean e(String str) {
            return str != null && new Regex(".+\\.wizard-.+").g(str);
        }
    }

    public k3(@NotNull String str) {
        this.f31310a = str;
    }

    public static final boolean b(String str) {
        return f31309b.a(str);
    }

    @NotNull
    public final String a() {
        return this.f31310a;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.a(cls2, cls) && Intrinsics.a(this.f31310a, ((k3) obj).f31310a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f31310a.hashCode();
    }
}
