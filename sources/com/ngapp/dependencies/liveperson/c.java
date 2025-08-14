package com.ngapp.dependencies.liveperson;

import java.util.Map;
import le.x;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import sk.y;
import tf.q;
import we.p1;
import xo.j;
import xo.o;

public interface c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f21185a = a.f21186a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f21186a = new a();

        private a() {
        }

        @NotNull
        public final String a(String str) {
            if (p1.u(str)) {
                return "https://" + str;
            }
            String h10 = q.f39874p0.c().h();
            String d10 = d.f21187l.f().d();
            return "https://www." + h10 + d10 + "/";
        }

        @NotNull
        public final Map<String, String> b(String str) {
            return n0.l(y.a("Content-Type", "application/x-www-form-urlencoded"), y.a("x-source", a(str)));
        }
    }

    @NotNull
    @o("/authorize")
    b<x> a(@NotNull @j Map<String, String> map, @NotNull @xo.a String str);
}
