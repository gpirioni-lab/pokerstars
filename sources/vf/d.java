package vf;

import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Bdua;
import com.pokerstars.mpsrv.BduaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f40116a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static String f40117b = "";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static List<Long> f40118c;

    static {
        d dVar = new d();
        f40116a = dVar;
        f40118c = dVar.c();
        dVar.e();
    }

    private d() {
    }

    @NotNull
    public static final String a() {
        return f40117b;
    }

    public static final void b(@NotNull Bdua bdua) {
        ArrayList arrayList = new ArrayList();
        Iterator it = bdua.getItems().iterator();
        while (it.hasNext()) {
            BduaItem bduaItem = (BduaItem) it.next();
            if (bduaItem.getType() == 2) {
                arrayList.add(Long.valueOf(bduaItem.getValue()));
            }
        }
        f40118c = arrayList;
        d dVar = f40116a;
        dVar.e();
        dVar.d("67E4978CEC5F460ABF3A02C66DDBA6EC_bdua", f40118c);
        dVar.d(dVar.f(), f40118c);
    }

    private final List<Long> c() {
        String[] F = p1.F(f4.f31157e.a().r(f()), "-");
        ArrayList arrayList = new ArrayList();
        for (String s10 : F) {
            Long s11 = q.s(s10);
            if (s11 != null) {
                arrayList.add(s11);
            }
        }
        return arrayList;
    }

    private final void e() {
        boolean z10;
        long j10;
        boolean z11;
        JsonArray n10 = w1.n(MfLobbyService.n1().q0(), "rules");
        String str = "new";
        if (n10.size() == 0) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("mask", (Number) 1L);
            jsonObject.addProperty("cls", str);
            jsonObject.addProperty("op", "eq");
            n10.add((JsonElement) jsonObject);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("mask", (Number) 2L);
            jsonObject2.addProperty("cls", "cash");
            jsonObject2.addProperty("op", "tst");
            n10.add((JsonElement) jsonObject2);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("mask", (Number) 388L);
            jsonObject3.addProperty("cls", "mtt");
            jsonObject3.addProperty("op", "tst");
            n10.add((JsonElement) jsonObject3);
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("mask", (Number) 130680L);
            jsonObject4.addProperty("cls", "sng");
            jsonObject4.addProperty("op", "tst");
            n10.add((JsonElement) jsonObject4);
        }
        Iterator<JsonElement> it = n10.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JsonElement next = it.next();
            if (next instanceof JsonObject) {
                long w10 = w1.w(next, "mask", 0);
                if (w10 != 0) {
                    JsonObject jsonObject5 = (JsonObject) next;
                    String z12 = w1.z(jsonObject5.get("op"), "eq");
                    boolean a10 = Intrinsics.a("eq", z12);
                    boolean z13 = true;
                    if (a10 || !Intrinsics.a("tst", z12)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (f40118c.isEmpty()) {
                        j10 = 1;
                    } else {
                        j10 = f40118c.get(0).longValue();
                    }
                    long j11 = w10 & j10;
                    if (!a10 || j11 != j10) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (!z10 || (j11 & j10) == 0) {
                        z13 = false;
                    }
                    if (z11 || z13) {
                        str = w1.O(jsonObject5.get("cls"), str);
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        f40117b = str;
    }

    private final String f() {
        MfRAMService R1 = MfRAMService.R1();
        if (!R1.B3()) {
            return "67E4978CEC5F460ABF3A02C66DDBA6EC_bdua";
        }
        String x22 = R1.x2();
        return "67E4978CEC5F460ABF3A02C66DDBA6EC_bdua" + "+" + x22;
    }

    public final void d(@NotNull String str, @NotNull List<Long> list) {
        f4.f31157e.a().C(str, TextUtils.join("-", list));
    }
}
