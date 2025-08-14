package ao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.h;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Lao/i;", "", "", "b", "array", "", "a", "Lkotlin/collections/h;", "Lkotlin/collections/h;", "arrays", "", "c", "I", "charsTotal", "d", "MAX_CHARS_IN_POOL", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f41193a = new i();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final h<char[]> f41194b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private static int f41195c;

    /* renamed from: d  reason: collision with root package name */
    private static final int f41196d;

    static {
        Object obj;
        int i10;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(q.q(System.getProperty("kotlinx.serialization.json.pool.size")));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (t.g(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 1048576;
        }
        f41196d = i10;
    }

    private i() {
    }

    public final void a(@NotNull char[] cArr) {
        synchronized (this) {
            int i10 = f41195c;
            if (cArr.length + i10 < f41196d) {
                f41195c = i10 + cArr.length;
                f41194b.addLast(cArr);
            }
            Unit unit = Unit.f39065a;
        }
    }

    @NotNull
    public final char[] b() {
        char[] l10;
        synchronized (this) {
            l10 = f41194b.l();
            if (l10 != null) {
                f41195c -= l10.length;
            } else {
                l10 = null;
            }
        }
        if (l10 == null) {
            return new char[128];
        }
        return l10;
    }
}
