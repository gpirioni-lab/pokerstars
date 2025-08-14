package com.pokerstars.mf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class n3 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f31409f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final JsonArray f31410a;

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f31411b;

    /* renamed from: c  reason: collision with root package name */
    private final Long f31412c;

    /* renamed from: d  reason: collision with root package name */
    private final Long f31413d;

    /* renamed from: e  reason: collision with root package name */
    private final String f31414e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public n3(JsonElement jsonElement) {
        this.f31410a = w1.n(jsonElement, "results");
        this.f31411b = Boolean.valueOf(w1.p(jsonElement, "open", false));
        this.f31412c = Long.valueOf(w1.w(jsonElement, "openingDateTime", -1));
        this.f31413d = Long.valueOf(w1.w(jsonElement, "numPlayers", -1));
        this.f31414e = w1.A(jsonElement, "videoSnapshot", "thumbnails", "XL");
    }

    public final Long a() {
        return this.f31413d;
    }

    public final Long b() {
        return this.f31412c;
    }

    public final JsonArray c() {
        return this.f31410a;
    }

    public final String d() {
        return this.f31414e;
    }
}
