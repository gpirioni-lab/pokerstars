package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import we.p1;

abstract class p3 extends j3 {

    /* renamed from: f  reason: collision with root package name */
    boolean f31533f = false;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    final JsonElement f31534g;

    p3(@NonNull String str, @NonNull JsonElement jsonElement) {
        super(str, w1.I(w1.L(jsonElement).get("consolidate"), false), j(jsonElement), k(jsonElement));
        this.f31534g = jsonElement;
    }

    @NonNull
    private static List<String> j(@Nullable JsonElement jsonElement) {
        ArrayList arrayList = new ArrayList();
        for (String str : w1.O(w1.L(jsonElement).get("off_tags"), "").split("\\|")) {
            if (p1.u(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @NonNull
    private static List<String> k(@Nullable JsonElement jsonElement) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = w1.H(w1.L(jsonElement).get("order")).iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (p1.u(w1.N(next))) {
                arrayList.add(w1.N(next));
            }
        }
        return arrayList;
    }
}
