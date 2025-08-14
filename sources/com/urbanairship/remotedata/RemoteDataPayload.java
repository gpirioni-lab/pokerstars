package com.urbanairship.remotedata;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.urbanairship.json.JsonMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u0000 '2\u00020\u0001:\u0001'B+\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataPayload;", "", "", "component1", "", "component2", "Lcom/urbanairship/json/JsonMap;", "component3", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "component4", "type", "timestamp", "data", "remoteDataInfo", "copy", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "b", "J", "getTimestamp", "()J", "c", "Lcom/urbanairship/json/JsonMap;", "getData", "()Lcom/urbanairship/json/JsonMap;", "d", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "getRemoteDataInfo", "()Lcom/urbanairship/remotedata/RemoteDataInfo;", "<init>", "(Ljava/lang/String;JLcom/urbanairship/json/JsonMap;Lcom/urbanairship/remotedata/RemoteDataInfo;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteDataPayload {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37940a;

    /* renamed from: b  reason: collision with root package name */
    private final long f37941b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final JsonMap f37942c;

    /* renamed from: d  reason: collision with root package name */
    private final RemoteDataInfo f37943d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataPayload$Companion;", "", "()V", "emptyPayload", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "type", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RemoteDataPayload emptyPayload(@NotNull String str) {
            return new RemoteDataPayload(str, 0, JsonMap.EMPTY_MAP, (RemoteDataInfo) null);
        }
    }

    public RemoteDataPayload(@NotNull String str, long j10, @NotNull JsonMap jsonMap, RemoteDataInfo remoteDataInfo) {
        this.f37940a = str;
        this.f37941b = j10;
        this.f37942c = jsonMap;
        this.f37943d = remoteDataInfo;
    }

    public static /* synthetic */ RemoteDataPayload copy$default(RemoteDataPayload remoteDataPayload, String str, long j10, JsonMap jsonMap, RemoteDataInfo remoteDataInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remoteDataPayload.f37940a;
        }
        if ((i10 & 2) != 0) {
            j10 = remoteDataPayload.f37941b;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            jsonMap = remoteDataPayload.f37942c;
        }
        JsonMap jsonMap2 = jsonMap;
        if ((i10 & 8) != 0) {
            remoteDataInfo = remoteDataPayload.f37943d;
        }
        return remoteDataPayload.copy(str, j11, jsonMap2, remoteDataInfo);
    }

    @NotNull
    public static final RemoteDataPayload emptyPayload(@NotNull String str) {
        return Companion.emptyPayload(str);
    }

    @NotNull
    public final String component1() {
        return this.f37940a;
    }

    public final long component2() {
        return this.f37941b;
    }

    @NotNull
    public final JsonMap component3() {
        return this.f37942c;
    }

    public final RemoteDataInfo component4() {
        return this.f37943d;
    }

    @NotNull
    public final RemoteDataPayload copy(@NotNull String str, long j10, @NotNull JsonMap jsonMap, RemoteDataInfo remoteDataInfo) {
        return new RemoteDataPayload(str, j10, jsonMap, remoteDataInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteDataPayload)) {
            return false;
        }
        RemoteDataPayload remoteDataPayload = (RemoteDataPayload) obj;
        return Intrinsics.a(this.f37940a, remoteDataPayload.f37940a) && this.f37941b == remoteDataPayload.f37941b && Intrinsics.a(this.f37942c, remoteDataPayload.f37942c) && Intrinsics.a(this.f37943d, remoteDataPayload.f37943d);
    }

    @NotNull
    public final JsonMap getData() {
        return this.f37942c;
    }

    public final RemoteDataInfo getRemoteDataInfo() {
        return this.f37943d;
    }

    public final long getTimestamp() {
        return this.f37941b;
    }

    @NotNull
    public final String getType() {
        return this.f37940a;
    }

    public int hashCode() {
        int hashCode = ((((this.f37940a.hashCode() * 31) + d.a(this.f37941b)) * 31) + this.f37942c.hashCode()) * 31;
        RemoteDataInfo remoteDataInfo = this.f37943d;
        return hashCode + (remoteDataInfo == null ? 0 : remoteDataInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "RemoteDataPayload(type=" + this.f37940a + ", timestamp=" + this.f37941b + ", data=" + this.f37942c + ", remoteDataInfo=" + this.f37943d + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RemoteDataPayload(String str, long j10, JsonMap jsonMap, RemoteDataInfo remoteDataInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, jsonMap, (i10 & 8) != 0 ? null : remoteDataInfo);
    }
}
