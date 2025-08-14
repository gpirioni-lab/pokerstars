package com.urbanairship.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a3\u0010\u0006\u001a\u00020\u00072&\u0010\b\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030\t0\u0003\"\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030\t¢\u0006\u0002\u0010\u000b\u001a$\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\b¢\u0006\u0002\u0010\u000f\u001a=\u0010\u0010\u001a\u0004\u0018\u0001H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u0012H\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001a\"\u0010\u0014\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\b¢\u0006\u0002\u0010\u000f\u001a\u001a\u0010\u0015\u001a\u00020\u0001\"\b\b\u0000\u0010\r*\u00020\u0016*\b\u0012\u0004\u0012\u0002H\r0\u0017\u001a\"\u0010\u0018\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u0016*\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u0019\u001aE\u0010\u001a\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0000\u0010\r\"\b\b\u0001\u0010\u001b*\u00020\u0016*\u0002H\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u0002H\r0\u0012H\bø\u0001\u0000¢\u0006\u0002\u0010\u001f\u0002\u0007\n\u0005\b20\u0001¨\u0006 "}, d2 = {"jsonListOf", "Lcom/urbanairship/json/JsonList;", "values", "", "", "([Ljava/lang/Object;)Lcom/urbanairship/json/JsonList;", "jsonMapOf", "Lcom/urbanairship/json/JsonMap;", "fields", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Lcom/urbanairship/json/JsonMap;", "optionalField", "T", "key", "(Lcom/urbanairship/json/JsonMap;Ljava/lang/String;)Ljava/lang/Object;", "optionalFieldConverted", "builder", "Lkotlin/Function1;", "(Lcom/urbanairship/json/JsonMap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "requireField", "toJsonList", "Lcom/urbanairship/json/JsonSerializable;", "", "toJsonMap", "", "tryParse", "R", "logError", "", "parser", "(Lcom/urbanairship/json/JsonSerializable;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "urbanairship-core_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonExtensionsKt {
    @NotNull
    public static final JsonList jsonListOf(@NotNull Object... objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object wrap : objArr) {
            arrayList.add(JsonValue.wrap(wrap));
        }
        return new JsonList(arrayList);
    }

    @NotNull
    public static final JsonMap jsonMapOf(@NotNull Pair<String, ?>... pairArr) {
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        for (Pair<String, ?> pair : pairArr) {
            newBuilder.put(pair.a(), (JsonSerializable) JsonValue.wrap((Object) pair.b()));
        }
        return newBuilder.build();
    }

    public static final /* synthetic */ <T> T optionalField(JsonMap jsonMap, String str) {
        Class<Object> cls = Object.class;
        JsonValue jsonValue = jsonMap.get(str);
        if (jsonValue == null) {
            return null;
        }
        Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        d b10 = n0.b(cls);
        if (Intrinsics.a(b10, n0.b(String.class))) {
            T optString = jsonValue.optString();
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return optString;
        } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
            T valueOf = Boolean.valueOf(jsonValue.getBoolean(false));
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return valueOf;
        } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
            T valueOf2 = Long.valueOf(jsonValue.getLong(0));
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return valueOf2;
        } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
            T valueOf3 = Double.valueOf(jsonValue.getDouble(0.0d));
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return valueOf3;
        } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
            T valueOf4 = Integer.valueOf(jsonValue.getInt(0));
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return valueOf4;
        } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
            T optList = jsonValue.optList();
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return optList;
        } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
            T optMap = jsonValue.optMap();
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return optMap;
        } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
            T jsonValue2 = jsonValue.toJsonValue();
            Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            return jsonValue2;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Invalid type '");
            Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            sb2.append(cls.getSimpleName());
            sb2.append("' for field '");
            sb2.append(str);
            sb2.append('\'');
            throw new JsonException(sb2.toString());
        }
    }

    public static final /* synthetic */ <T> T optionalFieldConverted(JsonMap jsonMap, String str, Function1<? super String, ? extends T> function1) {
        String str2;
        T t10;
        Class<String> cls = String.class;
        JsonValue jsonValue = jsonMap.get(str);
        if (jsonValue == null) {
            str2 = null;
        } else {
            d b10 = n0.b(cls);
            if (Intrinsics.a(b10, n0.b(cls))) {
                str2 = jsonValue.optString();
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                str2 = (String) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                str2 = (String) Long.valueOf(jsonValue.getLong(0));
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                str2 = (String) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
                str2 = (String) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                JsonList optList = jsonValue.optList();
                if (optList != null) {
                    str2 = (String) optList;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                JsonMap optMap = jsonValue.optMap();
                if (optMap != null) {
                    str2 = (String) optMap;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                JsonValue jsonValue2 = jsonValue.toJsonValue();
                if (jsonValue2 != null) {
                    str2 = (String) jsonValue2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + str + '\'');
            }
        }
        if (str2 != null) {
            t10 = function1.invoke(str2);
        } else {
            t10 = null;
        }
        if (t10 == null) {
            Intrinsics.e();
            UALog.e$default((Throwable) null, new JsonExtensionsKt$optionalFieldConverted$1(str), 1, (Object) null);
        }
        return t10;
    }

    public static final /* synthetic */ <T> T requireField(JsonMap jsonMap, String str) {
        Class<Object> cls = Object.class;
        JsonValue jsonValue = jsonMap.get(str);
        if (jsonValue != null) {
            Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
            d b10 = n0.b(cls);
            if (Intrinsics.a(b10, n0.b(String.class))) {
                T optString = jsonValue.optString();
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return optString;
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                T valueOf = Boolean.valueOf(jsonValue.getBoolean(false));
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return valueOf;
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                T valueOf2 = Long.valueOf(jsonValue.getLong(0));
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return valueOf2;
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                T valueOf3 = Double.valueOf(jsonValue.getDouble(0.0d));
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return valueOf3;
            } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
                T valueOf4 = Integer.valueOf(jsonValue.getInt(0));
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return valueOf4;
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                T optList = jsonValue.optList();
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return optList;
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                T optMap = jsonValue.optMap();
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return optMap;
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                T jsonValue2 = jsonValue.toJsonValue();
                Intrinsics.f(1, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                return jsonValue2;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Invalid type '");
                Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
                sb2.append(cls.getSimpleName());
                sb2.append("' for field '");
                sb2.append(str);
                sb2.append('\'');
                throw new JsonException(sb2.toString());
            }
        } else {
            throw new JsonException("Missing required field: '" + str + '\'');
        }
    }

    @NotNull
    public static final <T extends JsonSerializable> JsonList toJsonList(@NotNull List<? extends T> list) {
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((JsonSerializable) it.next()).toJsonValue());
        }
        return new JsonList(arrayList);
    }

    @NotNull
    public static final <T extends JsonSerializable> JsonMap toJsonMap(@NotNull Map<String, ? extends T> map) {
        JsonValue jsonValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            JsonSerializable jsonSerializable = (JsonSerializable) entry.getValue();
            if (jsonSerializable == null || (jsonValue = jsonSerializable.toJsonValue()) == null) {
                jsonValue = JsonValue.NULL;
            }
            linkedHashMap.put(key, jsonValue);
        }
        return new JsonMap(linkedHashMap);
    }

    public static final <T, R extends JsonSerializable> T tryParse(@NotNull R r10, boolean z10, @NotNull Function1<? super R, ? extends T> function1) {
        try {
            return function1.invoke(r10);
        } catch (JsonException e10) {
            if (z10) {
                UALog.e("Failed to parse json", e10);
            }
            return null;
        }
    }

    public static /* synthetic */ Object tryParse$default(JsonSerializable jsonSerializable, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        try {
            return function1.invoke(jsonSerializable);
        } catch (JsonException e10) {
            if (z10) {
                UALog.e("Failed to parse json", e10);
            }
            return null;
        }
    }
}
