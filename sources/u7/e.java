package u7;

import android.text.format.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s9.n;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\b\b\u0018\u0000 !2\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\""}, d2 = {"Lu7/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lu7/d;", "a", "Lu7/d;", "()Lu7/d;", "level", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "tag", "message", "", "d", "Ljava/lang/Throwable;", "getException", "()Ljava/lang/Throwable;", "exception", "", "e", "J", "()J", "time", "<init>", "(Lu7/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "f", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f17181f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f17182a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f17183b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f17184c;

    /* renamed from: d  reason: collision with root package name */
    private final Throwable f17185d;

    /* renamed from: e  reason: collision with root package name */
    private final long f17186e = System.currentTimeMillis();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lu7/e$a;", "", "", "DATE_FORMAT", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(@NotNull d dVar, @NotNull String str, @NotNull String str2, Throwable th2) {
        this.f17182a = dVar;
        this.f17183b = str;
        this.f17184c = str2;
        this.f17185d = th2;
    }

    @NotNull
    public final d a() {
        return this.f17182a;
    }

    @NotNull
    public final String b() {
        return this.f17184c;
    }

    @NotNull
    public final String c() {
        return this.f17183b;
    }

    public final long d() {
        return this.f17186e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f17182a == eVar.f17182a && Intrinsics.a(this.f17183b, eVar.f17183b) && Intrinsics.a(this.f17184c, eVar.f17184c) && Intrinsics.a(this.f17185d, eVar.f17185d);
    }

    public int hashCode() {
        int hashCode = ((((this.f17182a.hashCode() * 31) + this.f17183b.hashCode()) * 31) + this.f17184c.hashCode()) * 31;
        Throwable th2 = this.f17185d;
        return hashCode + (th2 == null ? 0 : th2.hashCode());
    }

    @NotNull
    public String toString() {
        String str;
        Object obj;
        Throwable th2 = this.f17185d;
        if (th2 != null) {
            str = n.f27917a.a(th2);
        } else {
            str = "";
        }
        try {
            obj = DateFormat.format("yyyy-MM-dd kk:mm:ss.SSS", this.f17186e);
        } catch (NoClassDefFoundError unused) {
            obj = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss.SSS", Locale.US).format(Long.valueOf(this.f17186e));
        }
        return obj + " [" + this.f17182a.getAbbreviation() + "] [" + this.f17183b + "] " + this.f17184c + str;
    }
}
