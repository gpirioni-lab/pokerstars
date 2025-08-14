package b9;

import androidx.privacysandbox.ads.adservices.topics.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b.\u0010/J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\fR\u0019\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b%\u0010\fR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lb9/f;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "", "b", "J", "getStartTimeUnixNano", "()J", "startTimeUnixNano", "c", "I", "getKind", "()I", "kind", "d", "getSpanId", "spanId", "e", "getTraceId", "traceId", "f", "Ljava/lang/Long;", "getEndTimeUnixNano", "()Ljava/lang/Long;", "endTimeUnixNano", "g", "getParentSpanId", "parentSpanId", "", "Lb9/a;", "h", "Ljava/util/List;", "getAttributes", "()Ljava/util/List;", "attributes", "<init>", "(Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f17373a;

    /* renamed from: b  reason: collision with root package name */
    private final long f17374b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17375c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f17376d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f17377e;

    /* renamed from: f  reason: collision with root package name */
    private final Long f17378f;

    /* renamed from: g  reason: collision with root package name */
    private final String f17379g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final List<a> f17380h;

    public f(@NotNull String str, long j10, int i10, @NotNull String str2, @NotNull String str3, Long l10, String str4, @NotNull List<a> list) {
        this.f17373a = str;
        this.f17374b = j10;
        this.f17375c = i10;
        this.f17376d = str2;
        this.f17377e = str3;
        this.f17378f = l10;
        this.f17379g = str4;
        this.f17380h = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f17373a, fVar.f17373a) && this.f17374b == fVar.f17374b && this.f17375c == fVar.f17375c && Intrinsics.a(this.f17376d, fVar.f17376d) && Intrinsics.a(this.f17377e, fVar.f17377e) && Intrinsics.a(this.f17378f, fVar.f17378f) && Intrinsics.a(this.f17379g, fVar.f17379g) && Intrinsics.a(this.f17380h, fVar.f17380h);
    }

    public int hashCode() {
        int hashCode = ((((((((this.f17373a.hashCode() * 31) + d.a(this.f17374b)) * 31) + this.f17375c) * 31) + this.f17376d.hashCode()) * 31) + this.f17377e.hashCode()) * 31;
        Long l10 = this.f17378f;
        int i10 = 0;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f17379g;
        if (str != null) {
            i10 = str.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f17380h.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpSpan(name=" + this.f17373a + ", startTimeUnixNano=" + this.f17374b + ", kind=" + this.f17375c + ", spanId=" + this.f17376d + ", traceId=" + this.f17377e + ", endTimeUnixNano=" + this.f17378f + ", parentSpanId=" + this.f17379g + ", attributes=" + this.f17380h + ')';
    }
}
