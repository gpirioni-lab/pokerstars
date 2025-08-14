package zn;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a$\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\u0007"}, d2 = {"Lzn/a;", "from", "Lkotlin/Function1;", "Lzn/d;", "", "builderAction", "a", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class n {
    @NotNull
    public static final a a(@NotNull a aVar, @NotNull Function1<? super d, Unit> function1) {
        d dVar = new d(aVar);
        function1.invoke(dVar);
        return new m(dVar.a(), dVar.b());
    }

    public static /* synthetic */ a b(a aVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = a.f47134d;
        }
        return a(aVar, function1);
    }
}
