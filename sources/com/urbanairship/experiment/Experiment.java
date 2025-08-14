package com.urbanairship.experiment;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.urbanairship.audience.AudienceSelector;
import com.urbanairship.json.JsonMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b)\b\b\u0018\u0000 J2\u00020\u0001:\u0001JBW\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u0010\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bH\u0010IJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J\t\u0010\u0011\u001a\u00020\u0010HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0003Jk\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u00102\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\"HÖ\u0001J\u0013\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0017\u0010\u001c\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u001d\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/urbanairship/experiment/Experiment;", "", "", "date", "", "isActive", "", "component1", "Lcom/urbanairship/experiment/ExperimentType;", "component2", "Lcom/urbanairship/experiment/ResolutionType;", "component3", "component4", "component5", "Lcom/urbanairship/json/JsonMap;", "component6", "Lcom/urbanairship/audience/AudienceSelector;", "component7", "", "Lcom/urbanairship/experiment/MessageCriteria;", "component8", "Lcom/urbanairship/experiment/TimeCriteria;", "component9", "id", "type", "resolutionType", "created", "lastUpdated", "reportingMetadata", "audience", "exclusions", "timeCriteria", "copy", "toString", "", "hashCode", "other", "equals", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "b", "Lcom/urbanairship/experiment/ExperimentType;", "getType", "()Lcom/urbanairship/experiment/ExperimentType;", "c", "Lcom/urbanairship/experiment/ResolutionType;", "getResolutionType", "()Lcom/urbanairship/experiment/ResolutionType;", "d", "J", "getCreated", "()J", "e", "getLastUpdated", "f", "Lcom/urbanairship/json/JsonMap;", "getReportingMetadata", "()Lcom/urbanairship/json/JsonMap;", "g", "Lcom/urbanairship/audience/AudienceSelector;", "getAudience", "()Lcom/urbanairship/audience/AudienceSelector;", "h", "Ljava/util/List;", "getExclusions", "()Ljava/util/List;", "i", "Lcom/urbanairship/experiment/TimeCriteria;", "getTimeCriteria", "()Lcom/urbanairship/experiment/TimeCriteria;", "<init>", "(Ljava/lang/String;Lcom/urbanairship/experiment/ExperimentType;Lcom/urbanairship/experiment/ResolutionType;JJLcom/urbanairship/json/JsonMap;Lcom/urbanairship/audience/AudienceSelector;Ljava/util/List;Lcom/urbanairship/experiment/TimeCriteria;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Experiment {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String KEY_ID = "experiment_id";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37238a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ExperimentType f37239b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ResolutionType f37240c;

    /* renamed from: d  reason: collision with root package name */
    private final long f37241d;

    /* renamed from: e  reason: collision with root package name */
    private final long f37242e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonMap f37243f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final AudienceSelector f37244g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final List<MessageCriteria> f37245h;

    /* renamed from: i  reason: collision with root package name */
    private final TimeCriteria f37246i;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/experiment/Experiment$Companion;", "", "()V", "KEY_AUDIENCE_SELECTOR", "", "KEY_CREATED", "KEY_EXPERIMENT_DEFINITION", "KEY_ID", "KEY_LAST_UPDATED", "KEY_MESSAGE_EXCLUSION", "KEY_REPORTING_METADATA", "KEY_RESOLUTION_TYPE", "KEY_TIME_CRITERIA", "KEY_TYPE", "fromJson", "Lcom/urbanairship/experiment/Experiment;", "json", "Lcom/urbanairship/json/JsonMap;", "fromJson$urbanairship_core_release", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ JsonMap f37249l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(JsonMap jsonMap) {
                super(0);
                this.f37249l = jsonMap;
            }

            @NotNull
            public final String invoke() {
                return "failed to parse Experiment from json " + this.f37249l;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:156:0x032b A[Catch:{ JsonException -> 0x05c9 }] */
        /* JADX WARNING: Removed duplicated region for block: B:214:0x0517 A[Catch:{ JsonException -> 0x05c9 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.urbanairship.experiment.Experiment fromJson$urbanairship_core_release(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r29) {
            /*
                r28 = this;
                r0 = r29
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.String r5 = "experiment_definition"
                com.urbanairship.json.JsonValue r5 = r0.require(r5)     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonMap r5 = r5.optMap()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = "experiment_type"
                com.urbanairship.experiment.ExperimentType$Companion r7 = com.urbanairship.experiment.ExperimentType.Companion     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonValue r8 = r5.get(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r9 = "' for field '"
                java.lang.String r10 = "Invalid type '"
                r13 = 0
                r15 = 0
                java.lang.String r3 = "null cannot be cast to non-null type kotlin.String"
                if (r8 != 0) goto L_0x0026
                r4 = 0
                goto L_0x00ea
            L_0x0026:
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x0042
                java.lang.String r4 = r8.optString()     // Catch:{ JsonException -> 0x05c9 }
                if (r4 == 0) goto L_0x003c
                goto L_0x00ea
            L_0x003c:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0042:
                java.lang.Class r11 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x005a
                boolean r4 = r8.getBoolean(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x005a:
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x0072
                long r11 = r8.getLong(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Long r4 = java.lang.Long.valueOf(r11)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x0072:
                java.lang.Class r11 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x008b
                r11 = 0
                double r16 = r8.getDouble(r11)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Double r4 = java.lang.Double.valueOf(r16)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x008b:
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x00a0
                int r4 = r8.getInt(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x00a0:
                java.lang.Class<com.urbanairship.json.JsonList> r11 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x00bb
                com.urbanairship.json.JsonList r4 = r8.optList()     // Catch:{ JsonException -> 0x05c9 }
                if (r4 == 0) goto L_0x00b5
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x00b5:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x00bb:
                java.lang.Class<com.urbanairship.json.JsonMap> r11 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x00d6
                com.urbanairship.json.JsonMap r4 = r8.optMap()     // Catch:{ JsonException -> 0x05c9 }
                if (r4 == 0) goto L_0x00d0
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x00ea
            L_0x00d0:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x00d6:
                java.lang.Class<com.urbanairship.json.JsonValue> r11 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r4 == 0) goto L_0x05a5
                com.urbanairship.json.JsonValue r4 = r8.toJsonValue()     // Catch:{ JsonException -> 0x05c9 }
                if (r4 == 0) goto L_0x059f
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x05c9 }
            L_0x00ea:
                if (r4 == 0) goto L_0x00f3
                com.urbanairship.experiment.ExperimentType r4 = r7.from(r4)     // Catch:{ JsonException -> 0x05c9 }
                r18 = r4
                goto L_0x00f5
            L_0x00f3:
                r18 = 0
            L_0x00f5:
                if (r18 != 0) goto L_0x0102
                com.urbanairship.experiment.Experiment$Companion$fromJson$$inlined$optionalFieldConverted$1 r4 = new com.urbanairship.experiment.Experiment$Companion$fromJson$$inlined$optionalFieldConverted$1     // Catch:{ JsonException -> 0x05c9 }
                r4.<init>(r6)     // Catch:{ JsonException -> 0x05c9 }
                r6 = 1
                r7 = 0
                com.urbanairship.UALog.e$default(r7, r4, r6, r7)     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0103
            L_0x0102:
                r7 = 0
            L_0x0103:
                if (r18 != 0) goto L_0x0106
                return r7
            L_0x0106:
                java.lang.String r4 = "type"
                com.urbanairship.experiment.ResolutionType$Companion r6 = com.urbanairship.experiment.ResolutionType.Companion     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonValue r7 = r5.get(r4)     // Catch:{ JsonException -> 0x05c9 }
                if (r7 != 0) goto L_0x0113
                r7 = 0
                goto L_0x01d7
            L_0x0113:
                kotlin.reflect.d r8 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x012f
                java.lang.String r7 = r7.optString()     // Catch:{ JsonException -> 0x05c9 }
                if (r7 == 0) goto L_0x0129
                goto L_0x01d7
            L_0x0129:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x012f:
                java.lang.Class r11 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x0147
                boolean r7 = r7.getBoolean(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x0147:
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x015f
                long r7 = r7.getLong(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x015f:
                java.lang.Class r11 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x0178
                r11 = 0
                double r7 = r7.getDouble(r11)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x0178:
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x018d
                int r7 = r7.getInt(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x018d:
                java.lang.Class<com.urbanairship.json.JsonList> r11 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x01a8
                com.urbanairship.json.JsonList r7 = r7.optList()     // Catch:{ JsonException -> 0x05c9 }
                if (r7 == 0) goto L_0x01a2
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x01a2:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x01a8:
                java.lang.Class<com.urbanairship.json.JsonMap> r11 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r11 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r11 == 0) goto L_0x01c3
                com.urbanairship.json.JsonMap r7 = r7.optMap()     // Catch:{ JsonException -> 0x05c9 }
                if (r7 == 0) goto L_0x01bd
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01d7
            L_0x01bd:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x01c3:
                java.lang.Class<com.urbanairship.json.JsonValue> r11 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)     // Catch:{ JsonException -> 0x05c9 }
                boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r11)     // Catch:{ JsonException -> 0x05c9 }
                if (r8 == 0) goto L_0x057b
                com.urbanairship.json.JsonValue r7 = r7.toJsonValue()     // Catch:{ JsonException -> 0x05c9 }
                if (r7 == 0) goto L_0x0575
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ JsonException -> 0x05c9 }
            L_0x01d7:
                if (r7 == 0) goto L_0x01e0
                com.urbanairship.experiment.ResolutionType r6 = r6.from(r7)     // Catch:{ JsonException -> 0x05c9 }
                r19 = r6
                goto L_0x01e2
            L_0x01e0:
                r19 = 0
            L_0x01e2:
                if (r19 != 0) goto L_0x01ef
                com.urbanairship.experiment.Experiment$Companion$fromJson$$inlined$optionalFieldConverted$2 r6 = new com.urbanairship.experiment.Experiment$Companion$fromJson$$inlined$optionalFieldConverted$2     // Catch:{ JsonException -> 0x05c9 }
                r6.<init>(r4)     // Catch:{ JsonException -> 0x05c9 }
                r4 = 1
                r7 = 0
                com.urbanairship.UALog.e$default(r7, r6, r4, r7)     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x01f0
            L_0x01ef:
                r7 = 0
            L_0x01f0:
                if (r19 != 0) goto L_0x01f3
                return r7
            L_0x01f3:
                com.urbanairship.audience.AudienceSelector$Companion r4 = com.urbanairship.audience.AudienceSelector.Companion     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = "audience_selector"
                com.urbanairship.json.JsonValue r6 = r5.require(r6)     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.audience.AudienceSelector r25 = r4.fromJson(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r4 = "message_exclusions"
                com.urbanairship.json.JsonValue r4 = r5.opt(r4)     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonList r4 = r4.optList()     // Catch:{ JsonException -> 0x05c9 }
                java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ JsonException -> 0x05c9 }
                r7 = 10
                int r7 = kotlin.collections.s.u(r4, r7)     // Catch:{ JsonException -> 0x05c9 }
                r6.<init>(r7)     // Catch:{ JsonException -> 0x05c9 }
                java.util.Iterator r4 = r4.iterator()     // Catch:{ JsonException -> 0x05c9 }
            L_0x0218:
                boolean r7 = r4.hasNext()     // Catch:{ JsonException -> 0x05c9 }
                if (r7 == 0) goto L_0x022c
                java.lang.Object r7 = r4.next()     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonValue r7 = (com.urbanairship.json.JsonValue) r7     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonMap r7 = r7.optMap()     // Catch:{ JsonException -> 0x05c9 }
                r6.add(r7)     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0218
            L_0x022c:
                com.urbanairship.experiment.MessageCriteria$Companion r4 = com.urbanairship.experiment.MessageCriteria.Companion     // Catch:{ JsonException -> 0x05c9 }
                java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ JsonException -> 0x05c9 }
                r7.<init>()     // Catch:{ JsonException -> 0x05c9 }
                java.util.Iterator r6 = r6.iterator()     // Catch:{ JsonException -> 0x05c9 }
            L_0x0237:
                boolean r8 = r6.hasNext()     // Catch:{ JsonException -> 0x05c9 }
                if (r8 == 0) goto L_0x024d
                java.lang.Object r8 = r6.next()     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonMap r8 = (com.urbanairship.json.JsonMap) r8     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.experiment.MessageCriteria r8 = r4.fromJson$urbanairship_core_release(r8)     // Catch:{ JsonException -> 0x05c9 }
                if (r8 == 0) goto L_0x0237
                r7.add(r8)     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0237
            L_0x024d:
                com.urbanairship.experiment.Experiment r4 = new com.urbanairship.experiment.Experiment     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = "experiment_id"
                com.urbanairship.json.JsonValue r8 = r0.get(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r11 = "Missing required field: '"
                if (r8 == 0) goto L_0x055b
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x0276
                java.lang.String r6 = r8.optString()     // Catch:{ JsonException -> 0x05c9 }
                if (r6 == 0) goto L_0x0270
            L_0x026d:
                r3 = r6
                goto L_0x0323
            L_0x0270:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0276:
                java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x028e
                boolean r3 = r8.getBoolean(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0323
            L_0x028e:
                java.lang.Class r13 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x02a8
                r13 = 0
                long r20 = r8.getLong(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Long r3 = java.lang.Long.valueOf(r20)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0323
            L_0x02a8:
                java.lang.Class r13 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x02c1
                r13 = 0
                double r20 = r8.getDouble(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Double r3 = java.lang.Double.valueOf(r20)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0323
            L_0x02c1:
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x02d6
                int r3 = r8.getInt(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x0323
            L_0x02d6:
                java.lang.Class<com.urbanairship.json.JsonList> r13 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x02f1
                com.urbanairship.json.JsonList r6 = r8.optList()     // Catch:{ JsonException -> 0x05c9 }
                if (r6 == 0) goto L_0x02eb
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x026d
            L_0x02eb:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x02f1:
                java.lang.Class<com.urbanairship.json.JsonMap> r13 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x030d
                com.urbanairship.json.JsonMap r6 = r8.optMap()     // Catch:{ JsonException -> 0x05c9 }
                if (r6 == 0) goto L_0x0307
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x026d
            L_0x0307:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x030d:
                java.lang.Class<com.urbanairship.json.JsonValue> r13 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x0537
                com.urbanairship.json.JsonValue r6 = r8.toJsonValue()     // Catch:{ JsonException -> 0x05c9 }
                if (r6 == 0) goto L_0x0531
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x026d
            L_0x0323:
                java.lang.String r6 = "created"
                com.urbanairship.json.JsonValue r8 = r0.get(r6)     // Catch:{ JsonException -> 0x05c9 }
                if (r8 == 0) goto L_0x0517
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x033f
                java.lang.String r6 = r8.optString()     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x033f:
                java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x0357
                boolean r6 = r8.getBoolean(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x0357:
                java.lang.Class r13 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x0370
                r13 = 0
                long r20 = r8.getLong(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Long r6 = java.lang.Long.valueOf(r20)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x0370:
                java.lang.Class r13 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x0389
                r13 = 0
                double r20 = r8.getDouble(r13)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Double r6 = java.lang.Double.valueOf(r20)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x0389:
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x039e
                int r6 = r8.getInt(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x039e:
                java.lang.Class<com.urbanairship.json.JsonList> r13 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x03b1
                com.urbanairship.json.JsonList r6 = r8.optList()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x03b1:
                java.lang.Class<com.urbanairship.json.JsonMap> r13 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r13 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r13 == 0) goto L_0x03c4
                com.urbanairship.json.JsonMap r6 = r8.optMap()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x03d6
            L_0x03c4:
                java.lang.Class<com.urbanairship.json.JsonValue> r13 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r13 = kotlin.jvm.internal.n0.b(r13)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r12, r13)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x04f3
                com.urbanairship.json.JsonValue r6 = r8.toJsonValue()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x05c9 }
            L_0x03d6:
                long r20 = com.urbanairship.util.DateUtils.parseIso8601(r6)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r6 = "last_updated"
                com.urbanairship.json.JsonValue r8 = r0.get(r6)     // Catch:{ JsonException -> 0x05c9 }
                if (r8 == 0) goto L_0x04d9
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x03f6
                java.lang.String r1 = r8.optString()     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x03f6:
                java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x040e
                boolean r1 = r8.getBoolean(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x040e:
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x0427
                r12 = 0
                long r1 = r8.getLong(r12)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x0427:
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x05c9 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x05c9 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r11, r12)     // Catch:{ JsonException -> 0x05c9 }
                if (r12 == 0) goto L_0x0440
                r12 = 0
                double r1 = r8.getDouble(r12)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Double r1 = java.lang.Double.valueOf(r1)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x0440:
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r11, r1)     // Catch:{ JsonException -> 0x05c9 }
                if (r1 == 0) goto L_0x0455
                int r1 = r8.getInt(r15)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x0455:
                java.lang.Class<com.urbanairship.json.JsonList> r1 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r11, r1)     // Catch:{ JsonException -> 0x05c9 }
                if (r1 == 0) goto L_0x0468
                com.urbanairship.json.JsonList r1 = r8.optList()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x0468:
                java.lang.Class<com.urbanairship.json.JsonMap> r1 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r11, r1)     // Catch:{ JsonException -> 0x05c9 }
                if (r1 == 0) goto L_0x047b
                com.urbanairship.json.JsonMap r1 = r8.optMap()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
                goto L_0x048d
            L_0x047b:
                java.lang.Class<com.urbanairship.json.JsonValue> r1 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r1 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x05c9 }
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r11, r1)     // Catch:{ JsonException -> 0x05c9 }
                if (r1 == 0) goto L_0x04b5
                com.urbanairship.json.JsonValue r1 = r8.toJsonValue()     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x048d:
                long r22 = com.urbanairship.util.DateUtils.parseIso8601(r1)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r1 = "reporting_metadata"
                com.urbanairship.json.JsonValue r1 = r5.require(r1)     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonMap r24 = r1.optMap()     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.experiment.TimeCriteria$Companion r1 = com.urbanairship.experiment.TimeCriteria.Companion     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = "time_criteria"
                com.urbanairship.json.JsonValue r2 = r5.opt(r2)     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.json.JsonMap r2 = r2.optMap()     // Catch:{ JsonException -> 0x05c9 }
                com.urbanairship.experiment.TimeCriteria r27 = r1.fromJson(r2)     // Catch:{ JsonException -> 0x05c9 }
                r16 = r4
                r17 = r3
                r26 = r7
                r16.<init>(r17, r18, r19, r20, r22, r24, r25, r26, r27)     // Catch:{ JsonException -> 0x05c9 }
                return r4
            L_0x04b5:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r3.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r10)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r9)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r2 = 39
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r3.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x04d9:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r2.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r11)     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x04f3:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r3.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r10)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r9)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r2 = 39
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r3.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0517:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r2.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r11)     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0531:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0537:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r3.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r10)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r9)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r2 = 39
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r3.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x055b:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r2.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r11)     // Catch:{ JsonException -> 0x05c9 }
                r2.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r3 = 39
                r2.append(r3)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x0575:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x057b:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r3.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r10)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r9)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r4)     // Catch:{ JsonException -> 0x05c9 }
                r2 = 39
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r3.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x059f:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r3)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x05a5:
                com.urbanairship.json.JsonException r1 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x05c9 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x05c9 }
                r3.<init>()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r10)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r2.getSimpleName()     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r9)     // Catch:{ JsonException -> 0x05c9 }
                r3.append(r6)     // Catch:{ JsonException -> 0x05c9 }
                r2 = 39
                r3.append(r2)     // Catch:{ JsonException -> 0x05c9 }
                java.lang.String r2 = r3.toString()     // Catch:{ JsonException -> 0x05c9 }
                r1.<init>(r2)     // Catch:{ JsonException -> 0x05c9 }
                throw r1     // Catch:{ JsonException -> 0x05c9 }
            L_0x05c9:
                com.urbanairship.experiment.Experiment$Companion$a r1 = new com.urbanairship.experiment.Experiment$Companion$a
                r1.<init>(r0)
                r0 = 1
                r2 = 0
                com.urbanairship.UALog.e$default(r2, r1, r0, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.experiment.Experiment.Companion.fromJson$urbanairship_core_release(com.urbanairship.json.JsonMap):com.urbanairship.experiment.Experiment");
        }
    }

    public Experiment(@NotNull String str, @NotNull ExperimentType experimentType, @NotNull ResolutionType resolutionType, long j10, long j11, @NotNull JsonMap jsonMap, @NotNull AudienceSelector audienceSelector, @NotNull List<MessageCriteria> list, TimeCriteria timeCriteria) {
        this.f37238a = str;
        this.f37239b = experimentType;
        this.f37240c = resolutionType;
        this.f37241d = j10;
        this.f37242e = j11;
        this.f37243f = jsonMap;
        this.f37244g = audienceSelector;
        this.f37245h = list;
        this.f37246i = timeCriteria;
    }

    public static /* synthetic */ Experiment copy$default(Experiment experiment, String str, ExperimentType experimentType, ResolutionType resolutionType, long j10, long j11, JsonMap jsonMap, AudienceSelector audienceSelector, List list, TimeCriteria timeCriteria, int i10, Object obj) {
        Experiment experiment2 = experiment;
        int i11 = i10;
        return experiment.copy((i11 & 1) != 0 ? experiment2.f37238a : str, (i11 & 2) != 0 ? experiment2.f37239b : experimentType, (i11 & 4) != 0 ? experiment2.f37240c : resolutionType, (i11 & 8) != 0 ? experiment2.f37241d : j10, (i11 & 16) != 0 ? experiment2.f37242e : j11, (i11 & 32) != 0 ? experiment2.f37243f : jsonMap, (i11 & 64) != 0 ? experiment2.f37244g : audienceSelector, (i11 & 128) != 0 ? experiment2.f37245h : list, (i11 & 256) != 0 ? experiment2.f37246i : timeCriteria);
    }

    @NotNull
    public final String component1() {
        return this.f37238a;
    }

    @NotNull
    public final ExperimentType component2() {
        return this.f37239b;
    }

    @NotNull
    public final ResolutionType component3() {
        return this.f37240c;
    }

    public final long component4() {
        return this.f37241d;
    }

    public final long component5() {
        return this.f37242e;
    }

    @NotNull
    public final JsonMap component6() {
        return this.f37243f;
    }

    @NotNull
    public final AudienceSelector component7() {
        return this.f37244g;
    }

    @NotNull
    public final List<MessageCriteria> component8() {
        return this.f37245h;
    }

    public final TimeCriteria component9() {
        return this.f37246i;
    }

    @NotNull
    public final Experiment copy(@NotNull String str, @NotNull ExperimentType experimentType, @NotNull ResolutionType resolutionType, long j10, long j11, @NotNull JsonMap jsonMap, @NotNull AudienceSelector audienceSelector, @NotNull List<MessageCriteria> list, TimeCriteria timeCriteria) {
        return new Experiment(str, experimentType, resolutionType, j10, j11, jsonMap, audienceSelector, list, timeCriteria);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Experiment)) {
            return false;
        }
        Experiment experiment = (Experiment) obj;
        return Intrinsics.a(this.f37238a, experiment.f37238a) && this.f37239b == experiment.f37239b && this.f37240c == experiment.f37240c && this.f37241d == experiment.f37241d && this.f37242e == experiment.f37242e && Intrinsics.a(this.f37243f, experiment.f37243f) && Intrinsics.a(this.f37244g, experiment.f37244g) && Intrinsics.a(this.f37245h, experiment.f37245h) && Intrinsics.a(this.f37246i, experiment.f37246i);
    }

    @NotNull
    public final AudienceSelector getAudience() {
        return this.f37244g;
    }

    public final long getCreated() {
        return this.f37241d;
    }

    @NotNull
    public final List<MessageCriteria> getExclusions() {
        return this.f37245h;
    }

    @NotNull
    public final String getId() {
        return this.f37238a;
    }

    public final long getLastUpdated() {
        return this.f37242e;
    }

    @NotNull
    public final JsonMap getReportingMetadata() {
        return this.f37243f;
    }

    @NotNull
    public final ResolutionType getResolutionType() {
        return this.f37240c;
    }

    public final TimeCriteria getTimeCriteria() {
        return this.f37246i;
    }

    @NotNull
    public final ExperimentType getType() {
        return this.f37239b;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.f37238a.hashCode() * 31) + this.f37239b.hashCode()) * 31) + this.f37240c.hashCode()) * 31) + d.a(this.f37241d)) * 31) + d.a(this.f37242e)) * 31) + this.f37243f.hashCode()) * 31) + this.f37244g.hashCode()) * 31) + this.f37245h.hashCode()) * 31;
        TimeCriteria timeCriteria = this.f37246i;
        return hashCode + (timeCriteria == null ? 0 : timeCriteria.hashCode());
    }

    public final boolean isActive(long j10) {
        TimeCriteria timeCriteria = this.f37246i;
        if (timeCriteria != null) {
            return timeCriteria.meets(j10);
        }
        return true;
    }

    @NotNull
    public String toString() {
        return "Experiment(id=" + this.f37238a + ", type=" + this.f37239b + ", resolutionType=" + this.f37240c + ", created=" + this.f37241d + ", lastUpdated=" + this.f37242e + ", reportingMetadata=" + this.f37243f + ", audience=" + this.f37244g + ", exclusions=" + this.f37245h + ", timeCriteria=" + this.f37246i + ')';
    }
}
