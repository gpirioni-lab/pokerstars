package d4;

import android.graphics.Bitmap;
import d4.o;
import k4.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.c;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u000f"}, d2 = {"Ld4/t;", "", "Ld4/l;", "key", "Ld4/o$a;", "b", "Landroid/graphics/Bitmap;", "bitmap", "", "isSampled", "", "c", "", "level", "a", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public interface t {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10962a = a.f10963a;

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u000e"}, d2 = {"Ld4/t$a;", "", "Ld4/x;", "weakMemoryCache", "Lx3/c;", "referenceCounter", "", "maxSize", "Lk4/k;", "logger", "Ld4/t;", "a", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f10963a = new a();

        private a() {
        }

        @NotNull
        public final t a(@NotNull x xVar, @NotNull c cVar, int i10, k kVar) {
            if (i10 > 0) {
                return new p(xVar, cVar, i10, kVar);
            }
            if (xVar instanceof r) {
                return new e(xVar);
            }
            return b.f10867b;
        }
    }

    void a(int i10);

    o.a b(@NotNull l lVar);

    void c(@NotNull l lVar, @NotNull Bitmap bitmap, boolean z10);
}
