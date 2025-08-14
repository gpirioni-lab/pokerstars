package d4;

import android.graphics.Bitmap;
import f4.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import x3.c;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Ld4/i;", "Ld4/u;", "Lf4/m;", "result", "", "f", "(Lf4/m;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lx3/c;", "a", "Lx3/c;", "referenceCounter", "<init>", "(Lx3/c;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class i extends u {

    /* renamed from: a  reason: collision with root package name */
    private final c f10875a;

    public i(@NotNull c cVar) {
        super((DefaultConstructorMarker) null);
        this.f10875a = cVar;
    }

    public Object f(@NotNull m mVar, @NotNull d<? super Unit> dVar) {
        c cVar = this.f10875a;
        Bitmap a10 = v.b(mVar);
        if (a10 != null) {
            cVar.a(a10, false);
        }
        return Unit.f39065a;
    }
}
