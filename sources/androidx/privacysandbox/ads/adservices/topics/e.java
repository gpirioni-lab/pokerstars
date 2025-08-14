package androidx.privacysandbox.ads.adservices.topics;

import org.jetbrains.annotations.NotNull;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final long f6099a;

    /* renamed from: b  reason: collision with root package name */
    private final long f6100b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6101c;

    public e(long j10, long j11, int i10) {
        this.f6099a = j10;
        this.f6100b = j11;
        this.f6101c = i10;
    }

    public final long a() {
        return this.f6100b;
    }

    public final long b() {
        return this.f6099a;
    }

    public final int c() {
        return this.f6101c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f6099a == eVar.f6099a && this.f6100b == eVar.f6100b && this.f6101c == eVar.f6101c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((d.a(this.f6099a) * 31) + d.a(this.f6100b)) * 31) + this.f6101c;
    }

    @NotNull
    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.f6099a + ", ModelVersion=" + this.f6100b + ", TopicCode=" + this.f6101c + " }");
    }
}
