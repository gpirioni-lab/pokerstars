package com.urbanairship.experiment;

import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/experiment/TimeCriteria;", "Lcom/urbanairship/json/JsonSerializable;", "", "date", "", "meets", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "a", "Ljava/lang/Long;", "start", "b", "end", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class TimeCriteria implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Long f37290a;

    /* renamed from: b  reason: collision with root package name */
    private final Long f37291b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/urbanairship/experiment/TimeCriteria$Companion;", "", "()V", "KEY_END", "", "KEY_START", "fromJson", "Lcom/urbanairship/experiment/TimeCriteria;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TimeCriteria fromJson(JsonMap jsonMap) {
            Long l10;
            JsonMap jsonMap2 = jsonMap;
            Class<Integer> cls = Integer.class;
            Class<String> cls2 = String.class;
            Class<Long> cls3 = Long.class;
            Long l11 = null;
            if (jsonMap2 == null) {
                return null;
            }
            JsonValue jsonValue = jsonMap2.get("start_timestamp");
            if (jsonValue != null) {
                d b10 = n0.b(cls3);
                if (Intrinsics.a(b10, n0.b(cls2))) {
                    l11 = (Long) jsonValue.optString();
                } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                    l11 = (Long) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                    l11 = Long.valueOf(jsonValue.getLong(0));
                } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                    l11 = (Long) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.a(b10, n0.b(cls))) {
                    l11 = (Long) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                    l11 = (Long) jsonValue.optList();
                } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                    l11 = (Long) jsonValue.optMap();
                } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                    l11 = (Long) jsonValue.toJsonValue();
                } else {
                    throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + "start_timestamp" + '\'');
                }
            }
            JsonValue jsonValue2 = jsonMap2.get("end_timestamp");
            if (jsonValue2 == null) {
                l10 = null;
            } else {
                d b11 = n0.b(cls3);
                if (Intrinsics.a(b11, n0.b(cls2))) {
                    l10 = (Long) jsonValue2.optString();
                } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                    l10 = (Long) Boolean.valueOf(jsonValue2.getBoolean(false));
                } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                    l10 = Long.valueOf(jsonValue2.getLong(0));
                } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                    l10 = (Long) Double.valueOf(jsonValue2.getDouble(0.0d));
                } else if (Intrinsics.a(b11, n0.b(cls))) {
                    l10 = (Long) Integer.valueOf(jsonValue2.getInt(0));
                } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                    l10 = (Long) jsonValue2.optList();
                } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                    l10 = (Long) jsonValue2.optMap();
                } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                    l10 = (Long) jsonValue2.toJsonValue();
                } else {
                    throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + "end_timestamp" + '\'');
                }
            }
            return new TimeCriteria(l11, l10);
        }
    }

    public TimeCriteria(Long l10, Long l11) {
        this.f37290a = l10;
        this.f37291b = l11;
    }

    public final boolean meets(long j10) {
        boolean z10;
        boolean z11;
        Long l10 = this.f37290a;
        if (l10 == null || l10.longValue() < j10) {
            z10 = true;
        } else {
            z10 = false;
        }
        Long l11 = this.f37291b;
        if (l11 == null || l11.longValue() >= j10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("start_timestamp", this.f37290a), y.a("end_timestamp", this.f37291b)).toJsonValue();
    }
}
