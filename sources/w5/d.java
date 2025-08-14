package w5;

import java.io.File;
import w5.a;

public class d implements a.C0217a {

    /* renamed from: a  reason: collision with root package name */
    private final long f15976a;

    /* renamed from: b  reason: collision with root package name */
    private final a f15977b;

    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f15976a = j10;
        this.f15977b = aVar;
    }

    public a build() {
        File a10 = this.f15977b.a();
        if (a10 == null) {
            return null;
        }
        if (a10.mkdirs() || (a10.exists() && a10.isDirectory())) {
            return e.c(a10, this.f15976a);
        }
        return null;
    }
}
