package com.urbanairship.http;

import com.urbanairship.util.UAHttpStatusUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001d\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BI\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b5\u00106B;\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e¢\u0006\u0004\b5\u00107B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b5\u00108J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0001\u0010\u00032\u0016\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0003J^\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0019\u001a\u00020\fHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\tR\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000bR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b2\u00101R\u0011\u00103\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00104\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b4\u00101¨\u00069"}, d2 = {"Lcom/urbanairship/http/RequestResult;", "T", "", "R", "Lkotlin/Function1;", "mapper", "map", "", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/Object;", "", "component3", "", "component4", "", "component5", "status", "value", "body", "headers", "exception", "copy", "(Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Throwable;)Lcom/urbanairship/http/RequestResult;", "toString", "hashCode", "other", "", "equals", "a", "Ljava/lang/Integer;", "getStatus", "b", "Ljava/lang/Object;", "getValue", "c", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "d", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "e", "Ljava/lang/Throwable;", "getException", "()Ljava/lang/Throwable;", "isSuccessful", "()Z", "isServerError", "isClientError", "isTooManyRequestsError", "<init>", "(Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Throwable;)V", "(ILjava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/Throwable;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RequestResult<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Integer f37339a;

    /* renamed from: b  reason: collision with root package name */
    private final T f37340b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37341c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, String> f37342d;

    /* renamed from: e  reason: collision with root package name */
    private final Throwable f37343e;

    public RequestResult(Integer num, T t10, String str, Map<String, String> map, Throwable th2) {
        this.f37339a = num;
        this.f37340b = t10;
        this.f37341c = str;
        this.f37342d = map;
        this.f37343e = th2;
    }

    public static /* synthetic */ RequestResult copy$default(RequestResult requestResult, Integer num, T t10, String str, Map<String, String> map, Throwable th2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = requestResult.f37339a;
        }
        if ((i10 & 2) != 0) {
            t10 = requestResult.f37340b;
        }
        T t11 = t10;
        if ((i10 & 4) != 0) {
            str = requestResult.f37341c;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            map = requestResult.f37342d;
        }
        Map<String, String> map2 = map;
        if ((i10 & 16) != 0) {
            th2 = requestResult.f37343e;
        }
        return requestResult.copy(num, t11, str2, map2, th2);
    }

    public final Integer component1() {
        return this.f37339a;
    }

    public final T component2() {
        return this.f37340b;
    }

    public final String component3() {
        return this.f37341c;
    }

    public final Map<String, String> component4() {
        return this.f37342d;
    }

    public final Throwable component5() {
        return this.f37343e;
    }

    @NotNull
    public final RequestResult<T> copy(Integer num, T t10, String str, Map<String, String> map, Throwable th2) {
        return new RequestResult(num, t10, str, map, th2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestResult)) {
            return false;
        }
        RequestResult requestResult = (RequestResult) obj;
        return Intrinsics.a(this.f37339a, requestResult.f37339a) && Intrinsics.a(this.f37340b, requestResult.f37340b) && Intrinsics.a(this.f37341c, requestResult.f37341c) && Intrinsics.a(this.f37342d, requestResult.f37342d) && Intrinsics.a(this.f37343e, requestResult.f37343e);
    }

    public final String getBody() {
        return this.f37341c;
    }

    public final Throwable getException() {
        return this.f37343e;
    }

    public final Map<String, String> getHeaders() {
        return this.f37342d;
    }

    public final Integer getStatus() {
        return this.f37339a;
    }

    public final T getValue() {
        return this.f37340b;
    }

    public int hashCode() {
        Integer num = this.f37339a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        T t10 = this.f37340b;
        int hashCode2 = (hashCode + (t10 == null ? 0 : t10.hashCode())) * 31;
        String str = this.f37341c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.f37342d;
        int hashCode4 = (hashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Throwable th2 = this.f37343e;
        if (th2 != null) {
            i10 = th2.hashCode();
        }
        return hashCode4 + i10;
    }

    public final boolean isClientError() {
        Integer num = this.f37339a;
        return num != null && UAHttpStatusUtil.inClientErrorRange(num.intValue());
    }

    public final boolean isServerError() {
        Integer num = this.f37339a;
        return num != null && UAHttpStatusUtil.inServerErrorRange(num.intValue());
    }

    public final boolean isSuccessful() {
        Integer num = this.f37339a;
        return num != null && UAHttpStatusUtil.inSuccessRange(num.intValue());
    }

    public final boolean isTooManyRequestsError() {
        Integer num = this.f37339a;
        return (num == null || num == null || num.intValue() != 429) ? false : true;
    }

    @NotNull
    public final <R> RequestResult<R> map(@NotNull Function1<? super T, ? extends R> function1) {
        return new RequestResult(this.f37339a, function1.invoke(this.f37340b), this.f37341c, this.f37342d, this.f37343e);
    }

    @NotNull
    public String toString() {
        return "RequestResult(status=" + this.f37339a + ", value=" + this.f37340b + ", body=" + this.f37341c + ", headers=" + this.f37342d + ", exception=" + this.f37343e + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RequestResult(Integer num, Object obj, String str, Map map, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : obj, str, map, th2);
    }

    public RequestResult(int i10, T t10, String str, Map<String, String> map) {
        this(Integer.valueOf(i10), t10, str, map, (Throwable) null);
    }

    public RequestResult(@NotNull Throwable th2) {
        this((Integer) null, (Object) null, (String) null, (Map<String, String>) null, th2);
    }
}
