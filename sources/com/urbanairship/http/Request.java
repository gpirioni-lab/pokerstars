package com.urbanairship.http;

import android.net.Uri;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001f\b\b\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b2\u00103B#\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b2\u00104J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003JW\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010\u0013\u001a\u00020\fHÆ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/urbanairship/http/Request;", "", "Landroid/net/Uri;", "component1", "", "component2", "Lcom/urbanairship/http/RequestAuth;", "component3", "Lcom/urbanairship/http/RequestBody;", "component4", "", "component5", "", "component6", "url", "method", "auth", "body", "headers", "followRedirects", "copy", "toString", "", "hashCode", "other", "equals", "a", "Landroid/net/Uri;", "getUrl", "()Landroid/net/Uri;", "b", "Ljava/lang/String;", "getMethod", "()Ljava/lang/String;", "c", "Lcom/urbanairship/http/RequestAuth;", "getAuth", "()Lcom/urbanairship/http/RequestAuth;", "d", "Lcom/urbanairship/http/RequestBody;", "getBody", "()Lcom/urbanairship/http/RequestBody;", "e", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "f", "Z", "getFollowRedirects", "()Z", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Lcom/urbanairship/http/RequestAuth;Lcom/urbanairship/http/RequestBody;Ljava/util/Map;Z)V", "(Landroid/net/Uri;Ljava/lang/String;Z)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Request {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f37322a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f37323b;

    /* renamed from: c  reason: collision with root package name */
    private final RequestAuth f37324c;

    /* renamed from: d  reason: collision with root package name */
    private final RequestBody f37325d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, String> f37326e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f37327f;

    public Request(Uri uri, @NotNull String str) {
        this(uri, str, (RequestAuth) null, (RequestBody) null, (Map) null, false, 60, (DefaultConstructorMarker) null);
    }

    public Request(Uri uri, @NotNull String str, RequestAuth requestAuth) {
        this(uri, str, requestAuth, (RequestBody) null, (Map) null, false, 56, (DefaultConstructorMarker) null);
    }

    public Request(Uri uri, @NotNull String str, RequestAuth requestAuth, RequestBody requestBody) {
        this(uri, str, requestAuth, requestBody, (Map) null, false, 48, (DefaultConstructorMarker) null);
    }

    public Request(Uri uri, @NotNull String str, RequestAuth requestAuth, RequestBody requestBody, @NotNull Map<String, String> map) {
        this(uri, str, requestAuth, requestBody, map, false, 32, (DefaultConstructorMarker) null);
    }

    public Request(Uri uri, @NotNull String str, RequestAuth requestAuth, RequestBody requestBody, @NotNull Map<String, String> map, boolean z10) {
        this.f37322a = uri;
        this.f37323b = str;
        this.f37324c = requestAuth;
        this.f37325d = requestBody;
        this.f37326e = map;
        this.f37327f = z10;
    }

    public static /* synthetic */ Request copy$default(Request request, Uri uri, String str, RequestAuth requestAuth, RequestBody requestBody, Map<String, String> map, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uri = request.f37322a;
        }
        if ((i10 & 2) != 0) {
            str = request.f37323b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            requestAuth = request.f37324c;
        }
        RequestAuth requestAuth2 = requestAuth;
        if ((i10 & 8) != 0) {
            requestBody = request.f37325d;
        }
        RequestBody requestBody2 = requestBody;
        if ((i10 & 16) != 0) {
            map = request.f37326e;
        }
        Map<String, String> map2 = map;
        if ((i10 & 32) != 0) {
            z10 = request.f37327f;
        }
        return request.copy(uri, str2, requestAuth2, requestBody2, map2, z10);
    }

    public final Uri component1() {
        return this.f37322a;
    }

    @NotNull
    public final String component2() {
        return this.f37323b;
    }

    public final RequestAuth component3() {
        return this.f37324c;
    }

    public final RequestBody component4() {
        return this.f37325d;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.f37326e;
    }

    public final boolean component6() {
        return this.f37327f;
    }

    @NotNull
    public final Request copy(Uri uri, @NotNull String str, RequestAuth requestAuth, RequestBody requestBody, @NotNull Map<String, String> map, boolean z10) {
        return new Request(uri, str, requestAuth, requestBody, map, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Request)) {
            return false;
        }
        Request request = (Request) obj;
        return Intrinsics.a(this.f37322a, request.f37322a) && Intrinsics.a(this.f37323b, request.f37323b) && Intrinsics.a(this.f37324c, request.f37324c) && Intrinsics.a(this.f37325d, request.f37325d) && Intrinsics.a(this.f37326e, request.f37326e) && this.f37327f == request.f37327f;
    }

    public final RequestAuth getAuth() {
        return this.f37324c;
    }

    public final RequestBody getBody() {
        return this.f37325d;
    }

    public final boolean getFollowRedirects() {
        return this.f37327f;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.f37326e;
    }

    @NotNull
    public final String getMethod() {
        return this.f37323b;
    }

    public final Uri getUrl() {
        return this.f37322a;
    }

    public int hashCode() {
        Uri uri = this.f37322a;
        int i10 = 0;
        int hashCode = (((uri == null ? 0 : uri.hashCode()) * 31) + this.f37323b.hashCode()) * 31;
        RequestAuth requestAuth = this.f37324c;
        int hashCode2 = (hashCode + (requestAuth == null ? 0 : requestAuth.hashCode())) * 31;
        RequestBody requestBody = this.f37325d;
        if (requestBody != null) {
            i10 = requestBody.hashCode();
        }
        int hashCode3 = (((hashCode2 + i10) * 31) + this.f37326e.hashCode()) * 31;
        boolean z10 = this.f37327f;
        if (z10) {
            z10 = true;
        }
        return hashCode3 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "Request(url=" + this.f37322a + ", method=" + this.f37323b + ", auth=" + this.f37324c + ", body=" + this.f37325d + ", headers=" + this.f37326e + ", followRedirects=" + this.f37327f + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Request(Uri uri, String str, RequestAuth requestAuth, RequestBody requestBody, Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, str, (i10 & 4) != 0 ? null : requestAuth, (i10 & 8) != 0 ? null : requestBody, (i10 & 16) != 0 ? n0.i() : map, (i10 & 32) != 0 ? true : z10);
    }

    public Request(Uri uri, @NotNull String str, boolean z10) {
        this(uri, str, (RequestAuth) null, (RequestBody) null, n0.i(), z10);
    }
}
