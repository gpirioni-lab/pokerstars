package com.urbanairship.channel;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/urbanairship/channel/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "channelId", "", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "subscriptions", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36954a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f36955b;

    public c(@NotNull String str, @NotNull Set<String> set) {
        this.f36954a = str;
        this.f36955b = set;
    }

    @NotNull
    public final String a() {
        return this.f36954a;
    }

    @NotNull
    public final Set<String> b() {
        return this.f36955b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f36954a, cVar.f36954a) && Intrinsics.a(this.f36955b, cVar.f36955b);
    }

    public int hashCode() {
        return (this.f36954a.hashCode() * 31) + this.f36955b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SubscriptionsResult(channelId=" + this.f36954a + ", subscriptions=" + this.f36955b + ')';
    }
}
