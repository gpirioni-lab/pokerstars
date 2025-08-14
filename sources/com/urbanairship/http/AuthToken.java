package com.urbanairship.http;

import androidx.privacysandbox.ads.adservices.topics.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/http/AuthToken;", "", "", "component1", "component2", "", "component3", "identifier", "token", "expirationDateMillis", "copy", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "b", "getToken", "c", "J", "getExpirationDateMillis", "()J", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AuthToken {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37297a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f37298b;

    /* renamed from: c  reason: collision with root package name */
    private final long f37299c;

    public AuthToken(@NotNull String str, @NotNull String str2, long j10) {
        this.f37297a = str;
        this.f37298b = str2;
        this.f37299c = j10;
    }

    public static /* synthetic */ AuthToken copy$default(AuthToken authToken, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = authToken.f37297a;
        }
        if ((i10 & 2) != 0) {
            str2 = authToken.f37298b;
        }
        if ((i10 & 4) != 0) {
            j10 = authToken.f37299c;
        }
        return authToken.copy(str, str2, j10);
    }

    @NotNull
    public final String component1() {
        return this.f37297a;
    }

    @NotNull
    public final String component2() {
        return this.f37298b;
    }

    public final long component3() {
        return this.f37299c;
    }

    @NotNull
    public final AuthToken copy(@NotNull String str, @NotNull String str2, long j10) {
        return new AuthToken(str, str2, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthToken)) {
            return false;
        }
        AuthToken authToken = (AuthToken) obj;
        return Intrinsics.a(this.f37297a, authToken.f37297a) && Intrinsics.a(this.f37298b, authToken.f37298b) && this.f37299c == authToken.f37299c;
    }

    public final long getExpirationDateMillis() {
        return this.f37299c;
    }

    @NotNull
    public final String getIdentifier() {
        return this.f37297a;
    }

    @NotNull
    public final String getToken() {
        return this.f37298b;
    }

    public int hashCode() {
        return (((this.f37297a.hashCode() * 31) + this.f37298b.hashCode()) * 31) + d.a(this.f37299c);
    }

    @NotNull
    public String toString() {
        return "AuthToken(identifier=" + this.f37297a + ", token=" + this.f37298b + ", expirationDateMillis=" + this.f37299c + ')';
    }
}
