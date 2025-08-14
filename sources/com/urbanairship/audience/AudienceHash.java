package com.urbanairship.audience;

import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.FarmHashFingerprint64;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;
import sk.c0;
import sk.e0;
import sk.l0;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\b\u0018\u0000 >2\u00020\u0001:\u0001>B;\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\f\u0012\u0006\u0010\u0019\u001a\u00020\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b<\u0010=J0\u0010\b\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0000ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\tH\u0016J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0014\u001a\u00020\u0013HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0003JP\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0013HÖ\u0001J\u0013\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003R\u0017\u0010\u0017\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0019\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0012R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006?"}, d2 = {"Lcom/urbanairship/audience/AudienceHash;", "Lcom/urbanairship/json/JsonSerializable;", "", "", "properties", "Lsk/e0;", "generate-JlBESG8$urbanairship_core_release", "(Ljava/util/Map;)Lsk/e0;", "generate", "Lcom/urbanairship/json/JsonValue;", "toJsonValue", "component1", "Lcom/urbanairship/audience/HashIdentifiers;", "component2", "Lcom/urbanairship/audience/HashAlgorithm;", "component3", "", "component4", "()Ljava/lang/Long;", "", "component5", "Lcom/urbanairship/json/JsonMap;", "component6", "prefix", "property", "algorithm", "seed", "numberOfHashBuckets", "overrides", "copy", "(Ljava/lang/String;Lcom/urbanairship/audience/HashIdentifiers;Lcom/urbanairship/audience/HashAlgorithm;Ljava/lang/Long;ILcom/urbanairship/json/JsonMap;)Lcom/urbanairship/audience/AudienceHash;", "toString", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getPrefix", "()Ljava/lang/String;", "b", "Lcom/urbanairship/audience/HashIdentifiers;", "getProperty", "()Lcom/urbanairship/audience/HashIdentifiers;", "c", "Lcom/urbanairship/audience/HashAlgorithm;", "getAlgorithm", "()Lcom/urbanairship/audience/HashAlgorithm;", "d", "Ljava/lang/Long;", "getSeed", "e", "I", "getNumberOfHashBuckets", "()I", "f", "Lcom/urbanairship/json/JsonMap;", "getOverrides", "()Lcom/urbanairship/json/JsonMap;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/audience/HashIdentifiers;Lcom/urbanairship/audience/HashAlgorithm;Ljava/lang/Long;ILcom/urbanairship/json/JsonMap;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AudienceHash implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36573a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final HashIdentifiers f36574b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final HashAlgorithm f36575c;

    /* renamed from: d  reason: collision with root package name */
    private final Long f36576d;

    /* renamed from: e  reason: collision with root package name */
    private final int f36577e;

    /* renamed from: f  reason: collision with root package name */
    private final JsonMap f36578f;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/urbanairship/audience/AudienceHash$Companion;", "", "()V", "KEY_ALGORITHM", "", "KEY_HASH_BUCKETS", "KEY_IDENTIFIERS", "KEY_OVERRIDES", "KEY_PREFIX", "KEY_SEED", "fromJson", "Lcom/urbanairship/audience/AudienceHash;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f36581l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f36581l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse AudienceHash from json " + this.f36581l;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:146:0x02c7 A[Catch:{ JsonException -> 0x0635 }] */
        /* JADX WARNING: Removed duplicated region for block: B:147:0x02cb A[Catch:{ JsonException -> 0x0635 }] */
        /* JADX WARNING: Removed duplicated region for block: B:174:0x0380 A[Catch:{ JsonException -> 0x0635 }] */
        /* JADX WARNING: Removed duplicated region for block: B:250:0x055f A[Catch:{ JsonException -> 0x0635 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.urbanairship.audience.AudienceHash fromJson$urbanairship_core_release(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r24) {
            /*
                r23 = this;
                r0 = r24
                java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
                java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                java.lang.String r6 = "hash_identifier"
                com.urbanairship.audience.HashIdentifiers$Companion r7 = com.urbanairship.audience.HashIdentifiers.Companion     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonValue r8 = r0.get(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r13 = 0
                r15 = 0
                java.lang.String r4 = "null cannot be cast to non-null type kotlin.String"
                if (r8 != 0) goto L_0x001e
                r5 = 0
                goto L_0x00e2
            L_0x001e:
                kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x003a
                java.lang.String r5 = r8.optString()     // Catch:{ JsonException -> 0x0635 }
                if (r5 == 0) goto L_0x0034
                goto L_0x00e2
            L_0x0034:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x003a:
                java.lang.Class r11 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0052
                boolean r5 = r8.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x0052:
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x006a
                long r11 = r8.getLong(r13)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r5 = java.lang.Long.valueOf(r11)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x006a:
                java.lang.Class r11 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0083
                r11 = 0
                double r16 = r8.getDouble(r11)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r5 = java.lang.Double.valueOf(r16)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x0083:
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0098
                int r5 = r8.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x0098:
                java.lang.Class<com.urbanairship.json.JsonList> r11 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x00b3
                com.urbanairship.json.JsonList r5 = r8.optList()     // Catch:{ JsonException -> 0x0635 }
                if (r5 == 0) goto L_0x00ad
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x00ad:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x00b3:
                java.lang.Class<com.urbanairship.json.JsonMap> r11 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x00ce
                com.urbanairship.json.JsonMap r5 = r8.optMap()     // Catch:{ JsonException -> 0x0635 }
                if (r5 == 0) goto L_0x00c8
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00e2
            L_0x00c8:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x00ce:
                java.lang.Class<com.urbanairship.json.JsonValue> r11 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r5 == 0) goto L_0x0611
                com.urbanairship.json.JsonValue r5 = r8.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                if (r5 == 0) goto L_0x060b
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0635 }
            L_0x00e2:
                if (r5 == 0) goto L_0x00eb
                com.urbanairship.audience.HashIdentifiers r5 = r7.from(r5)     // Catch:{ JsonException -> 0x0635 }
                r18 = r5
                goto L_0x00ed
            L_0x00eb:
                r18 = 0
            L_0x00ed:
                if (r18 != 0) goto L_0x00fa
                com.urbanairship.audience.AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$1 r5 = new com.urbanairship.audience.AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$1     // Catch:{ JsonException -> 0x0635 }
                r5.<init>(r6)     // Catch:{ JsonException -> 0x0635 }
                r6 = 1
                r7 = 0
                com.urbanairship.UALog.e$default(r7, r5, r6, r7)     // Catch:{ JsonException -> 0x0635 }
                goto L_0x00fb
            L_0x00fa:
                r7 = 0
            L_0x00fb:
                if (r18 != 0) goto L_0x00fe
                return r7
            L_0x00fe:
                java.lang.String r5 = "hash_algorithm"
                com.urbanairship.audience.HashAlgorithm$Companion r6 = com.urbanairship.audience.HashAlgorithm.Companion     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonValue r7 = r0.get(r5)     // Catch:{ JsonException -> 0x0635 }
                if (r7 != 0) goto L_0x010b
                r7 = 0
                goto L_0x01cf
            L_0x010b:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0127
                java.lang.String r7 = r7.optString()     // Catch:{ JsonException -> 0x0635 }
                if (r7 == 0) goto L_0x0121
                goto L_0x01cf
            L_0x0121:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0127:
                java.lang.Class r11 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x013f
                boolean r7 = r7.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x013f:
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0157
                long r7 = r7.getLong(r13)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x0157:
                java.lang.Class r11 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0170
                r11 = 0
                double r7 = r7.getDouble(r11)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x0170:
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0185
                int r7 = r7.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x0185:
                java.lang.Class<com.urbanairship.json.JsonList> r11 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x01a0
                com.urbanairship.json.JsonList r7 = r7.optList()     // Catch:{ JsonException -> 0x0635 }
                if (r7 == 0) goto L_0x019a
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x019a:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x01a0:
                java.lang.Class<com.urbanairship.json.JsonMap> r11 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x01bb
                com.urbanairship.json.JsonMap r7 = r7.optMap()     // Catch:{ JsonException -> 0x0635 }
                if (r7 == 0) goto L_0x01b5
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01cf
            L_0x01b5:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x01bb:
                java.lang.Class<com.urbanairship.json.JsonValue> r11 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x05e7
                com.urbanairship.json.JsonValue r7 = r7.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                if (r7 == 0) goto L_0x05e1
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x0635 }
            L_0x01cf:
                if (r7 == 0) goto L_0x01d8
                com.urbanairship.audience.HashAlgorithm r6 = r6.from(r7)     // Catch:{ JsonException -> 0x0635 }
                r19 = r6
                goto L_0x01da
            L_0x01d8:
                r19 = 0
            L_0x01da:
                if (r19 != 0) goto L_0x01e7
                com.urbanairship.audience.AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$2 r6 = new com.urbanairship.audience.AudienceHash$Companion$fromJson$$inlined$optionalFieldConverted$2     // Catch:{ JsonException -> 0x0635 }
                r6.<init>(r5)     // Catch:{ JsonException -> 0x0635 }
                r5 = 1
                r7 = 0
                com.urbanairship.UALog.e$default(r7, r6, r5, r7)     // Catch:{ JsonException -> 0x0635 }
                goto L_0x01e8
            L_0x01e7:
                r7 = 0
            L_0x01e8:
                if (r19 != 0) goto L_0x01eb
                return r7
            L_0x01eb:
                com.urbanairship.audience.AudienceHash r5 = new com.urbanairship.audience.AudienceHash     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r6 = "hash_prefix"
                com.urbanairship.json.JsonValue r7 = r0.get(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r8 = "Missing required field: '"
                if (r7 == 0) goto L_0x05c7
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0214
                java.lang.String r6 = r7.optString()     // Catch:{ JsonException -> 0x0635 }
                if (r6 == 0) goto L_0x020e
            L_0x020b:
                r4 = r6
                goto L_0x02bf
            L_0x020e:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0214:
                java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x022c
                boolean r4 = r7.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0635 }
                goto L_0x02bf
            L_0x022c:
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0244
                long r6 = r7.getLong(r13)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r4 = java.lang.Long.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0635 }
                goto L_0x02bf
            L_0x0244:
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x025d
                r13 = 0
                double r6 = r7.getDouble(r13)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r4 = java.lang.Double.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0635 }
                goto L_0x02bf
            L_0x025d:
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0272
                int r4 = r7.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0635 }
                goto L_0x02bf
            L_0x0272:
                java.lang.Class<com.urbanairship.json.JsonList> r12 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x028d
                com.urbanairship.json.JsonList r6 = r7.optList()     // Catch:{ JsonException -> 0x0635 }
                if (r6 == 0) goto L_0x0287
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x0635 }
                goto L_0x020b
            L_0x0287:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x028d:
                java.lang.Class<com.urbanairship.json.JsonMap> r12 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x02a9
                com.urbanairship.json.JsonMap r6 = r7.optMap()     // Catch:{ JsonException -> 0x0635 }
                if (r6 == 0) goto L_0x02a3
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x0635 }
                goto L_0x020b
            L_0x02a3:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x02a9:
                java.lang.Class<com.urbanairship.json.JsonValue> r12 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x05a3
                com.urbanairship.json.JsonValue r6 = r7.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                if (r6 == 0) goto L_0x059d
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x0635 }
                goto L_0x020b
            L_0x02bf:
                java.lang.String r6 = "hash_seed"
                com.urbanairship.json.JsonValue r7 = r0.get(r6)     // Catch:{ JsonException -> 0x0635 }
                if (r7 != 0) goto L_0x02cb
                r20 = 0
                goto L_0x0378
            L_0x02cb:
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x02e1
                java.lang.String r1 = r7.optString()     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x02e1:
                java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x02f9
                boolean r1 = r7.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x02f9:
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0310
                r12 = 0
                long r6 = r7.getLong(r12)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x0310:
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0329
                r12 = 0
                double r6 = r7.getDouble(r12)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r1 = java.lang.Double.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x0329:
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x033e
                int r1 = r7.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x033e:
                java.lang.Class<com.urbanairship.json.JsonList> r12 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0351
                com.urbanairship.json.JsonList r1 = r7.optList()     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x0351:
                java.lang.Class<com.urbanairship.json.JsonMap> r12 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r12 == 0) goto L_0x0364
                com.urbanairship.json.JsonMap r1 = r7.optMap()     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0376
            L_0x0364:
                java.lang.Class<com.urbanairship.json.JsonValue> r12 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0635 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x0635 }
                if (r11 == 0) goto L_0x0579
                com.urbanairship.json.JsonValue r1 = r7.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0376:
                r20 = r1
            L_0x0378:
                java.lang.String r1 = "num_hash_buckets"
                com.urbanairship.json.JsonValue r6 = r0.get(r1)     // Catch:{ JsonException -> 0x0635 }
                if (r6 == 0) goto L_0x055f
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r11 = "null cannot be cast to non-null type kotlin.Int"
                if (r8 == 0) goto L_0x03a0
                java.lang.String r1 = r6.optString()     // Catch:{ JsonException -> 0x0635 }
                if (r1 == 0) goto L_0x039a
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x039a:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r11)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x03a0:
                java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x03b8
                boolean r1 = r6.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x03b8:
                java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x03d2
                r12 = 0
                long r6 = r6.getLong(r12)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x03d2:
                java.lang.Class r8 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x03eb
                r12 = 0
                double r6 = r6.getDouble(r12)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r1 = java.lang.Double.valueOf(r6)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x03eb:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x03fe
                int r1 = r6.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x03fe:
                java.lang.Class<com.urbanairship.json.JsonList> r8 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x0419
                com.urbanairship.json.JsonList r1 = r6.optList()     // Catch:{ JsonException -> 0x0635 }
                if (r1 == 0) goto L_0x0413
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x0413:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r11)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0419:
                java.lang.Class<com.urbanairship.json.JsonMap> r8 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r8 == 0) goto L_0x0434
                com.urbanairship.json.JsonMap r1 = r6.optMap()     // Catch:{ JsonException -> 0x0635 }
                if (r1 == 0) goto L_0x042e
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0448
            L_0x042e:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r11)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0434:
                java.lang.Class<com.urbanairship.json.JsonValue> r8 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r8)     // Catch:{ JsonException -> 0x0635 }
                boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)     // Catch:{ JsonException -> 0x0635 }
                if (r7 == 0) goto L_0x053b
                com.urbanairship.json.JsonValue r1 = r6.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                if (r1 == 0) goto L_0x0535
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0448:
                int r21 = r1.intValue()     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = "hash_identifier_overrides"
                com.urbanairship.json.JsonValue r6 = r0.get(r1)     // Catch:{ JsonException -> 0x0635 }
                if (r6 != 0) goto L_0x0458
                r22 = 0
                goto L_0x0507
            L_0x0458:
                java.lang.Class<com.urbanairship.json.JsonMap> r7 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r7)     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)     // Catch:{ JsonException -> 0x0635 }
                if (r3 == 0) goto L_0x0470
                java.lang.String r1 = r6.optString()     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x0470:
                java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)     // Catch:{ JsonException -> 0x0635 }
                if (r3 == 0) goto L_0x0488
                boolean r1 = r6.getBoolean(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x0488:
                java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)     // Catch:{ JsonException -> 0x0635 }
                if (r3 == 0) goto L_0x04a1
                r11 = 0
                long r1 = r6.getLong(r11)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x04a1:
                java.lang.Class r3 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0635 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0635 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r7, r3)     // Catch:{ JsonException -> 0x0635 }
                if (r3 == 0) goto L_0x04ba
                r11 = 0
                double r1 = r6.getDouble(r11)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Double r1 = java.lang.Double.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x04ba:
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r7, r2)     // Catch:{ JsonException -> 0x0635 }
                if (r2 == 0) goto L_0x04cf
                int r1 = r6.getInt(r15)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x04cf:
                java.lang.Class<com.urbanairship.json.JsonList> r2 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r7, r2)     // Catch:{ JsonException -> 0x0635 }
                if (r2 == 0) goto L_0x04e2
                com.urbanairship.json.JsonList r1 = r6.optList()     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x04e2:
                java.lang.Class<com.urbanairship.json.JsonMap> r2 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r7, r2)     // Catch:{ JsonException -> 0x0635 }
                if (r2 == 0) goto L_0x04f3
                com.urbanairship.json.JsonMap r1 = r6.optMap()     // Catch:{ JsonException -> 0x0635 }
                goto L_0x0505
            L_0x04f3:
                java.lang.Class<com.urbanairship.json.JsonValue> r2 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0635 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r7, r2)     // Catch:{ JsonException -> 0x0635 }
                if (r2 == 0) goto L_0x050f
                com.urbanairship.json.JsonValue r1 = r6.toJsonValue()     // Catch:{ JsonException -> 0x0635 }
                com.urbanairship.json.JsonMap r1 = (com.urbanairship.json.JsonMap) r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0505:
                r22 = r1
            L_0x0507:
                r16 = r5
                r17 = r4
                r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch:{ JsonException -> 0x0635 }
                return r5
            L_0x050f:
                com.urbanairship.json.JsonException r2 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r3.<init>()     // Catch:{ JsonException -> 0x0635 }
                r3.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.Class<com.urbanairship.json.JsonMap> r4 = com.urbanairship.json.JsonMap.class
                java.lang.String r4 = r4.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r3.append(r4)     // Catch:{ JsonException -> 0x0635 }
                r3.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                r1 = 39
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = r3.toString()     // Catch:{ JsonException -> 0x0635 }
                r2.<init>(r1)     // Catch:{ JsonException -> 0x0635 }
                throw r2     // Catch:{ JsonException -> 0x0635 }
            L_0x0535:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r11)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x053b:
                com.urbanairship.json.JsonException r3 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r4.<init>()     // Catch:{ JsonException -> 0x0635 }
                r4.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r4.append(r2)     // Catch:{ JsonException -> 0x0635 }
                r4.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r4.append(r1)     // Catch:{ JsonException -> 0x0635 }
                r1 = 39
                r4.append(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = r4.toString()     // Catch:{ JsonException -> 0x0635 }
                r3.<init>(r1)     // Catch:{ JsonException -> 0x0635 }
                throw r3     // Catch:{ JsonException -> 0x0635 }
            L_0x055f:
                com.urbanairship.json.JsonException r2 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r3.<init>()     // Catch:{ JsonException -> 0x0635 }
                r3.append(r8)     // Catch:{ JsonException -> 0x0635 }
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                r1 = 39
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = r3.toString()     // Catch:{ JsonException -> 0x0635 }
                r2.<init>(r1)     // Catch:{ JsonException -> 0x0635 }
                throw r2     // Catch:{ JsonException -> 0x0635 }
            L_0x0579:
                com.urbanairship.json.JsonException r2 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r3.<init>()     // Catch:{ JsonException -> 0x0635 }
                r3.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = r1.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                r3.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r3.append(r6)     // Catch:{ JsonException -> 0x0635 }
                r1 = 39
                r3.append(r1)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r1 = r3.toString()     // Catch:{ JsonException -> 0x0635 }
                r2.<init>(r1)     // Catch:{ JsonException -> 0x0635 }
                throw r2     // Catch:{ JsonException -> 0x0635 }
            L_0x059d:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x05a3:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r2.<init>()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r3 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r6)     // Catch:{ JsonException -> 0x0635 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x05c7:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r2.<init>()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r8)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r6)     // Catch:{ JsonException -> 0x0635 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x05e1:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x05e7:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r2.<init>()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r3 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r5)     // Catch:{ JsonException -> 0x0635 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x060b:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r4)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0611:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0635 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0635 }
                r2.<init>()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r10)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r3 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0635 }
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r9)     // Catch:{ JsonException -> 0x0635 }
                r2.append(r6)     // Catch:{ JsonException -> 0x0635 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x0635 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x0635 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x0635 }
                throw r1     // Catch:{ JsonException -> 0x0635 }
            L_0x0635:
                com.urbanairship.audience.AudienceHash$Companion$a r1 = new com.urbanairship.audience.AudienceHash$Companion$a
                r1.<init>(r0)
                r0 = 1
                r2 = 0
                com.urbanairship.UALog.e$default(r2, r1, r0, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.AudienceHash.Companion.fromJson$urbanairship_core_release(com.urbanairship.json.JsonMap):com.urbanairship.audience.AudienceHash");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HashAlgorithm.values().length];
            iArr[HashAlgorithm.FARM.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ AudienceHash f36582l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(AudienceHash audienceHash) {
            super(0);
            this.f36582l = audienceHash;
        }

        @NotNull
        public final String invoke() {
            return "can't find device property " + this.f36582l.getProperty().getJsonValue();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class b extends p implements Function1<String, Long> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f36583a = new b();

        b() {
            super(1, FarmHashFingerprint64.class, "fingerprint", "fingerprint(Ljava/lang/String;)J", 0);
        }

        @NotNull
        /* renamed from: j */
        public final Long invoke(@NotNull String str) {
            return Long.valueOf(FarmHashFingerprint64.fingerprint(str));
        }
    }

    public AudienceHash(@NotNull String str, @NotNull HashIdentifiers hashIdentifiers, @NotNull HashAlgorithm hashAlgorithm, Long l10, int i10, JsonMap jsonMap) {
        this.f36573a = str;
        this.f36574b = hashIdentifiers;
        this.f36575c = hashAlgorithm;
        this.f36576d = l10;
        this.f36577e = i10;
        this.f36578f = jsonMap;
    }

    public static /* synthetic */ AudienceHash copy$default(AudienceHash audienceHash, String str, HashIdentifiers hashIdentifiers, HashAlgorithm hashAlgorithm, Long l10, int i10, JsonMap jsonMap, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = audienceHash.f36573a;
        }
        if ((i11 & 2) != 0) {
            hashIdentifiers = audienceHash.f36574b;
        }
        HashIdentifiers hashIdentifiers2 = hashIdentifiers;
        if ((i11 & 4) != 0) {
            hashAlgorithm = audienceHash.f36575c;
        }
        HashAlgorithm hashAlgorithm2 = hashAlgorithm;
        if ((i11 & 8) != 0) {
            l10 = audienceHash.f36576d;
        }
        Long l11 = l10;
        if ((i11 & 16) != 0) {
            i10 = audienceHash.f36577e;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            jsonMap = audienceHash.f36578f;
        }
        return audienceHash.copy(str, hashIdentifiers2, hashAlgorithm2, l11, i12, jsonMap);
    }

    @NotNull
    public final String component1() {
        return this.f36573a;
    }

    @NotNull
    public final HashIdentifiers component2() {
        return this.f36574b;
    }

    @NotNull
    public final HashAlgorithm component3() {
        return this.f36575c;
    }

    public final Long component4() {
        return this.f36576d;
    }

    public final int component5() {
        return this.f36577e;
    }

    public final JsonMap component6() {
        return this.f36578f;
    }

    @NotNull
    public final AudienceHash copy(@NotNull String str, @NotNull HashIdentifiers hashIdentifiers, @NotNull HashAlgorithm hashAlgorithm, Long l10, int i10, JsonMap jsonMap) {
        return new AudienceHash(str, hashIdentifiers, hashAlgorithm, l10, i10, jsonMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudienceHash)) {
            return false;
        }
        AudienceHash audienceHash = (AudienceHash) obj;
        return Intrinsics.a(this.f36573a, audienceHash.f36573a) && this.f36574b == audienceHash.f36574b && this.f36575c == audienceHash.f36575c && Intrinsics.a(this.f36576d, audienceHash.f36576d) && this.f36577e == audienceHash.f36577e && Intrinsics.a(this.f36578f, audienceHash.f36578f);
    }

    /* renamed from: generate-JlBESG8$urbanairship_core_release  reason: not valid java name */
    public final e0 m63generateJlBESG8$urbanairship_core_release(@NotNull Map<String, String> map) {
        String str;
        Class<String> cls = String.class;
        String str2 = null;
        if (!map.containsKey(this.f36574b.getJsonValue())) {
            UALog.e$default((Throwable) null, new a(this), 1, (Object) null);
        }
        String str3 = map.get(this.f36574b.getJsonValue());
        if (str3 == null) {
            return null;
        }
        JsonMap jsonMap = this.f36578f;
        if (jsonMap != null) {
            JsonValue jsonValue = jsonMap.get(str3);
            if (jsonValue != null) {
                d b10 = n0.b(cls);
                if (Intrinsics.a(b10, n0.b(cls))) {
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
                } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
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
                    throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + str3 + '\'');
                }
                str2 = str;
            }
            if (str2 != null) {
                str3 = str2;
            }
        }
        if (WhenMappings.$EnumSwitchMapping$0[this.f36575c.ordinal()] == 1) {
            b bVar = b.f36583a;
            return e0.a(l0.c(e0.c(((Number) bVar.invoke(this.f36573a + str3)).longValue()), e0.c(((long) c0.c(this.f36577e)) & BodyPartID.bodyIdMax)));
        }
        throw new r();
    }

    @NotNull
    public final HashAlgorithm getAlgorithm() {
        return this.f36575c;
    }

    public final int getNumberOfHashBuckets() {
        return this.f36577e;
    }

    public final JsonMap getOverrides() {
        return this.f36578f;
    }

    @NotNull
    public final String getPrefix() {
        return this.f36573a;
    }

    @NotNull
    public final HashIdentifiers getProperty() {
        return this.f36574b;
    }

    public final Long getSeed() {
        return this.f36576d;
    }

    public int hashCode() {
        int hashCode = ((((this.f36573a.hashCode() * 31) + this.f36574b.hashCode()) * 31) + this.f36575c.hashCode()) * 31;
        Long l10 = this.f36576d;
        int i10 = 0;
        int hashCode2 = (((hashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.f36577e) * 31;
        JsonMap jsonMap = this.f36578f;
        if (jsonMap != null) {
            i10 = jsonMap.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public JsonValue toJsonValue() {
        long j10;
        JsonMap.Builder put = JsonMap.newBuilder().put("hash_prefix", this.f36573a).put("hash_identifier", this.f36574b.getJsonValue()).put("hash_algorithm", this.f36575c.getJsonValue());
        Long l10 = this.f36576d;
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = 0;
        }
        return put.put("hash_seed", j10).put("num_hash_buckets", this.f36577e).put("hash_identifier_overrides", (JsonSerializable) this.f36578f).build().toJsonValue();
    }

    @NotNull
    public String toString() {
        return "AudienceHash(prefix=" + this.f36573a + ", property=" + this.f36574b + ", algorithm=" + this.f36575c + ", seed=" + this.f36576d + ", numberOfHashBuckets=" + this.f36577e + ", overrides=" + this.f36578f + ')';
    }
}
