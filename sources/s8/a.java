package s8;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u0004\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Ls8/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "a", "I", "b", "()I", "code", "", "Ljava/lang/String;", "()Ljava/lang/String;", "body", "c", "getMessage", "message", "<init>", "(ILjava/lang/String;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f18786a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18787b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f18788c;

    public a(int i10, String str) {
        this.f18786a = i10;
        this.f18787b = str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("On Response Error: response code: ");
        sb2.append(i10);
        sb2.append(", response body: ");
        sb2.append(str == null ? "no Response" : str);
        this.f18788c = sb2.toString();
    }

    public final String a() {
        return this.f18787b;
    }

    public final int b() {
        return this.f18786a;
    }

    @NotNull
    public String getMessage() {
        return this.f18788c;
    }
}
