package com.urbanairship.audience;

import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.e0;
import sk.l0;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001a\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\bH\u0016R \u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/audience/BucketSubset;", "Lcom/urbanairship/json/JsonSerializable;", "Lsk/e0;", "value", "", "contains-VKZWuLQ", "(J)Z", "contains", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "a", "J", "getMin-s-VKNKU", "()J", "min", "b", "getMax-s-VKNKU", "max", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class BucketSubset implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f36661a;

    /* renamed from: b  reason: collision with root package name */
    private final long f36662b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/audience/BucketSubset$Companion;", "", "()V", "KEY_BUCKET_MAX", "", "KEY_BUCKET_MIN", "fromJson", "Lcom/urbanairship/audience/BucketSubset;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f36663l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f36663l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse ExperimentBucket from json " + this.f36663l;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lsk/e0;", "a", "(J)J"}, k = 3, mv = {1, 7, 1})
        static final class b extends t implements Function1<Long, e0> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f36664l = new b();

            b() {
                super(1);
            }

            public final long a(long j10) {
                return e0.c(j10);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return e0.a(a(((Number) obj).longValue()));
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BucketSubset fromJson$urbanairship_core_release(@NotNull JsonMap jsonMap) {
            Long l10;
            long j10;
            Long l11;
            long j11;
            JsonMap jsonMap2 = jsonMap;
            Class<Integer> cls = Integer.class;
            Class<String> cls2 = String.class;
            Class<Long> cls3 = Long.class;
            b bVar = b.f36664l;
            try {
                JsonValue jsonValue = jsonMap2.get("min_hash_bucket");
                String str = "min_hash_bucket";
                if (jsonValue == null) {
                    l10 = null;
                } else {
                    d b10 = n0.b(cls3);
                    if (Intrinsics.a(b10, n0.b(cls2))) {
                        l10 = (Long) jsonValue.optString();
                    } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                        l10 = (Long) Boolean.valueOf(jsonValue.getBoolean(false));
                    } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                        l10 = Long.valueOf(jsonValue.getLong(0));
                    } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                        l10 = (Long) Double.valueOf(jsonValue.getDouble(0.0d));
                    } else if (Intrinsics.a(b10, n0.b(cls))) {
                        l10 = (Long) Integer.valueOf(jsonValue.getInt(0));
                    } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                        l10 = (Long) jsonValue.optList();
                    } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                        l10 = (Long) jsonValue.optMap();
                    } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                        l10 = (Long) jsonValue.toJsonValue();
                    } else {
                        throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + str + '\'');
                    }
                }
                if (l10 != null) {
                    j10 = l10.longValue();
                } else {
                    j10 = 0;
                }
                long m10 = ((e0) bVar.invoke(Long.valueOf(j10))).m();
                JsonValue jsonValue2 = jsonMap2.get("max_hash_bucket");
                if (jsonValue2 == null) {
                    l11 = null;
                } else {
                    d b11 = n0.b(cls3);
                    if (Intrinsics.a(b11, n0.b(cls2))) {
                        l11 = (Long) jsonValue2.optString();
                    } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                        l11 = (Long) Boolean.valueOf(jsonValue2.getBoolean(false));
                    } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                        l11 = Long.valueOf(jsonValue2.getLong(0));
                    } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                        l11 = (Long) Double.valueOf(jsonValue2.getDouble(0.0d));
                    } else if (Intrinsics.a(b11, n0.b(cls))) {
                        l11 = (Long) Integer.valueOf(jsonValue2.getInt(0));
                    } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                        l11 = (Long) jsonValue2.optList();
                    } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                        l11 = (Long) jsonValue2.optMap();
                    } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                        l11 = (Long) jsonValue2.toJsonValue();
                    } else {
                        throw new JsonException("Invalid type '" + cls3.getSimpleName() + "' for field '" + "max_hash_bucket" + '\'');
                    }
                }
                if (l11 != null) {
                    j11 = l11.longValue();
                } else {
                    j11 = Long.MAX_VALUE;
                }
                return new BucketSubset(m10, ((e0) bVar.invoke(Long.valueOf(j11))).m(), (DefaultConstructorMarker) null);
            } catch (JsonException unused) {
                UALog.e$default((Throwable) null, new a(jsonMap2), 1, (Object) null);
                return null;
            }
        }
    }

    private BucketSubset(long j10, long j11) {
        this.f36661a = j10;
        this.f36662b = j11;
    }

    public /* synthetic */ BucketSubset(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    /* renamed from: contains-VKZWuLQ  reason: not valid java name */
    public final boolean m64containsVKZWuLQ(long j10) {
        return l0.b(j10, this.f36662b) <= 0 && l0.b(j10, this.f36661a) >= 0;
    }

    /* renamed from: getMax-s-VKNKU  reason: not valid java name */
    public final long m65getMaxsVKNKU() {
        return this.f36662b;
    }

    /* renamed from: getMin-s-VKNKU  reason: not valid java name */
    public final long m66getMinsVKNKU() {
        return this.f36661a;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("min_hash_bucket", this.f36661a).put("max_hash_bucket", this.f36662b).build().toJsonValue();
    }
}
