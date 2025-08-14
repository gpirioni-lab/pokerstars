package se;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import retrofit2.d;
import retrofit2.u;
import retrofit2.v;
import wo.k;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28179a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static c f28180b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static d f28181c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final d b() {
            if (c.f28181c == null) {
                synchronized (n0.b(c.class)) {
                    c.f28179a.d();
                    Unit unit = Unit.f39065a;
                }
            }
            d b10 = c.f28181c;
            if (b10 == null) {
                return null;
            }
            return b10;
        }

        private final void d() {
            c.f28181c = (d) new v.b().g(we.n0.f()).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c("https://api.addressy.com/").e().b(d.class);
        }

        @NotNull
        public final c c() {
            if (c.f28180b == null) {
                c.f28180b = new c((DefaultConstructorMarker) null);
            }
            c a10 = c.f28180b;
            if (a10 == null) {
                return null;
            }
            return a10;
        }
    }

    public static final class b implements d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f28182a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function1<ne.c, Unit> f28183b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function1<List<ne.b>, Unit> f28184c;

        b(c cVar, Function1<? super ne.c, Unit> function1, Function1<? super List<ne.b>, Unit> function12) {
            this.f28182a = cVar;
            this.f28183b = function1;
            this.f28184c = function12;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            Function1<ne.c, Unit> function1 = this.f28183b;
            if (function1 != null) {
                function1.invoke(w1.j(new JsonObject(), ne.c.class));
            }
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull u<JsonObject> uVar) {
            Function1<ne.c, Unit> function1;
            JsonArray<JsonElement> c10 = this.f28182a.h(uVar, this.f28183b);
            if (c10 == null && (function1 = this.f28183b) != null) {
                function1.invoke(w1.j(new JsonObject(), ne.c.class));
            }
            if (c10 != null) {
                Function1<List<ne.b>, Unit> function12 = this.f28184c;
                ArrayList arrayList = new ArrayList();
                for (JsonElement j10 : c10) {
                    arrayList.add(w1.j(j10, ne.b.class));
                }
                function12.invoke(arrayList);
            }
        }
    }

    /* renamed from: se.c$c  reason: collision with other inner class name */
    public static final class C0428c implements d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f28185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function1<ne.c, Unit> f28186b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function1<ne.d, Unit> f28187c;

        C0428c(c cVar, Function1<? super ne.c, Unit> function1, Function1<? super ne.d, Unit> function12) {
            this.f28185a = cVar;
            this.f28186b = function1;
            this.f28187c = function12;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            Function1<ne.c, Unit> function1 = this.f28186b;
            if (function1 != null) {
                function1.invoke(w1.j(new JsonObject(), ne.c.class));
            }
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull u<JsonObject> uVar) {
            Function1<ne.c, Unit> function1;
            JsonArray c10 = this.f28185a.h(uVar, this.f28186b);
            if (c10 == null && (function1 = this.f28186b) != null) {
                function1.invoke(w1.j(new JsonObject(), ne.c.class));
            }
            if (c10 != null) {
                this.f28187c.invoke(w1.j((JsonElement) z.g0(c10), ne.d.class));
            }
        }
    }

    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void g(c cVar, String str, Boolean bool, String str2, String str3, String str4, Integer num, String str5, Boolean bool2, String str6, String str7, Function1 function1, Function1 function12, int i10, Object obj) {
        int i11 = i10;
        cVar.f(str, (i11 & 2) != 0 ? Boolean.FALSE : bool, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : bool2, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : str7, function1, (i11 & 2048) != 0 ? null : function12);
    }

    /* access modifiers changed from: private */
    public final JsonArray h(u<JsonObject> uVar, Function1<? super ne.c, Unit> function1) {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        Class cls = ne.c.class;
        if (!uVar.f() || uVar.a() == null) {
            JsonObject a10 = uVar.a();
            if (a10 == null || function1 == null) {
                return null;
            }
            function1.invoke(w1.j(a10.getAsJsonObject(), cls));
            return null;
        }
        JsonObject a11 = uVar.a();
        if (a11 != null) {
            jsonObject = a11.getAsJsonObject();
        } else {
            jsonObject = null;
        }
        JsonArray n10 = w1.n(jsonObject, "Items");
        if (n10.size() > 0) {
            jsonObject2 = ((JsonElement) z.g0(n10)).getAsJsonObject();
        } else {
            jsonObject2 = null;
        }
        if (jsonObject2 == null || !jsonObject2.has("Error")) {
            return n10;
        }
        if (function1 == null) {
            return null;
        }
        function1.invoke(w1.j(jsonObject2, cls));
        return null;
    }

    public static /* synthetic */ void j(c cVar, String str, Function1 function1, Function1 function12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function12 = null;
        }
        cVar.i(str, function1, function12);
    }

    public final void f(@NotNull String str, Boolean bool, String str2, String str3, String str4, Integer num, String str5, Boolean bool2, String str6, String str7, @NotNull Function1<? super List<ne.b>, Unit> function1, Function1<? super ne.c, Unit> function12) {
        f28179a.b().a(str, bool, str2, str3, str4, num, str5, bool2, str6, str7).enqueue(new b(this, function12, function1));
    }

    public final void i(@NotNull String str, @NotNull Function1<? super ne.d, Unit> function1, Function1<? super ne.c, Unit> function12) {
        f28179a.b().b(str).enqueue(new C0428c(this, function12, function1));
    }
}
