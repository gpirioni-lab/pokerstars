package com.urbanairship.remotedata;

import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DateUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\"B\u001b\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002JK\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00040\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataApiClient;", "", "Lcom/urbanairship/json/JsonValue;", "json", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "c", "", "responseBody", "", "d", "Landroid/net/Uri;", "remoteDataUrl", "Lcom/urbanairship/http/RequestAuth;", "auth", "lastModified", "Lkotlin/Function1;", "remoteDataInfoFactory", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "fetch$urbanairship_core_release", "(Landroid/net/Uri;Lcom/urbanairship/http/RequestAuth;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fetch", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "Result", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteDataApiClient {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f37932a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f37933b;

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J#\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataApiClient$Result;", "", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "component1", "", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "component2", "remoteDataInfo", "payloads", "copy", "", "toString", "", "hashCode", "other", "", "equals", "a", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "getRemoteDataInfo", "()Lcom/urbanairship/remotedata/RemoteDataInfo;", "b", "Ljava/util/Set;", "getPayloads", "()Ljava/util/Set;", "<init>", "(Lcom/urbanairship/remotedata/RemoteDataInfo;Ljava/util/Set;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Result {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final RemoteDataInfo f37934a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Set<RemoteDataPayload> f37935b;

        public Result(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Set<RemoteDataPayload> set) {
            this.f37934a = remoteDataInfo;
            this.f37935b = set;
        }

        public static /* synthetic */ Result copy$default(Result result, RemoteDataInfo remoteDataInfo, Set<RemoteDataPayload> set, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                remoteDataInfo = result.f37934a;
            }
            if ((i10 & 2) != 0) {
                set = result.f37935b;
            }
            return result.copy(remoteDataInfo, set);
        }

        @NotNull
        public final RemoteDataInfo component1() {
            return this.f37934a;
        }

        @NotNull
        public final Set<RemoteDataPayload> component2() {
            return this.f37935b;
        }

        @NotNull
        public final Result copy(@NotNull RemoteDataInfo remoteDataInfo, @NotNull Set<RemoteDataPayload> set) {
            return new Result(remoteDataInfo, set);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return Intrinsics.a(this.f37934a, result.f37934a) && Intrinsics.a(this.f37935b, result.f37935b);
        }

        @NotNull
        public final Set<RemoteDataPayload> getPayloads() {
            return this.f37935b;
        }

        @NotNull
        public final RemoteDataInfo getRemoteDataInfo() {
            return this.f37934a;
        }

        public int hashCode() {
            return (this.f37934a.hashCode() * 31) + this.f37935b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(remoteDataInfo=" + this.f37934a + ", payloads=" + this.f37935b + ')';
        }
    }

    public RemoteDataApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig) {
        this(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null);
    }

    public RemoteDataApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession) {
        this.f37932a = airshipRuntimeConfig;
        this.f37933b = suspendingRequestSession;
    }

    /* access modifiers changed from: private */
    public static final Result b(Function1 function1, RemoteDataApiClient remoteDataApiClient, int i10, Map map, String str) {
        if (i10 != 200) {
            return null;
        }
        RemoteDataInfo remoteDataInfo = (RemoteDataInfo) function1.invoke(map.get(HttpHeaders.LAST_MODIFIED));
        return new Result(remoteDataInfo, remoteDataApiClient.d(str, remoteDataInfo));
    }

    private final RemoteDataPayload c(JsonValue jsonValue, RemoteDataInfo remoteDataInfo) throws JsonException {
        String str;
        String str2;
        JsonMap jsonMap;
        Class<Integer> cls = Integer.class;
        Class<String> cls2 = String.class;
        JsonMap requireMap = jsonValue.requireMap();
        JsonValue jsonValue2 = requireMap.get(SessionDescription.ATTR_TYPE);
        if (jsonValue2 != null) {
            d b10 = n0.b(cls2);
            if (Intrinsics.a(b10, n0.b(cls2))) {
                str = jsonValue2.optString();
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                str = (String) Boolean.valueOf(jsonValue2.getBoolean(false));
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                str = (String) Long.valueOf(jsonValue2.getLong(0));
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                str = (String) Double.valueOf(jsonValue2.getDouble(0.0d));
            } else if (Intrinsics.a(b10, n0.b(cls))) {
                str = (String) Integer.valueOf(jsonValue2.getInt(0));
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                JsonList optList = jsonValue2.optList();
                if (optList != null) {
                    str = (String) optList;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                JsonMap optMap = jsonValue2.optMap();
                if (optMap != null) {
                    str = (String) optMap;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                JsonValue jsonValue3 = jsonValue2.toJsonValue();
                if (jsonValue3 != null) {
                    str = (String) jsonValue3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                throw new JsonException("Invalid type '" + cls2.getSimpleName() + "' for field '" + SessionDescription.ATTR_TYPE + '\'');
            }
            String str3 = str;
            JsonValue jsonValue4 = requireMap.get("timestamp");
            if (jsonValue4 != null) {
                d b11 = n0.b(cls2);
                if (Intrinsics.a(b11, n0.b(cls2))) {
                    str2 = jsonValue4.optString();
                    if (str2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b11, n0.b(Boolean.TYPE))) {
                    str2 = (String) Boolean.valueOf(jsonValue4.getBoolean(false));
                } else if (Intrinsics.a(b11, n0.b(Long.TYPE))) {
                    str2 = (String) Long.valueOf(jsonValue4.getLong(0));
                } else if (Intrinsics.a(b11, n0.b(Double.TYPE))) {
                    str2 = (String) Double.valueOf(jsonValue4.getDouble(0.0d));
                } else if (Intrinsics.a(b11, n0.b(cls))) {
                    str2 = (String) Integer.valueOf(jsonValue4.getInt(0));
                } else if (Intrinsics.a(b11, n0.b(JsonList.class))) {
                    JsonList optList2 = jsonValue4.optList();
                    if (optList2 != null) {
                        str2 = (String) optList2;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b11, n0.b(JsonMap.class))) {
                    JsonMap optMap2 = jsonValue4.optMap();
                    if (optMap2 != null) {
                        str2 = (String) optMap2;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.a(b11, n0.b(JsonValue.class))) {
                    JsonValue jsonValue5 = jsonValue4.toJsonValue();
                    if (jsonValue5 != null) {
                        str2 = (String) jsonValue5;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    throw new JsonException("Invalid type '" + cls2.getSimpleName() + "' for field '" + "timestamp" + '\'');
                }
                try {
                    long parseIso8601 = DateUtils.parseIso8601(str2);
                    JsonValue jsonValue6 = requireMap.get("data");
                    if (jsonValue6 == null) {
                        jsonMap = null;
                    } else {
                        d b12 = n0.b(JsonMap.class);
                        if (Intrinsics.a(b12, n0.b(cls2))) {
                            String optString = jsonValue6.optString();
                            if (optString != null) {
                                jsonMap = (JsonMap) optString;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else if (Intrinsics.a(b12, n0.b(Boolean.TYPE))) {
                            jsonMap = (JsonMap) Boolean.valueOf(jsonValue6.getBoolean(false));
                        } else if (Intrinsics.a(b12, n0.b(Long.TYPE))) {
                            jsonMap = (JsonMap) Long.valueOf(jsonValue6.getLong(0));
                        } else if (Intrinsics.a(b12, n0.b(Double.TYPE))) {
                            jsonMap = (JsonMap) Double.valueOf(jsonValue6.getDouble(0.0d));
                        } else if (Intrinsics.a(b12, n0.b(cls))) {
                            jsonMap = (JsonMap) Integer.valueOf(jsonValue6.getInt(0));
                        } else if (Intrinsics.a(b12, n0.b(JsonList.class))) {
                            JsonList optList3 = jsonValue6.optList();
                            if (optList3 != null) {
                                jsonMap = (JsonMap) optList3;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else if (Intrinsics.a(b12, n0.b(JsonMap.class))) {
                            jsonMap = jsonValue6.optMap();
                            if (jsonMap == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else if (Intrinsics.a(b12, n0.b(JsonValue.class))) {
                            JsonValue jsonValue7 = jsonValue6.toJsonValue();
                            if (jsonValue7 != null) {
                                jsonMap = (JsonMap) jsonValue7;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field '" + "data" + '\'');
                        }
                    }
                    if (jsonMap == null) {
                        jsonMap = JsonMap.EMPTY_MAP;
                    }
                    return new RemoteDataPayload(str3, parseIso8601, jsonMap, remoteDataInfo);
                } catch (Exception e10) {
                    throw new JsonException("Invalid timestamp " + str2, e10);
                }
            } else {
                throw new JsonException("Missing required field: '" + "timestamp" + '\'');
            }
        } else {
            throw new JsonException("Missing required field: '" + SessionDescription.ATTR_TYPE + '\'');
        }
    }

    private final Set<RemoteDataPayload> d(String str, RemoteDataInfo remoteDataInfo) throws JsonException {
        if (str == null) {
            return t0.e();
        }
        JsonList<JsonValue> optList = JsonValue.parseString(str).optMap().opt("payloads").optList();
        ArrayList arrayList = new ArrayList(s.u(optList, 10));
        for (JsonValue c10 : optList) {
            arrayList.add(c(c10, remoteDataInfo));
        }
        return z.X0(arrayList);
    }

    public final Object fetch$urbanairship_core_release(Uri uri, @NotNull RequestAuth requestAuth, String str, @NotNull Function1<? super String, RemoteDataInfo> function1, @NotNull kotlin.coroutines.d<? super RequestResult<Result>> dVar) {
        String str2 = str;
        Map m10 = n0.m(y.a("X-UA-Appkey", this.f37932a.getConfigOptions().appKey));
        if (str2 != null) {
            m10.put(HttpHeaders.IF_MODIFIED_SINCE, str2);
        }
        return this.f37933b.execute(new Request(uri, FirebasePerformance.HttpMethod.GET, requestAuth, (RequestBody) null, m10, false, 32, (DefaultConstructorMarker) null), new xi.d(function1, this), dVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteDataApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }
}
