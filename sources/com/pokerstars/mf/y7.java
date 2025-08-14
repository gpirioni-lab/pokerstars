package com.pokerstars.mf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import le.q0;
import sd.a;
import we.j;
import we.p1;
import zf.p;

public final class y7 {

    /* renamed from: d  reason: collision with root package name */
    private static final y7 f31849d = new y7();

    /* renamed from: a  reason: collision with root package name */
    private q0 f31850a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, JsonElement> f31851b;

    /* renamed from: c  reason: collision with root package name */
    private List<s9> f31852c = new ArrayList();

    private y7() {
    }

    @NonNull
    public static y7 e() {
        return f31849d;
    }

    @NonNull
    public static JsonObject f(@Nullable String str) {
        return w1.L(e().h(str));
    }

    @NonNull
    public static JsonObject g(@Nullable String str, @Nullable String str2) {
        JsonObject L = w1.L(e().h(str));
        if (p1.u(str2)) {
            return w1.L(L.get(str2));
        }
        return L;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String j(boolean z10) {
        return "setDarkModeEnabled: " + z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String k(String str) {
        return "Dark Mode toggled to " + str;
    }

    @NonNull
    private JsonElement m(String str) {
        JsonElement jsonElement;
        JsonObject a10;
        q0 q0Var = this.f31850a;
        if (q0Var == null || (a10 = q0Var.a()) == null) {
            jsonElement = null;
        } else {
            jsonElement = a10.get(str);
            if (jsonElement != null) {
                if (jsonElement.isJsonObject()) {
                    jsonElement = p(jsonElement.getAsJsonObject());
                }
                this.f31851b.put(str, jsonElement);
            }
        }
        if (jsonElement == null) {
            return new JsonObject();
        }
        return jsonElement;
    }

    @Nullable
    private JsonObject o(@NonNull JsonObject jsonObject) {
        JsonObject jsonObject2;
        if (!j.e(jsonObject) || !jsonObject.has("base")) {
            return jsonObject;
        }
        String N = w1.N(jsonObject.get("base"));
        JsonObject a10 = this.f31850a.a();
        JsonObject jsonObject3 = new JsonObject();
        if (a10 != null) {
            JsonElement jsonElement = a10.get(N);
            if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject4 = (JsonObject) jsonElement;
                if (j.d(N, jsonObject4)) {
                    jsonObject2 = w1.f(jsonObject4);
                } else {
                    jsonObject2 = null;
                }
                if (j.e(jsonObject2)) {
                    for (Map.Entry next : jsonObject.entrySet()) {
                        String str = (String) next.getKey();
                        if (!str.equals("base")) {
                            jsonObject2.add(str, (JsonElement) next.getValue());
                        }
                    }
                    if (jsonObject2.has("base")) {
                        return p(jsonObject2);
                    }
                }
                return jsonObject2;
            }
            MfAppHealthClient.r(new x7(N));
        }
        return jsonObject3;
    }

    @NonNull
    private JsonObject p(@NonNull JsonObject jsonObject) {
        int hashCode;
        JsonObject o10 = o(jsonObject);
        if (!j.e(o10)) {
            return new JsonObject();
        }
        do {
            hashCode = o10.hashCode();
            for (Map.Entry next : o10.entrySet()) {
                JsonElement jsonElement = (JsonElement) next.getValue();
                if (jsonElement.isJsonPrimitive()) {
                    String O = w1.O(jsonElement, "");
                    String[] split = O.split(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                    if (1 < split.length) {
                        for (int i10 = 0; i10 < split.length; i10++) {
                            if (split[i10].contains(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
                                String substring = split[i10].substring(split[i10].indexOf(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX));
                                JsonElement m10 = m(substring);
                                if (!m10.equals(jsonElement)) {
                                    split[i10] = split[i10].replace(substring, p1.B(m10));
                                }
                            }
                        }
                        o10.add((String) next.getKey(), new JsonPrimitive(TextUtils.join(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, split)));
                    } else if (O.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
                        JsonElement m11 = m(O);
                        if (!m11.equals(jsonElement)) {
                            o10.add((String) next.getKey(), m11);
                        }
                    }
                } else if (jsonElement.isJsonObject()) {
                    o10.add((String) next.getKey(), p(w1.L(jsonElement)));
                }
            }
        } while (hashCode != o10.hashCode());
        return o10;
    }

    public void d(@Nullable s9 s9Var) {
        if (s9Var != null) {
            this.f31852c.add(s9Var);
        }
    }

    @NonNull
    public JsonElement h(@Nullable String str) {
        boolean z10;
        if (this.f31850a == null) {
            return new JsonObject();
        }
        if (!p1.u(str)) {
            return new JsonObject();
        }
        if (!str.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
            str = StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + str;
        }
        if (!this.f31851b.containsKey(str)) {
            this.f31851b.put(str, m(str));
        }
        JsonElement jsonElement = this.f31851b.get(str);
        if (!jsonElement.isJsonObject()) {
            return jsonElement;
        }
        JsonObject jsonObject = new JsonObject();
        JsonObject f10 = w1.f(jsonElement.getAsJsonObject());
        if (f10.has(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY)) {
            jsonObject.add(TtmlNode.TAG_STYLE, f10);
            z10 = true;
        } else {
            jsonObject = f10;
            z10 = false;
        }
        p.k(jsonObject, true, false);
        if (z10) {
            return jsonObject.get(TtmlNode.TAG_STYLE);
        }
        return jsonObject;
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull q0 q0Var) {
        if (j.e(q0Var)) {
            this.f31850a = q0Var;
            this.f31851b = new HashMap();
            p(this.f31850a.a());
        }
    }

    public void n(@Nullable s9 s9Var) {
        if (s9Var != null) {
            this.f31852c.remove(s9Var);
        }
    }

    public void q(boolean z10) {
        String str;
        f4 l10 = f4.l();
        if (!l10.s("mfprefs_dark_mode_enabled") || l10.i("mfprefs_dark_mode_enabled") != z10) {
            l10.z("mfprefs_dark_mode_enabled", z10);
            a3 a3Var = a3.f30956a;
            f fVar = f.STYLE;
            a3Var.d(this, fVar, new v7(z10));
            if (z10) {
                str = "On";
            } else {
                str = "Off";
            }
            a3Var.H(this, fVar, new w7(str));
            a.e("user", "darkmode", str);
            MfAppHealthClient.o().A(b.DarkMode, z10);
            this.f31851b.clear();
            for (s9 c02 : this.f31852c) {
                c02.c0();
            }
        }
    }
}
