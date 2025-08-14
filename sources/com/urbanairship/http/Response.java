package com.urbanairship.http;

import android.net.Uri;
import com.urbanairship.UALog;
import com.urbanairship.util.Clock;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0004\b9\u0010:J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004J\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ \u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J\u0010\u0010\u0010\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003JL\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00028\u00002\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001d\u001a\u00020\u000eHÖ\u0001J\u0013\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0017\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00148\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b2\u00101R\u0011\u00103\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00104\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b4\u00101R\u0013\u00108\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/urbanairship/http/Response;", "T", "", "R", "Lkotlin/Function1;", "mapper", "map", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "", "defaultValue", "getRetryAfterHeader", "Lcom/urbanairship/util/Clock;", "clock", "", "component1", "component2", "()Ljava/lang/Object;", "", "component3", "", "component4", "status", "result", "body", "headers", "copy", "(ILjava/lang/Object;Ljava/lang/String;Ljava/util/Map;)Lcom/urbanairship/http/Response;", "toString", "hashCode", "other", "", "equals", "a", "I", "getStatus", "()I", "b", "Ljava/lang/Object;", "getResult", "c", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "d", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "isSuccessful", "()Z", "isServerError", "isClientError", "isTooManyRequestsError", "Landroid/net/Uri;", "getLocationHeader", "()Landroid/net/Uri;", "locationHeader", "<init>", "(ILjava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Response<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f37344a;

    /* renamed from: b  reason: collision with root package name */
    private final T f37345b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37346c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, String> f37347d;

    public Response(int i10, T t10) {
        this(i10, t10, (String) null, (Map) null, 12, (DefaultConstructorMarker) null);
    }

    public Response(int i10, T t10, String str) {
        this(i10, t10, str, (Map) null, 8, (DefaultConstructorMarker) null);
    }

    public Response(int i10, T t10, String str, @NotNull Map<String, String> map) {
        this.f37344a = i10;
        this.f37345b = t10;
        this.f37346c = str;
        this.f37347d = map;
    }

    public static /* synthetic */ Response copy$default(Response response, int i10, T t10, String str, Map<String, String> map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = response.f37344a;
        }
        if ((i11 & 2) != 0) {
            t10 = response.f37345b;
        }
        if ((i11 & 4) != 0) {
            str = response.f37346c;
        }
        if ((i11 & 8) != 0) {
            map = response.f37347d;
        }
        return response.copy(i10, t10, str, map);
    }

    public final int component1() {
        return this.f37344a;
    }

    public final T component2() {
        return this.f37345b;
    }

    public final String component3() {
        return this.f37346c;
    }

    @NotNull
    public final Map<String, String> component4() {
        return this.f37347d;
    }

    @NotNull
    public final Response<T> copy(int i10, T t10, String str, @NotNull Map<String, String> map) {
        return new Response<>(i10, t10, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Response)) {
            return false;
        }
        Response response = (Response) obj;
        return this.f37344a == response.f37344a && Intrinsics.a(this.f37345b, response.f37345b) && Intrinsics.a(this.f37346c, response.f37346c) && Intrinsics.a(this.f37347d, response.f37347d);
    }

    public final String getBody() {
        return this.f37346c;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.f37347d;
    }

    public final Uri getLocationHeader() {
        String str = this.f37347d.get("Location");
        if (str == null) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Exception unused) {
            UALog.e("Failed to parse location header.", new Object[0]);
            return null;
        }
    }

    public final T getResult() {
        return this.f37345b;
    }

    public final long getRetryAfterHeader(@NotNull TimeUnit timeUnit, long j10) {
        return getRetryAfterHeader(timeUnit, j10, Clock.DEFAULT_CLOCK);
    }

    public final int getStatus() {
        return this.f37344a;
    }

    public int hashCode() {
        int i10 = this.f37344a * 31;
        T t10 = this.f37345b;
        int i11 = 0;
        int hashCode = (i10 + (t10 == null ? 0 : t10.hashCode())) * 31;
        String str = this.f37346c;
        if (str != null) {
            i11 = str.hashCode();
        }
        return ((hashCode + i11) * 31) + this.f37347d.hashCode();
    }

    public final boolean isClientError() {
        return UAHttpStatusUtil.inClientErrorRange(this.f37344a);
    }

    public final boolean isServerError() {
        return UAHttpStatusUtil.inServerErrorRange(this.f37344a);
    }

    public final boolean isSuccessful() {
        return UAHttpStatusUtil.inSuccessRange(this.f37344a);
    }

    public final boolean isTooManyRequestsError() {
        return this.f37344a == 429;
    }

    @NotNull
    public final <R> Response<R> map(@NotNull Function1<? super T, ? extends R> function1) {
        return new Response<>(this.f37344a, function1.invoke(this.f37345b), this.f37346c, this.f37347d);
    }

    @NotNull
    public String toString() {
        return "Response(status=" + this.f37344a + ", result=" + this.f37345b + ", body=" + this.f37346c + ", headers=" + this.f37347d + ')';
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        return r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        return r6.convert(java.lang.Long.parseLong(r0), java.util.concurrent.TimeUnit.SECONDS);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        com.urbanairship.UALog.e("Invalid RetryAfter header %s", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x001d */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getRetryAfterHeader(@org.jetbrains.annotations.NotNull java.util.concurrent.TimeUnit r6, long r7, @org.jetbrains.annotations.NotNull com.urbanairship.util.Clock r9) {
        /*
            r5 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.f37347d
            java.lang.String r1 = "Retry-After"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x000d
            return r7
        L_0x000d:
            long r1 = com.urbanairship.util.DateUtils.parseIso8601(r0)     // Catch:{ ParseException -> 0x001d }
            long r3 = r9.currentTimeMillis()     // Catch:{ ParseException -> 0x001d }
            long r1 = r1 - r3
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ParseException -> 0x001d }
            long r6 = r6.convert(r1, r9)     // Catch:{ ParseException -> 0x001d }
            return r6
        L_0x001d:
            long r1 = java.lang.Long.parseLong(r0)     // Catch:{ Exception -> 0x0028 }
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ Exception -> 0x0028 }
            long r6 = r6.convert(r1, r9)     // Catch:{ Exception -> 0x0028 }
            return r6
        L_0x0028:
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r9 = 0
            r6[r9] = r0
            java.lang.String r9 = "Invalid RetryAfter header %s"
            com.urbanairship.UALog.e((java.lang.String) r9, (java.lang.Object[]) r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.http.Response.getRetryAfterHeader(java.util.concurrent.TimeUnit, long, com.urbanairship.util.Clock):long");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Response(int i10, Object obj, String str, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, obj, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? n0.i() : map);
    }
}
