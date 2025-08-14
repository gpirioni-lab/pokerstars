package com.pokerstars.mf;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

public final class u9 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private JsonObject f31731a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f31732b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f31733c = w1.O(this.f31731a.get("text"), "");

    /* renamed from: d  reason: collision with root package name */
    private final float f31734d;

    /* renamed from: e  reason: collision with root package name */
    private final int f31735e;

    public u9(@NotNull JsonObject jsonObject) {
        JsonObject u10 = w1.u(jsonObject, "tournamentPreRegMessage");
        this.f31731a = u10;
        this.f31732b = w1.I(u10.get("on"), false);
        float J = w1.J(this.f31731a.get("duration"), 7.5f);
        this.f31734d = J;
        this.f31735e = (int) (J * ((float) 1000));
    }

    public final int a() {
        return this.f31735e;
    }

    @NotNull
    public final String b() {
        return this.f31733c;
    }

    public final boolean c() {
        return this.f31732b;
    }
}
