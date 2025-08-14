package j4;

import f4.f;
import f4.i;
import f4.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lj4/a;", "Lj4/b;", "Lj4/c;", "target", "Lf4/i;", "result", "", "a", "(Lj4/c;Lf4/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "toString", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a implements b {

    /* renamed from: c  reason: collision with root package name */
    public static final a f11753c = new a();

    private a() {
    }

    public Object a(@NotNull c cVar, @NotNull i iVar, @NotNull d<? super Unit> dVar) {
        if (iVar instanceof m) {
            cVar.a(((m) iVar).a());
        } else if (iVar instanceof f) {
            cVar.c(iVar.a());
        }
        return Unit.f39065a;
    }

    @NotNull
    public String toString() {
        return "coil.transition.NoneTransition";
    }
}
