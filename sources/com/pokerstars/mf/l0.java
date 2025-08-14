package com.pokerstars.mf;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class l0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l0 f31316a = new l0();

    private l0() {
    }

    private final JsonArray c(List<String> list) {
        JsonArray jsonArray = new JsonArray();
        for (String add : list) {
            jsonArray.add(add);
        }
        return jsonArray;
    }

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        JsonArray jsonArray;
        String str4;
        String str5 = str;
        String str6 = str2;
        if (Intrinsics.a(str5, StyleConstants.SpecialSymbols.WILD_CARD)) {
            return str5;
        }
        Iterator<JsonElement> it = c(s.O0(str, new String[]{"|"}, false, 0, 6, (Object) null)).iterator();
        String str7 = "";
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (r.R(next.getAsString(), "_", false, 2, (Object) null)) {
                jsonArray = c(s.O0(r.N(next.toString(), "_", "", false, 4, (Object) null), new String[]{"_"}, false, 0, 6, (Object) null));
            } else {
                jsonArray = c(s.O0(next.toString(), new String[]{"_"}, false, 0, 6, (Object) null));
            }
            if (jsonArray.size() > 1) {
                str7 = jsonArray.get(0).getAsString();
                str4 = jsonArray.get(1).getAsString();
            } else {
                str4 = jsonArray.get(0).getAsString();
            }
            if (!Intrinsics.a(str6, r.L(str7, "\"", "", false, 4, (Object) null)) || !Intrinsics.a(r.L(str4, "\"", "", false, 4, (Object) null), StyleConstants.SpecialSymbols.WILD_CARD)) {
                if (Intrinsics.a(str6, r.L(str7, "\"", "", false, 4, (Object) null))) {
                    if (Intrinsics.a(str3, r.L(str4, "\"", "", false, 4, (Object) null))) {
                    }
                } else {
                    String str8 = str3;
                }
            }
            return str5;
        }
        return "";
    }

    @NotNull
    public final JsonObject b(@NotNull JsonObject jsonObject, @NotNull JsonObject jsonObject2) {
        boolean z10;
        String asString = jsonObject2.get("gType").getAsString();
        String asString2 = jsonObject2.get("vType").getAsString();
        String str = "";
        if (asString != null && asString2 != null) {
            if (!jsonObject.has(asString + "_" + asString2)) {
                for (String a10 : jsonObject.keySet()) {
                    str = a(a10, asString, asString2);
                    if (str.length() > 0) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        break;
                    }
                }
            } else {
                return w1.u(jsonObject, asString + "_" + asString2);
            }
        }
        return w1.u(jsonObject, str);
    }
}
