package com.pokerstars.mf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class o0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f31425a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f31426b;

    /* renamed from: c  reason: collision with root package name */
    private final long f31427c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f31428d;

    /* renamed from: e  reason: collision with root package name */
    private final long f31429e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<a> f31430f;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final JsonElement f31431a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f31432b;

        /* renamed from: c  reason: collision with root package name */
        private final long f31433c;

        public a(@NotNull JsonElement jsonElement) {
            this.f31431a = jsonElement;
            this.f31432b = p1.C(w1.z(jsonElement, "curr"));
            this.f31433c = w1.w(jsonElement, "val", 0);
        }

        public final long a() {
            return this.f31433c;
        }

        @NotNull
        public final String b() {
            return this.f31432b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.a(this.f31431a, ((a) obj).f31431a);
        }

        public int hashCode() {
            return this.f31431a.hashCode();
        }

        @NotNull
        public String toString() {
            JsonElement jsonElement = this.f31431a;
            return "Currency(jsonElement=" + jsonElement + ")";
        }
    }

    public o0(@NotNull JsonObject jsonObject) {
        this.f31425a = jsonObject;
        this.f31426b = w1.p(jsonObject, "dis", false);
        this.f31427c = w1.w(jsonObject, "key", 0);
        this.f31428d = p1.C(w1.z(jsonObject, "cur"));
        this.f31429e = w1.w(jsonObject, "pval", 0);
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = w1.n(jsonObject, "jpool").iterator();
        while (it.hasNext()) {
            arrayList.add(new a(w1.L(it.next())));
        }
        this.f31430f = arrayList;
    }

    public final long a() {
        return this.f31429e;
    }

    @NotNull
    public final List<a> b() {
        return this.f31430f;
    }

    @NotNull
    public final String c() {
        return this.f31428d;
    }

    public final long d() {
        return this.f31427c;
    }

    public final boolean e() {
        return this.f31426b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && Intrinsics.a(this.f31425a, ((o0) obj).f31425a);
    }

    public int hashCode() {
        return this.f31425a.hashCode();
    }

    @NotNull
    public String toString() {
        JsonObject jsonObject = this.f31425a;
        return "MfCasinoJackpotPayload(payload=" + jsonObject + ")";
    }
}
