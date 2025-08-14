package o8;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0005\u0010\fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lo8/a;", "", "", "toString", "Lp8/a;", "a", "Lp8/a;", "b", "()Lp8/a;", "failureReason", "Ljava/lang/Exception;", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "statusCode", "<init>", "(Lp8/a;Ljava/lang/Exception;Ljava/lang/Integer;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final p8.a f18767a;

    /* renamed from: b  reason: collision with root package name */
    private final Exception f18768b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f18769c;

    public a(p8.a aVar, Exception exc, Integer num) {
        this.f18767a = aVar;
        this.f18768b = exc;
        this.f18769c = num;
    }

    public final Exception a() {
        return this.f18768b;
    }

    public final p8.a b() {
        return this.f18767a;
    }

    public final Integer c() {
        return this.f18769c;
    }

    @NotNull
    public String toString() {
        return "\nfailureReason: " + this.f18767a + ", \nexception: " + this.f18768b + ", \nstatusCode: " + this.f18769c;
    }
}
