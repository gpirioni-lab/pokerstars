package zf;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.p1;

public class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f40949a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(JsonArray jsonArray) {
            if (jsonArray != null) {
                Iterator it = jsonArray.iterator();
                while (it.hasNext()) {
                    String O = w1.O((JsonElement) it.next(), "");
                    String key = new d().getKey();
                    if (s.W(O, StyleConstants.SpecialSymbols.PLACEHOLDER_START + key + ".", false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private final boolean c(String str) {
            int l02 = s.l0(str, StyleConstants.SpecialSymbols.PLACEHOLDER_START, 0, false, 6, (Object) null);
            int l03 = s.l0(str, StyleConstants.SpecialSymbols.PLACEHOLDER_END, 0, false, 6, (Object) null);
            if (l02 < 0 || l02 >= l03) {
                return false;
            }
            return true;
        }

        private final String d(JsonObject jsonObject) {
            JsonArray jsonArray;
            JsonElement jsonElement = jsonObject.get(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY);
            if (jsonElement.isJsonArray()) {
                if (jsonElement instanceof JsonArray) {
                    jsonArray = (JsonArray) jsonElement;
                } else {
                    jsonArray = null;
                }
                if (!b(jsonArray)) {
                    jsonObject.addProperty(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY, Boolean.valueOf(w1.U(jsonElement, (String) null)));
                    jsonElement = jsonObject.get(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY);
                }
            }
            return w1.O(jsonElement, "");
        }

        private final o f(List<? extends o> list, String str) {
            T t10;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((o) t10).getKey(), str)) {
                    break;
                }
            }
            return (o) t10;
        }

        private final void g(JsonObject jsonObject, String str, JsonObject jsonObject2) {
            boolean z10;
            String d10 = d(jsonObject);
            if (d10.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                a aVar = b.f40949a;
                if (!aVar.c(d10)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(str, jsonObject.get(aVar.h(jsonObject, d10)));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
                    }
                }
            }
        }

        public static /* synthetic */ String j(a aVar, String str, String str2, String str3, boolean z10, String str4, int i10, Object obj) {
            boolean z11 = (i10 & 8) != 0 ? false : z10;
            if ((i10 & 16) != 0) {
                str4 = "|";
            }
            return aVar.i(str, str2, str3, z11, str4);
        }

        private final String l(String str, List<? extends o> list) {
            String str2;
            String[] F = p1.F(str, ".?");
            if (F.length < 2) {
                return str;
            }
            String[] F2 = p1.F(F[1], "=");
            if (F2.length < 4) {
                return str;
            }
            if (p1.t(m(F2[0], F2[1], list))) {
                String str3 = F2[0];
                String str4 = F2[1];
                boolean parseBoolean = Boolean.parseBoolean(k(str3 + "." + str4, list));
                String str5 = F[0];
                if (parseBoolean) {
                    str2 = F2[2];
                } else {
                    str2 = F2[3];
                }
                return k(str5 + "." + str2, list);
            }
            return StyleConstants.SpecialSymbols.PLACEHOLDER_START + str + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }

        private final String m(String str, String str2, List<? extends o> list) {
            String str3;
            String str4 = StyleConstants.SpecialSymbols.PLACEHOLDER_START + str + "." + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
            o f10 = f(list, str);
            if (f10 == null) {
                return str4;
            }
            boolean W = s.W(str2, "!", false, 2, (Object) null);
            if (!W || (f10 instanceof h)) {
                str3 = str2;
            } else {
                str3 = r.L(str2, "!", "", false, 4, (Object) null);
            }
            String transform = f10.transform(str3);
            if (W && p1.t(transform)) {
                transform = String.valueOf(!Boolean.parseBoolean(transform));
            }
            if (Intrinsics.a(transform, str2)) {
                return str4;
            }
            return transform;
        }

        private final void o(JsonArray jsonArray, List<? extends o> list) {
            int size = jsonArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                JsonElement jsonElement = jsonArray.get(i10);
                if (jsonElement.isJsonObject()) {
                    p(jsonElement.getAsJsonObject(), list);
                } else if (jsonElement.isJsonArray()) {
                    o(jsonElement.getAsJsonArray(), list);
                } else if (jsonElement.isJsonPrimitive()) {
                    jsonArray.set(i10, r(jsonElement.getAsJsonPrimitive(), list));
                }
            }
        }

        private final void p(JsonObject jsonObject, List<? extends o> list) {
            for (Map.Entry next : jsonObject.entrySet()) {
                String str = (String) next.getKey();
                JsonElement jsonElement = (JsonElement) next.getValue();
                if (jsonElement.isJsonObject()) {
                    p(jsonElement.getAsJsonObject(), list);
                } else if (jsonElement.isJsonArray()) {
                    o(jsonElement.getAsJsonArray(), list);
                } else if (jsonElement.isJsonPrimitive()) {
                    jsonObject.add(str, r(jsonElement.getAsJsonPrimitive(), list));
                }
            }
        }

        @NotNull
        public final String a(@NotNull String str) {
            if (!s.W(str, ".", false, 2, (Object) null) || Intrinsics.a(str, mpsrvConstants.PYRC2LTrue) || Intrinsics.a(str, mpsrvConstants.PYRC2LFalse)) {
                return str;
            }
            if (!r.R(str, StyleConstants.SpecialSymbols.PLACEHOLDER_START, false, 2, (Object) null)) {
                str = StyleConstants.SpecialSymbols.PLACEHOLDER_START + str + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
            }
            return p.f40970e.h(str, true);
        }

        public final List<String> e(@NotNull String str, @NotNull String str2, boolean z10, @NotNull String str3) {
            String str4 = str + ":";
            if (!r.R(str2, str4, false, 2, (Object) null)) {
                return null;
            }
            String substring = str2.substring(str4.length());
            if (z10) {
                substring = substring.toLowerCase(Locale.ROOT);
            }
            return s.O0(substring, new String[]{str3}, false, 0, 6, (Object) null);
        }

        @NotNull
        @VisibleForTesting
        public final String h(@NotNull JsonObject jsonObject, @NotNull String str) {
            if (!Boolean.parseBoolean(str) && jsonObject.has(SessionDescription.SUPPORTED_SDP_VERSION)) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
            if (Boolean.parseBoolean(str) && jsonObject.has(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            if (jsonObject.has(str)) {
                return str;
            }
            return StyleConstants.SpecialSymbols.WILD_CARD;
        }

        @NotNull
        public final String i(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10, @NotNull String str4) {
            List<String> e10 = e(str2, str3, z10, str4);
            if (e10 != null) {
                return String.valueOf(e10.contains(str));
            }
            return str;
        }

        @NotNull
        @VisibleForTesting
        public final String k(@NotNull String str, @NotNull List<? extends o> list) {
            int l02 = s.l0(str, ".", 0, false, 6, (Object) null);
            if (l02 >= 0) {
                return m(str.substring(0, l02), str.substring(l02 + 1), list);
            }
            return str;
        }

        public final void n(@NotNull JsonObject jsonObject, @NotNull List<? extends o> list) {
            if (j.e(jsonObject)) {
                p(jsonObject, list);
                q(jsonObject);
            }
        }

        @VisibleForTesting
        public final void q(@NotNull JsonObject jsonObject) {
            try {
                for (Map.Entry next : jsonObject.entrySet()) {
                    String str = (String) next.getKey();
                    JsonElement jsonElement = (JsonElement) next.getValue();
                    if (jsonElement.isJsonArray()) {
                        Iterator<JsonElement> it = w1.H(jsonElement).iterator();
                        while (it.hasNext()) {
                            q(w1.L(it.next()));
                        }
                    } else if (jsonElement.isJsonObject()) {
                        JsonObject L = w1.L(jsonElement);
                        a aVar = b.f40949a;
                        aVar.q(L);
                        if (L.has(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY)) {
                            aVar.g(L, str, jsonObject);
                        }
                    }
                }
            } catch (ClassCastException e10) {
                d1.g(e10, jsonObject.toString());
            }
        }

        @NotNull
        @VisibleForTesting
        public final JsonPrimitive r(@NotNull JsonPrimitive jsonPrimitive, @NotNull List<? extends o> list) {
            boolean z10;
            String str;
            if (!jsonPrimitive.isString()) {
                return jsonPrimitive;
            }
            String O = w1.O(jsonPrimitive, "");
            String str2 = O;
            int l02 = s.l0(str2, StyleConstants.SpecialSymbols.PLACEHOLDER_START, 0, false, 6, (Object) null);
            int l03 = s.l0(str2, StyleConstants.SpecialSymbols.PLACEHOLDER_END, l02, false, 4, (Object) null);
            String str3 = O;
            while (true) {
                if (l02 < 0 || l02 >= l03) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    return new JsonPrimitive(str3);
                }
                String substring = str3.substring(l02, l03 + 1);
                String substring2 = substring.substring(1, substring.length() - 1);
                if (s.W(substring2, "?", false, 2, (Object) null)) {
                    str = l(substring2, list);
                } else {
                    str = k(substring2, list);
                }
                String str4 = str;
                if (!Intrinsics.a(substring2, str4)) {
                    if (str4 != null) {
                        str3 = r.L(str3, substring, str4, false, 4, (Object) null);
                    } else {
                        d1.f(new Throwable("MfBaseTransformerService.transformJsonPrimitive: Unexpected NULL value: value = " + str3 + ", firstTransformer = " + substring + ", transformationResult = " + str4));
                    }
                }
                String str5 = str3;
                l02 = s.l0(str5, StyleConstants.SpecialSymbols.PLACEHOLDER_START, l02 + 1, false, 4, (Object) null);
                l03 = s.l0(str5, StyleConstants.SpecialSymbols.PLACEHOLDER_END, l02, false, 4, (Object) null);
            }
        }
    }
}
