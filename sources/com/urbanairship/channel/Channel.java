package com.urbanairship.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/channel/Channel;", "", "", "component1", "component2", "identifier", "location", "copy", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getIdentifier", "()Ljava/lang/String;", "b", "getLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class Channel {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36796a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f36797b;

    public Channel(@NotNull String str, @NotNull String str2) {
        this.f36796a = str;
        this.f36797b = str2;
    }

    public static /* synthetic */ Channel copy$default(Channel channel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = channel.f36796a;
        }
        if ((i10 & 2) != 0) {
            str2 = channel.f36797b;
        }
        return channel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f36796a;
    }

    @NotNull
    public final String component2() {
        return this.f36797b;
    }

    @NotNull
    public final Channel copy(@NotNull String str, @NotNull String str2) {
        return new Channel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Channel)) {
            return false;
        }
        Channel channel = (Channel) obj;
        return Intrinsics.a(this.f36796a, channel.f36796a) && Intrinsics.a(this.f36797b, channel.f36797b);
    }

    @NotNull
    public final String getIdentifier() {
        return this.f36796a;
    }

    @NotNull
    public final String getLocation() {
        return this.f36797b;
    }

    public int hashCode() {
        return (this.f36796a.hashCode() * 31) + this.f36797b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Channel(identifier=" + this.f36796a + ", location=" + this.f36797b + ')';
    }
}
