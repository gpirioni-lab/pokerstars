package com.pokerstars.mf;

import androidx.annotation.VisibleForTesting;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sf.e;
import we.p1;
import zf.p;

public final class w1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w1 f31774a = new w1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Gson f31775b = new Gson();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final JsonParser f31776c = new JsonParser();

    public static final class a extends TypeToken<Map<String, ? extends Long>> {
        a() {
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31777l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f31777l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31777l;
            return "The configuration flag: \"" + str + "\" is not specified explicitly";
        }
    }

    public static final class c extends TypeToken<Map<K, ? extends V>> {
        c() {
        }
    }

    private w1() {
    }

    public static final String A(JsonElement jsonElement, @NotNull String... strArr) {
        return N(t(jsonElement, (String[]) Arrays.copyOf(strArr, strArr.length)));
    }

    public static final boolean B(JsonElement jsonElement) {
        return jsonElement != null && jsonElement.isJsonArray();
    }

    public static final boolean C(JsonElement jsonElement) {
        return jsonElement != null && jsonElement.isJsonObject();
    }

    public static final boolean D(JsonElement jsonElement) {
        return jsonElement != null && C(jsonElement) && jsonElement.getAsJsonObject().size() > 0;
    }

    public static final JsonElement E(JsonArray jsonArray) {
        if (jsonArray == null || jsonArray.size() <= 0) {
            return null;
        }
        return jsonArray.get(jsonArray.size() - 1);
    }

    @NotNull
    public static final JsonObject F(@NotNull JsonObject jsonObject, @NotNull JsonObject jsonObject2) {
        JsonObject f10 = f(jsonObject);
        for (Map.Entry next : jsonObject2.entrySet()) {
            f10.add((String) next.getKey(), (JsonElement) next.getValue());
        }
        return f10;
    }

    @NotNull
    public static final JsonObject G(@NotNull String str) {
        JsonElement jsonElement;
        try {
            jsonElement = f31776c.parse(str);
        } catch (Throwable unused) {
            jsonElement = null;
        }
        return L(jsonElement);
    }

    @NotNull
    public static final JsonArray H(JsonElement jsonElement) {
        return (jsonElement == null || !jsonElement.isJsonArray()) ? new JsonArray() : jsonElement.getAsJsonArray();
    }

    public static final boolean I(JsonElement jsonElement, boolean z10) {
        return (jsonElement == null || !jsonElement.isJsonPrimitive()) ? z10 : f31774a.d(jsonElement.getAsJsonPrimitive());
    }

    public static final float J(JsonElement jsonElement, float f10) {
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return f10;
        }
        try {
            return jsonElement.getAsFloat();
        } catch (NumberFormatException unused) {
            return f10;
        }
    }

    public static final int K(JsonElement jsonElement, int i10) {
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return i10;
        }
        try {
            return jsonElement.getAsInt();
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @NotNull
    public static final JsonObject L(JsonElement jsonElement) {
        if (jsonElement != null) {
            if (!C(jsonElement)) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                return jsonElement.getAsJsonObject();
            }
        }
        return new JsonObject();
    }

    public static final long M(JsonElement jsonElement, long j10) {
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return j10;
        }
        try {
            return jsonElement.getAsLong();
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final String N(JsonElement jsonElement) {
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return null;
        }
        return jsonElement.getAsString();
    }

    @NotNull
    public static final String O(JsonElement jsonElement, @NotNull String str) {
        return (jsonElement == null || !jsonElement.isJsonPrimitive()) ? str : jsonElement.getAsString();
    }

    private final String[] P(String str) {
        return str != null ? p1.F(str, ".") : new String[0];
    }

    @NotNull
    public static final JsonArray Q(List<String> list) {
        JsonArray jsonArray = new JsonArray();
        if (list != null) {
            for (String add : list) {
                jsonArray.add(add);
            }
        }
        return jsonArray;
    }

    @NotNull
    public static final String R(Object obj) {
        return f31775b.toJson(obj);
    }

    @NotNull
    public static final JsonElement T(Object obj) {
        return f31775b.toJsonTree(obj);
    }

    public static final boolean U(JsonElement jsonElement, String str) {
        if (str == null) {
            str = "";
        }
        Iterator<JsonElement> it = n(jsonElement, str).iterator();
        Boolean bool = null;
        while (it.hasNext()) {
            bool = Boolean.valueOf(I(it.next(), false));
            if (!bool.booleanValue()) {
                break;
            }
        }
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    @NotNull
    public static final String a(JsonElement jsonElement) {
        Gson gson = f31775b;
        if (jsonElement == null) {
            jsonElement = new JsonObject();
        }
        return gson.toJson(jsonElement);
    }

    @NotNull
    public static final Map<String, Long> b(JsonObject jsonObject) {
        try {
            Map<String, Long> map = (Map) f31775b.fromJson((JsonElement) jsonObject, new a().getType());
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (JsonSyntaxException unused) {
            return new HashMap();
        }
    }

    @NotNull
    public static final ArrayList<String> c(JsonArray jsonArray) {
        int i10;
        if (jsonArray != null) {
            i10 = jsonArray.size();
        } else {
            i10 = 0;
        }
        ArrayList<String> arrayList = new ArrayList<>(i10);
        if (jsonArray != null) {
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                if (next.isJsonPrimitive()) {
                    arrayList.add(next.getAsString());
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public static final JsonArray e(@NotNull JsonArray jsonArray) {
        JsonArray jsonArray2 = new JsonArray();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next != null) {
                if (next.isJsonObject()) {
                    jsonArray2.add((JsonElement) f(next.getAsJsonObject()));
                } else if (next.isJsonArray()) {
                    jsonArray2.add((JsonElement) e(next.getAsJsonArray()));
                } else if (next.isJsonPrimitive()) {
                    jsonArray2.add((JsonElement) next.getAsJsonPrimitive());
                }
            }
        }
        return jsonArray2;
    }

    @NotNull
    public static final JsonObject f(@NotNull JsonObject jsonObject) {
        boolean z10;
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry next : jsonObject.entrySet()) {
            String str = (String) next.getKey();
            JsonElement jsonElement = (JsonElement) next.getValue();
            if (jsonElement != null) {
                if (str != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    if (jsonElement.isJsonObject()) {
                        jsonObject2.add(str, f(jsonElement.getAsJsonObject()));
                    } else if (jsonElement.isJsonArray()) {
                        jsonObject2.add(str, e(jsonElement.getAsJsonArray()));
                    } else if (jsonElement.isJsonPrimitive()) {
                        jsonObject2.add(str, jsonElement.getAsJsonPrimitive());
                    }
                }
            }
        }
        return jsonObject2;
    }

    public static final <T> T g(T t10, @NotNull Class<T> cls) {
        Gson gson = f31775b;
        return gson.fromJson(gson.toJson((Object) t10, (Type) cls), cls);
    }

    public static final boolean h(JsonObject jsonObject, String str) {
        if (str == null) {
            str = "";
        }
        Iterator<JsonElement> it = n(jsonObject, str).iterator();
        while (it.hasNext()) {
            if (I(it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static final JsonElement i(JsonArray jsonArray) {
        if (jsonArray == null || jsonArray.size() <= 0) {
            return null;
        }
        return jsonArray.get(0);
    }

    public static final <T> T j(@NotNull JsonElement jsonElement, @NotNull Class<T> cls) {
        return f31775b.fromJson(jsonElement, cls);
    }

    public static final <T> T k(@NotNull JsonReader jsonReader, @NotNull Type type) {
        T t10;
        try {
            t10 = f31775b.fromJson(jsonReader, type);
        } catch (JsonSyntaxException unused) {
            t10 = null;
        } catch (Throwable th2) {
            try {
                jsonReader.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
        try {
            jsonReader.close();
        } catch (IOException unused3) {
        }
        return t10;
    }

    public static final <T> T l(String str, @NotNull Class<T> cls) {
        return f31775b.fromJson(str, cls);
    }

    public static final <T> T m(String str, @NotNull Type type) {
        return f31775b.fromJson(str, type);
    }

    @NotNull
    public static final JsonArray n(JsonElement jsonElement, String str) {
        String[] P = f31774a.P(str);
        return o(jsonElement, (String[]) Arrays.copyOf(P, P.length));
    }

    @NotNull
    public static final JsonArray o(JsonElement jsonElement, @NotNull String... strArr) {
        return H(t(jsonElement, (String[]) Arrays.copyOf(strArr, strArr.length)));
    }

    public static final boolean p(JsonElement jsonElement, @NotNull String str, boolean z10) {
        String[] P = f31774a.P(str);
        JsonElement t10 = t(jsonElement, (String[]) Arrays.copyOf(P, P.length));
        if (t10 == null) {
            a3 a3Var = a3.f30956a;
            a3.R(a3Var, a3Var, (f) null, (e) null, (f[]) null, new b(str), 7, (Object) null);
        }
        return I(t10, z10);
    }

    public static final float q(JsonElement jsonElement, @NotNull String str, float f10) {
        String[] P = f31774a.P(str);
        return J(t(jsonElement, (String[]) Arrays.copyOf(P, P.length)), f10);
    }

    public static final int r(JsonElement jsonElement, @NotNull String str, int i10) {
        String[] P = f31774a.P(str);
        return K(t(jsonElement, (String[]) Arrays.copyOf(P, P.length)), i10);
    }

    public static final JsonElement s(JsonElement jsonElement, String str) {
        String[] P = f31774a.P(str);
        return t(jsonElement, (String[]) Arrays.copyOf(P, P.length));
    }

    public static final JsonElement t(JsonElement jsonElement, @NotNull String... strArr) {
        boolean z10;
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(!z10) || jsonElement == null || !jsonElement.isJsonObject()) {
            return jsonElement;
        }
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get(strArr[0]);
        if (1 >= strArr.length) {
            return jsonElement2;
        }
        String[] strArr2 = (String[]) l.j(strArr, 1, strArr.length);
        return t(jsonElement2, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    @NotNull
    public static final JsonObject u(JsonElement jsonElement, String str) {
        String[] P = f31774a.P(str);
        return v(jsonElement, (String[]) Arrays.copyOf(P, P.length));
    }

    @NotNull
    public static final JsonObject v(JsonElement jsonElement, @NotNull String... strArr) {
        return L(t(jsonElement, (String[]) Arrays.copyOf(strArr, strArr.length)));
    }

    public static final long w(JsonElement jsonElement, @NotNull String str, long j10) {
        String[] P = f31774a.P(str);
        return M(t(jsonElement, (String[]) Arrays.copyOf(P, P.length)), j10);
    }

    @NotNull
    public static final <K, V> Map<K, V> x(JsonElement jsonElement) {
        Map<K, V> map;
        try {
            map = (Map) f31775b.fromJson(jsonElement, new c().getType());
        } catch (JsonSyntaxException unused) {
            map = null;
        }
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static final String[] y(JsonElement jsonElement, @NotNull String... strArr) {
        try {
            return (String[]) f31775b.fromJson(t(jsonElement, (String[]) Arrays.copyOf(strArr, strArr.length)), String[].class);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public static final String z(JsonElement jsonElement, String str) {
        String[] P = f31774a.P(str);
        return A(jsonElement, (String[]) Arrays.copyOf(P, P.length));
    }

    @NotNull
    public final JsonArray S(@NotNull List<? extends JsonElement> list) {
        JsonArray jsonArray = new JsonArray();
        for (JsonElement add : list) {
            jsonArray.add(add);
        }
        return jsonArray;
    }

    @VisibleForTesting
    public final boolean d(@NotNull JsonPrimitive jsonPrimitive) {
        if (jsonPrimitive.isBoolean()) {
            return jsonPrimitive.getAsBoolean();
        }
        if (jsonPrimitive.isString() && p1.t(s.F0(jsonPrimitive.toString(), "\""))) {
            return jsonPrimitive.getAsBoolean();
        }
        if (jsonPrimitive.isString() && e.h(jsonPrimitive)) {
            return Boolean.parseBoolean(p.f40970e.h(s.F0(jsonPrimitive.toString(), "\""), true));
        } else if (!jsonPrimitive.isNumber() || 0 == jsonPrimitive.getAsLong()) {
            return false;
        } else {
            return true;
        }
    }
}
