package com.sumsub.sns.core.data.source.applicant.remote;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/h;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "key", "b", "d", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f34208a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34209b;

    public h(@NotNull String str, @NotNull String str2) {
        this.f34208a = str;
        this.f34209b = str2;
    }

    @NotNull
    public final String c() {
        return this.f34208a;
    }

    @NotNull
    public final String d() {
        return this.f34209b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.a(this.f34208a, hVar.f34208a) && Intrinsics.a(this.f34209b, hVar.f34209b);
    }

    public int hashCode() {
        return (this.f34208a.hashCode() * 31) + this.f34209b.hashCode();
    }

    @NotNull
    public String toString() {
        return "KeyValue(key=" + this.f34208a + ", value=" + this.f34209b + ')';
    }
}
