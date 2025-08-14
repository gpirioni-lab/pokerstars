package ao;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lao/s;", "Lao/k;", "", "b", "p", "c", "o", "Lzn/a;", "Lzn/a;", "json", "", "d", "I", "level", "Lao/p0;", "writer", "<init>", "(Lao/p0;Lzn/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class s extends k {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f41234c;

    /* renamed from: d  reason: collision with root package name */
    private int f41235d;

    public s(@NotNull p0 p0Var, @NotNull a aVar) {
        super(p0Var);
        this.f41234c = aVar;
    }

    public void b() {
        n(true);
        this.f41235d++;
    }

    public void c() {
        n(false);
        j("\n");
        int i10 = this.f41235d;
        for (int i11 = 0; i11 < i10; i11++) {
            j(this.f41234c.f().i());
        }
    }

    public void o() {
        e(' ');
    }

    public void p() {
        this.f41235d--;
    }
}
