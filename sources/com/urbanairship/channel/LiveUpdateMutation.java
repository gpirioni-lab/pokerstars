package com.urbanairship.channel;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001aB\u0011\b\u0004\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0013\u0001\u0002\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/channel/LiveUpdateMutation;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "", "other", "", "equals", "", "hashCode", "", "a", "Ljava/lang/String;", "action", "b", "()Ljava/lang/String;", "name", "", "c", "()J", "startTime", "actionTime", "<init>", "(Ljava/lang/String;)V", "Companion", "Remove", "Set", "Lcom/urbanairship/channel/LiveUpdateMutation$Remove;", "Lcom/urbanairship/channel/LiveUpdateMutation$Set;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class LiveUpdateMutation implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36919a;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/urbanairship/channel/LiveUpdateMutation$Companion;", "", "()V", "ACTION_REMOVE", "", "ACTION_SET", "KEY_ACTION", "KEY_ACTION_TS", "KEY_NAME", "KEY_START_TS", "fromJson", "Lcom/urbanairship/channel/LiveUpdateMutation;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LiveUpdateMutation fromJson(@NotNull JsonMap jsonMap) throws JsonException {
            String str;
            String str2;
            Long l10;
            Long l11;
            JsonMap jsonMap2 = jsonMap;
            Class<Long> cls = Long.class;
            Class<Integer> cls2 = Integer.class;
            Class<String> cls3 = String.class;
            JsonValue jsonValue = jsonMap2.get("action");
            if (jsonValue != null) {
                d b10 = n0.b(cls3);
                if (Intrinsics.a(b10, n0.b(cls3))) {
                    str = jsonValue.optString();
                    if (str == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                    str = (String) Boolean.valueOf(jsonValue.getBoolean(false));
                } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                    str = (String) Long.valueOf(jsonValue.getLong(0));
                } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                    str = (String) Double.valueOf(jsonValue.getDouble(0.0d));
                } else if (Intrinsics.a(b10, n0.b(cls2))) {
                    str = (String) Integer.valueOf(jsonValue.getInt(0));
                } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                    JsonList optList = jsonValue.optList();
                    if (optList != null) {
                        str = (String) optList;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                    JsonMap optMap = jsonValue.optMap();
                    if (optMap != null) {
                        str = (String) optMap;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                    JsonValue jsonValue2 = jsonValue.toJsonValue();
                    if (jsonValue2 != null) {
                        str = (String) jsonValue2;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + "action" + '\'');
                }
                JsonValue jsonValue3 = jsonMap2.get(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (jsonValue3 != null) {
                    d b11 = n0.b(cls3);
                    if (Intrinsics.a(b11, n0.b(cls3))) {
                        str2 = jsonValue3.optString();
                        if (str2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                        str2 = (String) Boolean.valueOf(jsonValue3.getBoolean(false));
                    } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                        str2 = (String) Long.valueOf(jsonValue3.getLong(0));
                    } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                        str2 = (String) Double.valueOf(jsonValue3.getDouble(0.0d));
                    } else if (Intrinsics.a(b11, n0.b(cls2))) {
                        str2 = (String) Integer.valueOf(jsonValue3.getInt(0));
                    } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                        JsonList optList2 = jsonValue3.optList();
                        if (optList2 != null) {
                            str2 = (String) optList2;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                        JsonMap optMap2 = jsonValue3.optMap();
                        if (optMap2 != null) {
                            str2 = (String) optMap2;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                        JsonValue jsonValue4 = jsonValue3.toJsonValue();
                        if (jsonValue4 != null) {
                            str2 = (String) jsonValue4;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else {
                        throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + AppMeasurementSdk.ConditionalUserProperty.NAME + '\'');
                    }
                    String str3 = str2;
                    JsonValue jsonValue5 = jsonMap2.get("start_ts_ms");
                    if (jsonValue5 != null) {
                        d b12 = n0.b(cls);
                        if (Intrinsics.a(b12, n0.b(cls3))) {
                            String optString = jsonValue5.optString();
                            if (optString != null) {
                                l10 = (Long) optString;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        } else if (Intrinsics.a(b12, n0.b(Boolean.TYPE))) {
                            l10 = (Long) Boolean.valueOf(jsonValue5.getBoolean(false));
                        } else if (Intrinsics.a(b12, n0.b(Long.TYPE))) {
                            l10 = Long.valueOf(jsonValue5.getLong(0));
                        } else if (Intrinsics.a(b12, n0.b(Double.TYPE))) {
                            l10 = (Long) Double.valueOf(jsonValue5.getDouble(0.0d));
                        } else if (Intrinsics.a(b12, n0.b(cls2))) {
                            l10 = (Long) Integer.valueOf(jsonValue5.getInt(0));
                        } else if (Intrinsics.a(b12, n0.b(JsonList.class))) {
                            JsonList optList3 = jsonValue5.optList();
                            if (optList3 != null) {
                                l10 = (Long) optList3;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        } else if (Intrinsics.a(b12, n0.b(JsonMap.class))) {
                            JsonMap optMap3 = jsonValue5.optMap();
                            if (optMap3 != null) {
                                l10 = (Long) optMap3;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        } else if (Intrinsics.a(b12, n0.b(JsonValue.class))) {
                            JsonValue jsonValue6 = jsonValue5.toJsonValue();
                            if (jsonValue6 != null) {
                                l10 = (Long) jsonValue6;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                        } else {
                            throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + "start_ts_ms" + '\'');
                        }
                        long longValue = l10.longValue();
                        JsonValue jsonValue7 = jsonMap2.get("action_ts_ms");
                        if (jsonValue7 != null) {
                            d b13 = n0.b(cls);
                            if (Intrinsics.a(b13, n0.b(cls3))) {
                                String optString2 = jsonValue7.optString();
                                if (optString2 != null) {
                                    l11 = (Long) optString2;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                            } else if (Intrinsics.a(b13, n0.b(Boolean.TYPE))) {
                                l11 = (Long) Boolean.valueOf(jsonValue7.getBoolean(false));
                            } else if (Intrinsics.a(b13, n0.b(Long.TYPE))) {
                                l11 = Long.valueOf(jsonValue7.getLong(0));
                            } else if (Intrinsics.a(b13, n0.b(Double.TYPE))) {
                                l11 = (Long) Double.valueOf(jsonValue7.getDouble(0.0d));
                            } else if (Intrinsics.a(b13, n0.b(cls2))) {
                                l11 = (Long) Integer.valueOf(jsonValue7.getInt(0));
                            } else if (Intrinsics.a(b13, n0.b(JsonList.class))) {
                                JsonList optList4 = jsonValue7.optList();
                                if (optList4 != null) {
                                    l11 = (Long) optList4;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                            } else if (Intrinsics.a(b13, n0.b(JsonMap.class))) {
                                JsonMap optMap4 = jsonValue7.optMap();
                                if (optMap4 != null) {
                                    l11 = (Long) optMap4;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                            } else if (Intrinsics.a(b13, n0.b(JsonValue.class))) {
                                JsonValue jsonValue8 = jsonValue7.toJsonValue();
                                if (jsonValue8 != null) {
                                    l11 = (Long) jsonValue8;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                            } else {
                                throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + "action_ts_ms" + '\'');
                            }
                            long longValue2 = l11.longValue();
                            if (Intrinsics.a(str, AttributeMutation.ATTRIBUTE_ACTION_SET)) {
                                return new Set(str3, longValue, longValue2);
                            }
                            if (Intrinsics.a(str, "remove")) {
                                return new Remove(str3, longValue, longValue2);
                            }
                            throw new JsonException("Failed to parse LiveUpdateMutation json: " + jsonMap2);
                        }
                        throw new JsonException("Missing required field: '" + "action_ts_ms" + '\'');
                    }
                    throw new JsonException("Missing required field: '" + "start_ts_ms" + '\'');
                }
                throw new JsonException("Missing required field: '" + AppMeasurementSdk.ConditionalUserProperty.NAME + '\'');
            }
            throw new JsonException("Missing required field: '" + "action" + '\'');
        }
    }

    private LiveUpdateMutation(String str) {
        this.f36919a = str;
    }

    public /* synthetic */ LiveUpdateMutation(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* access modifiers changed from: protected */
    public abstract long a();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String b();

    /* access modifiers changed from: protected */
    public abstract long c();

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        LiveUpdateMutation liveUpdateMutation = (LiveUpdateMutation) obj;
        if (Intrinsics.a(this.f36919a, liveUpdateMutation.f36919a) && Intrinsics.a(b(), liveUpdateMutation.b()) && c() == liveUpdateMutation.c() && a() == liveUpdateMutation.a()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f36919a.hashCode() * 31) + b().hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(c())) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(a());
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonExtensionsKt.jsonMapOf(y.a("action", this.f36919a), y.a(AppMeasurementSdk.ConditionalUserProperty.NAME, b()), y.a("start_ts_ms", Long.valueOf(c())), y.a("action_ts_ms", Long.valueOf(a()))).toJsonValue();
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0014X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0014X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00078\u0014X\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/channel/LiveUpdateMutation$Remove;", "Lcom/urbanairship/channel/LiveUpdateMutation;", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "", "c", "J", "()J", "startTime", "d", "a", "actionTime", "<init>", "(Ljava/lang/String;JJ)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Remove extends LiveUpdateMutation {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f36920b;

        /* renamed from: c  reason: collision with root package name */
        private final long f36921c;

        /* renamed from: d  reason: collision with root package name */
        private final long f36922d;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Remove(String str, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10, (i10 & 4) != 0 ? Clock.DEFAULT_CLOCK.currentTimeMillis() : j11);
        }

        /* access modifiers changed from: protected */
        public long a() {
            return this.f36922d;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public String b() {
            return this.f36920b;
        }

        /* access modifiers changed from: protected */
        public long c() {
            return this.f36921c;
        }

        public Remove(@NotNull String str, long j10, long j11) {
            super("remove", (DefaultConstructorMarker) null);
            this.f36920b = str;
            this.f36921c = j10;
            this.f36922d = j11;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0014X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0014X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00078\u0014X\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/channel/LiveUpdateMutation$Set;", "Lcom/urbanairship/channel/LiveUpdateMutation;", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "", "c", "J", "()J", "startTime", "d", "a", "actionTime", "<init>", "(Ljava/lang/String;JJ)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Set extends LiveUpdateMutation {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f36923b;

        /* renamed from: c  reason: collision with root package name */
        private final long f36924c;

        /* renamed from: d  reason: collision with root package name */
        private final long f36925d;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Set(String str, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10, (i10 & 4) != 0 ? Clock.DEFAULT_CLOCK.currentTimeMillis() : j11);
        }

        /* access modifiers changed from: protected */
        public long a() {
            return this.f36925d;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public String b() {
            return this.f36923b;
        }

        /* access modifiers changed from: protected */
        public long c() {
            return this.f36924c;
        }

        public Set(@NotNull String str, long j10, long j11) {
            super(AttributeMutation.ATTRIBUTE_ACTION_SET, (DefaultConstructorMarker) null);
            this.f36923b = str;
            this.f36924c = j10;
            this.f36925d = j11;
        }
    }
}
