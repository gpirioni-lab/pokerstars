package zf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.n;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.o;
import le.q0;
import le.z;
import org.jetbrains.annotations.NotNull;

public final class p extends b {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f40970e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final p f40971f = new p();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static boolean f40972g = true;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final List<o> f40973b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final List<o> f40974c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final List<o> f40975d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void g(JsonObject jsonObject, List<? extends o> list) {
            int hashCode;
            if (b()) {
                b.f40949a.n(jsonObject, list);
                return;
            }
            do {
                hashCode = jsonObject.hashCode();
                b.f40949a.n(jsonObject, list);
            } while (hashCode != jsonObject.hashCode());
        }

        @NotNull
        public final p a() {
            return p.f40971f;
        }

        public final boolean b() {
            return p.f40972g;
        }

        @NotNull
        public final le.a c(@NotNull le.a aVar) {
            int hashCode;
            int hashCode2;
            le.a aVar2 = new le.a(aVar);
            z b10 = aVar2.b();
            q0 e10 = aVar2.e();
            JsonObject a10 = b10.a();
            i(a10);
            if (b()) {
                if (a10 != null) {
                    b.f40949a.n(a10, p.f40970e.a().f40973b);
                }
                JsonObject a11 = e10.a();
                if (a11 != null) {
                    b.f40949a.n(a11, p.f40970e.a().f40973b);
                }
            } else {
                do {
                    hashCode = b10.hashCode();
                    if (a10 != null) {
                        b.f40949a.n(a10, p.f40970e.a().f40973b);
                    }
                } while (hashCode != b10.hashCode());
                do {
                    hashCode2 = e10.hashCode();
                    JsonObject a12 = e10.a();
                    if (a12 != null) {
                        b.f40949a.n(a12, p.f40970e.a().f40973b);
                    }
                } while (hashCode2 != e10.hashCode());
            }
            return aVar2;
        }

        @NotNull
        public final o d(@NotNull o oVar) {
            int hashCode;
            z a10 = oVar.a();
            JsonObject a11 = a10.a();
            do {
                hashCode = a10.hashCode();
                if (a11 != null) {
                    b.f40949a.n(a11, p.f40970e.a().f40973b);
                }
            } while (hashCode != a10.hashCode());
            return oVar;
        }

        public final void e(boolean z10) {
            p.f40972g = z10;
        }

        public final void f(@NotNull JsonObject jsonObject, boolean z10, boolean z11) {
            if (z11 || !b()) {
                g(jsonObject, a().f40973b);
            }
            if (z10) {
                g(jsonObject, a().f40974c);
                g(jsonObject, a().f40975d);
            }
        }

        @NotNull
        public final String h(@NotNull String str, boolean z10) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("d", str);
            f(jsonObject, true, z10);
            String z11 = w1.z(jsonObject, "d");
            if (z11 == null) {
                return "";
            }
            return z11;
        }

        public final void i(JsonObject jsonObject) {
            for (o oVar : a().f40973b) {
                if (oVar instanceof n) {
                    JsonObject u10 = w1.u(jsonObject, oVar.getKey());
                    b.f40949a.n(u10, a().f40973b);
                    ((n) oVar).a(u10);
                }
            }
        }
    }

    private p() {
        ArrayList arrayList = new ArrayList();
        this.f40973b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f40974c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f40975d = arrayList3;
        arrayList.add(new l());
        arrayList.add(new k());
        arrayList.add(new h());
        arrayList.add(new g());
        arrayList.add(new a());
        arrayList.add(new c());
        arrayList.add(new j());
        arrayList2.add(new i());
        arrayList2.add(new d());
        arrayList2.add(new m());
        if (MfRAMService.R1().P4()) {
            arrayList2.add(new n());
        }
        arrayList3.add(new f());
    }

    public static final boolean g() {
        return f40970e.b();
    }

    @NotNull
    public static final le.a h(@NotNull le.a aVar) {
        return f40970e.c(aVar);
    }

    @NotNull
    public static final o i(@NotNull o oVar) {
        return f40970e.d(oVar);
    }

    public static final void j(boolean z10) {
        f40970e.e(z10);
    }

    public static final void k(@NotNull JsonObject jsonObject, boolean z10, boolean z11) {
        f40970e.f(jsonObject, z10, z11);
    }

    public static final void m(JsonObject jsonObject) {
        f40970e.i(jsonObject);
    }

    @NotNull
    public final String l(@NotNull JsonArray jsonArray, boolean z10) {
        JsonArray jsonArray2 = new JsonArray();
        JsonObject jsonObject = new JsonObject();
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            String asString = ((JsonElement) it.next()).getAsString();
            if (s.W(asString, ".", false, 2, (Object) null)) {
                asString = StyleConstants.SpecialSymbols.PLACEHOLDER_START + asString + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
            }
            jsonArray2.add(f40970e.h(asString, z10));
        }
        jsonObject.add("d", jsonArray2);
        return String.valueOf(w1.h(jsonObject, "d"));
    }
}
