package com.urbanairship.experiment;

import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/urbanairship/experiment/EvaluationOptions;", "", "", "component1", "()Ljava/lang/Boolean;", "component2", "", "component3", "()Ljava/lang/Integer;", "disallowStaleValue", "disallowStaleContact", "ttl", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/urbanairship/experiment/EvaluationOptions;", "", "toString", "hashCode", "other", "equals", "a", "Ljava/lang/Boolean;", "getDisallowStaleValue", "b", "getDisallowStaleContact", "c", "Ljava/lang/Integer;", "getTtl", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class EvaluationOptions {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f37234a;

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f37235b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f37236c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/urbanairship/experiment/EvaluationOptions$Companion;", "", "()V", "KEY_DISALLOW_STALE_CONTACT", "", "KEY_DISALLOW_STALE_VALUE", "KEY_TTL", "fromJson", "Lcom/urbanairship/experiment/EvaluationOptions;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f37237l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f37237l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse EvaluationOptions from json " + this.f37237l;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EvaluationOptions fromJson$urbanairship_core_release(@NotNull JsonMap jsonMap) {
            Boolean bool;
            Boolean bool2;
            Integer num;
            JsonMap jsonMap2 = jsonMap;
            Class<String> cls = String.class;
            Class<Boolean> cls2 = Boolean.class;
            Class<Integer> cls3 = Integer.class;
            try {
                JsonValue jsonValue = jsonMap2.get("disallow_stale_value");
                if (jsonValue == null) {
                    bool = null;
                } else {
                    d b10 = n0.b(cls2);
                    if (Intrinsics.a(b10, n0.b(cls))) {
                        bool = (Boolean) jsonValue.optString();
                    } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                        bool = Boolean.valueOf(jsonValue.getBoolean(false));
                    } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                        bool = (Boolean) Long.valueOf(jsonValue.getLong(0));
                    } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                        bool = (Boolean) Double.valueOf(jsonValue.getDouble(0.0d));
                    } else if (Intrinsics.a(b10, n0.b(cls3))) {
                        bool = (Boolean) Integer.valueOf(jsonValue.getInt(0));
                    } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                        bool = (Boolean) jsonValue.optList();
                    } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                        bool = (Boolean) jsonValue.optMap();
                    } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                        bool = (Boolean) jsonValue.toJsonValue();
                    } else {
                        throw new JsonException("Invalid type '" + cls2.getSimpleName() + "' for field '" + "disallow_stale_value" + '\'');
                    }
                }
                JsonValue jsonValue2 = jsonMap2.get("disallow_stale_contact");
                if (jsonValue2 == null) {
                    bool2 = null;
                } else {
                    d b11 = n0.b(cls2);
                    if (Intrinsics.a(b11, n0.b(cls))) {
                        bool2 = (Boolean) jsonValue2.optString();
                    } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                        bool2 = Boolean.valueOf(jsonValue2.getBoolean(false));
                    } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                        bool2 = (Boolean) Long.valueOf(jsonValue2.getLong(0));
                    } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                        bool2 = (Boolean) Double.valueOf(jsonValue2.getDouble(0.0d));
                    } else if (Intrinsics.a(b11, n0.b(cls3))) {
                        bool2 = (Boolean) Integer.valueOf(jsonValue2.getInt(0));
                    } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                        bool2 = (Boolean) jsonValue2.optList();
                    } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                        bool2 = (Boolean) jsonValue2.optMap();
                    } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                        bool2 = (Boolean) jsonValue2.toJsonValue();
                    } else {
                        throw new JsonException("Invalid type '" + cls2.getSimpleName() + "' for field '" + "disallow_stale_contact" + '\'');
                    }
                }
                JsonValue jsonValue3 = jsonMap2.get("ttl");
                if (jsonValue3 == null) {
                    num = null;
                } else {
                    d b12 = n0.b(cls3);
                    if (Intrinsics.a(b12, n0.b(cls))) {
                        num = (Integer) jsonValue3.optString();
                    } else if (Intrinsics.a(b12, n0.b(Boolean.TYPE))) {
                        num = (Integer) Boolean.valueOf(jsonValue3.getBoolean(false));
                    } else if (Intrinsics.a(b12, n0.b(Long.TYPE))) {
                        num = (Integer) Long.valueOf(jsonValue3.getLong(0));
                    } else if (Intrinsics.a(b12, n0.b(Double.TYPE))) {
                        num = (Integer) Double.valueOf(jsonValue3.getDouble(0.0d));
                    } else if (Intrinsics.a(b12, n0.b(cls3))) {
                        num = Integer.valueOf(jsonValue3.getInt(0));
                    } else if (Intrinsics.a(b12, n0.b(JsonList.class))) {
                        num = (Integer) jsonValue3.optList();
                    } else if (Intrinsics.a(b12, n0.b(JsonMap.class))) {
                        num = (Integer) jsonValue3.optMap();
                    } else if (Intrinsics.a(b12, n0.b(JsonValue.class))) {
                        num = (Integer) jsonValue3.toJsonValue();
                    } else {
                        throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + "ttl" + '\'');
                    }
                }
                return new EvaluationOptions(bool, bool2, num);
            } catch (JsonException unused) {
                UALog.e$default((Throwable) null, new a(jsonMap2), 1, (Object) null);
                return null;
            }
        }
    }

    public EvaluationOptions(Boolean bool, Boolean bool2, Integer num) {
        this.f37234a = bool;
        this.f37235b = bool2;
        this.f37236c = num;
    }

    public static /* synthetic */ EvaluationOptions copy$default(EvaluationOptions evaluationOptions, Boolean bool, Boolean bool2, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = evaluationOptions.f37234a;
        }
        if ((i10 & 2) != 0) {
            bool2 = evaluationOptions.f37235b;
        }
        if ((i10 & 4) != 0) {
            num = evaluationOptions.f37236c;
        }
        return evaluationOptions.copy(bool, bool2, num);
    }

    public final Boolean component1() {
        return this.f37234a;
    }

    public final Boolean component2() {
        return this.f37235b;
    }

    public final Integer component3() {
        return this.f37236c;
    }

    @NotNull
    public final EvaluationOptions copy(Boolean bool, Boolean bool2, Integer num) {
        return new EvaluationOptions(bool, bool2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationOptions)) {
            return false;
        }
        EvaluationOptions evaluationOptions = (EvaluationOptions) obj;
        return Intrinsics.a(this.f37234a, evaluationOptions.f37234a) && Intrinsics.a(this.f37235b, evaluationOptions.f37235b) && Intrinsics.a(this.f37236c, evaluationOptions.f37236c);
    }

    public final Boolean getDisallowStaleContact() {
        return this.f37235b;
    }

    public final Boolean getDisallowStaleValue() {
        return this.f37234a;
    }

    public final Integer getTtl() {
        return this.f37236c;
    }

    public int hashCode() {
        Boolean bool = this.f37234a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f37235b;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.f37236c;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "EvaluationOptions(disallowStaleValue=" + this.f37234a + ", disallowStaleContact=" + this.f37235b + ", ttl=" + this.f37236c + ')';
    }
}
