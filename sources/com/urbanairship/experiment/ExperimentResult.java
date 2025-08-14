package com.urbanairship.experiment;

import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB7\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/urbanairship/experiment/ExperimentResult;", "Lcom/urbanairship/json/JsonSerializable;", "Lcom/urbanairship/json/JsonValue;", "evaluatedExperimentsDataAsJsonValue", "toJsonValue", "", "a", "Ljava/lang/String;", "getChannelId", "()Ljava/lang/String;", "channelId", "b", "getContactId", "contactId", "c", "getMatchedExperimentId", "matchedExperimentId", "", "d", "Z", "isMatching", "()Z", "", "Lcom/urbanairship/json/JsonMap;", "e", "Ljava/util/List;", "getAllEvaluatedExperimentsMetadata", "()Ljava/util/List;", "allEvaluatedExperimentsMetadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ExperimentResult implements JsonSerializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37279a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f37280b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37281c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f37282d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<JsonMap> f37283e;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/urbanairship/experiment/ExperimentResult$Companion;", "", "()V", "KEY_CHANNEL_ID", "", "KEY_CONTACT_ID", "KEY_IS_MATCHING", "KEY_MATCHED_EXPERIMENT_ID", "KEY_REPORTING_METADATA", "fromJson", "Lcom/urbanairship/experiment/ExperimentResult;", "json", "Lcom/urbanairship/json/JsonMap;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f37284l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Failed to parse ExperimentResult";
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:121:0x02a4 A[Catch:{ JsonException -> 0x0468 }] */
        /* JADX WARNING: Removed duplicated region for block: B:167:0x03a1 A[Catch:{ JsonException -> 0x0468 }] */
        /* JADX WARNING: Removed duplicated region for block: B:175:0x0409 A[Catch:{ JsonException -> 0x0468 }] */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x011d A[Catch:{ JsonException -> 0x0468 }] */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x01ed A[Catch:{ JsonException -> 0x0468 }] */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x01f0 A[Catch:{ JsonException -> 0x0468 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.urbanairship.experiment.ExperimentResult fromJson(@org.jetbrains.annotations.NotNull com.urbanairship.json.JsonMap r18) {
            /*
                r17 = this;
                r0 = r18
                java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
                java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                java.lang.String r5 = "allEvaluatedExperimentsMetadata"
                com.urbanairship.json.JsonValue r5 = r0.require(r5)     // Catch:{ JsonException -> 0x0468 }
                com.urbanairship.json.JsonList r5 = r5.optList()     // Catch:{ JsonException -> 0x0468 }
                java.util.List r5 = r5.getList()     // Catch:{ JsonException -> 0x0468 }
                java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0468 }
                r6 = 10
                int r6 = kotlin.collections.s.u(r5, r6)     // Catch:{ JsonException -> 0x0468 }
                r11.<init>(r6)     // Catch:{ JsonException -> 0x0468 }
                java.util.Iterator r5 = r5.iterator()     // Catch:{ JsonException -> 0x0468 }
            L_0x0025:
                boolean r6 = r5.hasNext()     // Catch:{ JsonException -> 0x0468 }
                if (r6 == 0) goto L_0x0039
                java.lang.Object r6 = r5.next()     // Catch:{ JsonException -> 0x0468 }
                com.urbanairship.json.JsonValue r6 = (com.urbanairship.json.JsonValue) r6     // Catch:{ JsonException -> 0x0468 }
                com.urbanairship.json.JsonMap r6 = r6.optMap()     // Catch:{ JsonException -> 0x0468 }
                r11.add(r6)     // Catch:{ JsonException -> 0x0468 }
                goto L_0x0025
            L_0x0039:
                com.urbanairship.experiment.ExperimentResult r5 = new com.urbanairship.experiment.ExperimentResult     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r6 = "channelId"
                com.urbanairship.json.JsonValue r7 = r0.get(r6)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r8 = "Missing required field: '"
                if (r7 == 0) goto L_0x044e
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r10, r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r13 = "' for field '"
                java.lang.String r14 = "Invalid type '"
                r16 = r5
                r4 = 0
                r15 = 0
                java.lang.String r9 = "null cannot be cast to non-null type kotlin.String"
                if (r12 == 0) goto L_0x006d
                java.lang.String r6 = r7.optString()     // Catch:{ JsonException -> 0x0468 }
                if (r6 == 0) goto L_0x0067
            L_0x0064:
                r7 = r6
                goto L_0x0115
            L_0x0067:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x006d:
                java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r10, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0084
                boolean r6 = r7.getBoolean(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x0468 }
                goto L_0x0064
            L_0x0084:
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r10, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x009b
                long r6 = r7.getLong(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ JsonException -> 0x0468 }
                goto L_0x0064
            L_0x009b:
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r10, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x00b5
                r4 = 0
                double r6 = r7.getDouble(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Double r4 = java.lang.Double.valueOf(r6)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
            L_0x00b3:
                r7 = r4
                goto L_0x0115
            L_0x00b5:
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r10, r4)     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x00ca
                int r4 = r7.getInt(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x00b3
            L_0x00ca:
                java.lang.Class<com.urbanairship.json.JsonList> r4 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)     // Catch:{ JsonException -> 0x0468 }
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r10, r4)     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x00e5
                com.urbanairship.json.JsonList r4 = r7.optList()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x00df
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x00b3
            L_0x00df:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x00e5:
                java.lang.Class<com.urbanairship.json.JsonMap> r4 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)     // Catch:{ JsonException -> 0x0468 }
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r10, r4)     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x0100
                com.urbanairship.json.JsonMap r4 = r7.optMap()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x00fa
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x00b3
            L_0x00fa:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0100:
                java.lang.Class<com.urbanairship.json.JsonValue> r4 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r4)     // Catch:{ JsonException -> 0x0468 }
                boolean r4 = kotlin.jvm.internal.Intrinsics.a(r10, r4)     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x0429
                com.urbanairship.json.JsonValue r4 = r7.toJsonValue()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x0423
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x00b3
            L_0x0115:
                java.lang.String r4 = "contactId"
                com.urbanairship.json.JsonValue r5 = r0.get(r4)     // Catch:{ JsonException -> 0x0468 }
                if (r5 == 0) goto L_0x0409
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r6, r10)     // Catch:{ JsonException -> 0x0468 }
                if (r10 == 0) goto L_0x013a
                java.lang.String r4 = r5.optString()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x0134
            L_0x0131:
                r10 = r13
                goto L_0x01e5
            L_0x0134:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x013a:
                java.lang.Class r10 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)     // Catch:{ JsonException -> 0x0468 }
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r6, r10)     // Catch:{ JsonException -> 0x0468 }
                if (r10 == 0) goto L_0x0151
                boolean r4 = r5.getBoolean(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x0131
            L_0x0151:
                java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r10 = kotlin.jvm.internal.n0.b(r10)     // Catch:{ JsonException -> 0x0468 }
                boolean r10 = kotlin.jvm.internal.Intrinsics.a(r6, r10)     // Catch:{ JsonException -> 0x0468 }
                if (r10 == 0) goto L_0x016c
                r10 = r13
                r12 = 0
                long r4 = r5.getLong(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x01e5
            L_0x016c:
                r10 = r13
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r6, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0186
                r12 = 0
                double r4 = r5.getDouble(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Double r4 = java.lang.Double.valueOf(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x01e5
            L_0x0186:
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r6, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x019b
                int r4 = r5.getInt(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x01e5
            L_0x019b:
                java.lang.Class<com.urbanairship.json.JsonList> r12 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r6, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x01b6
                com.urbanairship.json.JsonList r4 = r5.optList()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x01b0
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x01e5
            L_0x01b0:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x01b6:
                java.lang.Class<com.urbanairship.json.JsonMap> r12 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r6, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x01d1
                com.urbanairship.json.JsonMap r4 = r5.optMap()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x01cb
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
                goto L_0x01e5
            L_0x01cb:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x01d1:
                java.lang.Class<com.urbanairship.json.JsonValue> r12 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r6 == 0) goto L_0x03e5
                com.urbanairship.json.JsonValue r4 = r5.toJsonValue()     // Catch:{ JsonException -> 0x0468 }
                if (r4 == 0) goto L_0x03df
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ JsonException -> 0x0468 }
            L_0x01e5:
                java.lang.String r5 = "matchedExperimentId"
                com.urbanairship.json.JsonValue r6 = r0.get(r5)     // Catch:{ JsonException -> 0x0468 }
                if (r6 != 0) goto L_0x01f0
                r9 = 0
                goto L_0x029c
            L_0x01f0:
                kotlin.reflect.d r9 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0204
                java.lang.String r5 = r6.optString()     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x0204:
                java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x021c
                boolean r5 = r6.getBoolean(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x021c:
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0235
                r12 = 0
                long r5 = r6.getLong(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x0235:
                java.lang.Class r12 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x024e
                r12 = 0
                double r5 = r6.getDouble(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x024e:
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0263
                int r5 = r6.getInt(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x0263:
                java.lang.Class<com.urbanairship.json.JsonList> r12 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0276
                com.urbanairship.json.JsonList r5 = r6.optList()     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x0276:
                java.lang.Class<com.urbanairship.json.JsonMap> r12 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r12 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r12 == 0) goto L_0x0289
                com.urbanairship.json.JsonMap r5 = r6.optMap()     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
                goto L_0x029b
            L_0x0289:
                java.lang.Class<com.urbanairship.json.JsonValue> r12 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r12 = kotlin.jvm.internal.n0.b(r12)     // Catch:{ JsonException -> 0x0468 }
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r12)     // Catch:{ JsonException -> 0x0468 }
                if (r9 == 0) goto L_0x03bb
                com.urbanairship.json.JsonValue r5 = r6.toJsonValue()     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ JsonException -> 0x0468 }
            L_0x029b:
                r9 = r5
            L_0x029c:
                java.lang.String r5 = "isMatching"
                com.urbanairship.json.JsonValue r0 = r0.get(r5)     // Catch:{ JsonException -> 0x0468 }
                if (r0 == 0) goto L_0x03a1
                kotlin.reflect.d r6 = kotlin.jvm.internal.n0.b(r1)     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r6, r3)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r8 = "null cannot be cast to non-null type kotlin.Boolean"
                if (r3 == 0) goto L_0x02c4
                java.lang.String r0 = r0.optString()     // Catch:{ JsonException -> 0x0468 }
                if (r0 == 0) goto L_0x02be
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x02be:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r8)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x02c4:
                java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r6, r3)     // Catch:{ JsonException -> 0x0468 }
                if (r3 == 0) goto L_0x02da
                boolean r0 = r0.getBoolean(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x02da:
                java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r6, r3)     // Catch:{ JsonException -> 0x0468 }
                if (r3 == 0) goto L_0x02f4
                r12 = 0
                long r0 = r0.getLong(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x02f4:
                java.lang.Class r3 = java.lang.Double.TYPE     // Catch:{ JsonException -> 0x0468 }
                kotlin.reflect.d r3 = kotlin.jvm.internal.n0.b(r3)     // Catch:{ JsonException -> 0x0468 }
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r6, r3)     // Catch:{ JsonException -> 0x0468 }
                if (r3 == 0) goto L_0x030d
                r12 = 0
                double r0 = r0.getDouble(r12)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x030d:
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r6, r2)     // Catch:{ JsonException -> 0x0468 }
                if (r2 == 0) goto L_0x0322
                int r0 = r0.getInt(r15)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ JsonException -> 0x0468 }
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x0322:
                java.lang.Class<com.urbanairship.json.JsonList> r2 = com.urbanairship.json.JsonList.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r6, r2)     // Catch:{ JsonException -> 0x0468 }
                if (r2 == 0) goto L_0x033d
                com.urbanairship.json.JsonList r0 = r0.optList()     // Catch:{ JsonException -> 0x0468 }
                if (r0 == 0) goto L_0x0337
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x0337:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r8)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x033d:
                java.lang.Class<com.urbanairship.json.JsonMap> r2 = com.urbanairship.json.JsonMap.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r6, r2)     // Catch:{ JsonException -> 0x0468 }
                if (r2 == 0) goto L_0x0358
                com.urbanairship.json.JsonMap r0 = r0.optMap()     // Catch:{ JsonException -> 0x0468 }
                if (r0 == 0) goto L_0x0352
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
                goto L_0x036c
            L_0x0352:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r8)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0358:
                java.lang.Class<com.urbanairship.json.JsonValue> r2 = com.urbanairship.json.JsonValue.class
                kotlin.reflect.d r2 = kotlin.jvm.internal.n0.b(r2)     // Catch:{ JsonException -> 0x0468 }
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r6, r2)     // Catch:{ JsonException -> 0x0468 }
                if (r2 == 0) goto L_0x037d
                com.urbanairship.json.JsonValue r0 = r0.toJsonValue()     // Catch:{ JsonException -> 0x0468 }
                if (r0 == 0) goto L_0x0377
                java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ JsonException -> 0x0468 }
            L_0x036c:
                boolean r10 = r0.booleanValue()     // Catch:{ JsonException -> 0x0468 }
                r6 = r16
                r8 = r4
                r6.<init>(r7, r8, r9, r10, r11)     // Catch:{ JsonException -> 0x0468 }
                return r16
            L_0x0377:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r8)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x037d:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r2.<init>()     // Catch:{ JsonException -> 0x0468 }
                r2.append(r14)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.getSimpleName()     // Catch:{ JsonException -> 0x0468 }
                r2.append(r1)     // Catch:{ JsonException -> 0x0468 }
                r2.append(r10)     // Catch:{ JsonException -> 0x0468 }
                r2.append(r5)     // Catch:{ JsonException -> 0x0468 }
                r1 = 39
                r2.append(r1)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r2.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x03a1:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r8)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r5)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x03bb:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r14)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r2 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r10)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r5)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x03df:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x03e5:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r14)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r2 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r10)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r4)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0409:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r8)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r4)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0423:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r9)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0429:
                r10 = r13
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r14)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r2 = r3.getSimpleName()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r10)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r6)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x044e:
                com.urbanairship.json.JsonException r0 = new com.urbanairship.json.JsonException     // Catch:{ JsonException -> 0x0468 }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JsonException -> 0x0468 }
                r1.<init>()     // Catch:{ JsonException -> 0x0468 }
                r1.append(r8)     // Catch:{ JsonException -> 0x0468 }
                r1.append(r6)     // Catch:{ JsonException -> 0x0468 }
                r2 = 39
                r1.append(r2)     // Catch:{ JsonException -> 0x0468 }
                java.lang.String r1 = r1.toString()     // Catch:{ JsonException -> 0x0468 }
                r0.<init>(r1)     // Catch:{ JsonException -> 0x0468 }
                throw r0     // Catch:{ JsonException -> 0x0468 }
            L_0x0468:
                r0 = move-exception
                com.urbanairship.experiment.ExperimentResult$Companion$a r1 = com.urbanairship.experiment.ExperimentResult.Companion.a.f37284l
                com.urbanairship.UALog.e((java.lang.Throwable) r0, (kotlin.jvm.functions.Function0<java.lang.String>) r1)
                r1 = 0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.experiment.ExperimentResult.Companion.fromJson(com.urbanairship.json.JsonMap):com.urbanairship.experiment.ExperimentResult");
        }
    }

    public ExperimentResult(@NotNull String str, @NotNull String str2, String str3, boolean z10, @NotNull List<? extends JsonMap> list) {
        this.f37279a = str;
        this.f37280b = str2;
        this.f37281c = str3;
        this.f37282d = z10;
        this.f37283e = list;
    }

    @NotNull
    public final JsonValue evaluatedExperimentsDataAsJsonValue() {
        List<JsonMap> list = this.f37283e;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (JsonMap jsonValue : list) {
            arrayList.add(jsonValue.toJsonValue());
        }
        return new JsonList(arrayList).toJsonValue();
    }

    @NotNull
    public final List<JsonMap> getAllEvaluatedExperimentsMetadata() {
        return this.f37283e;
    }

    @NotNull
    public final String getChannelId() {
        return this.f37279a;
    }

    @NotNull
    public final String getContactId() {
        return this.f37280b;
    }

    public final String getMatchedExperimentId() {
        return this.f37281c;
    }

    public final boolean isMatching() {
        return this.f37282d;
    }

    @NotNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("channelId", this.f37279a).put("contactId", this.f37280b).put("matchedExperimentId", this.f37281c).put("isMatching", this.f37282d).put("allEvaluatedExperimentsMetadata", (JsonSerializable) evaluatedExperimentsDataAsJsonValue()).build().toJsonValue();
    }
}
