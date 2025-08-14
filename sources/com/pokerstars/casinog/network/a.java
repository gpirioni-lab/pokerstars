package com.pokerstars.casinog.network;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import sk.y;
import xo.j;
import xo.o;

public interface a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0352a f24835a = C0352a.f24836a;

    /* renamed from: com.pokerstars.casinog.network.a$a  reason: collision with other inner class name */
    public static final class C0352a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ C0352a f24836a = new C0352a();

        private C0352a() {
        }

        @NotNull
        public final Map<String, String> a() {
            return m0.f(y.a("Content-Type", "application/json"));
        }
    }

    @NotNull
    @o("geocomplyemulator/player")
    b<String> a(@NotNull @j Map<String, String> map, @NotNull @xo.a String str);
}
