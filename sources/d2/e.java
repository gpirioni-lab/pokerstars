package d2;

import d2.d;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ld2/d;", "a", "()Ld2/d;", "", "Ld2/d$b;", "pairs", "Ld2/a;", "b", "([Ld2/d$b;)Ld2/a;", "datastore-preferences-core"}, k = 2, mv = {1, 5, 1})
public final class e {
    @NotNull
    public static final d a() {
        return new a((Map) null, true, 1, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final a b(@NotNull d.b<?>... bVarArr) {
        a aVar = new a((Map) null, false, 1, (DefaultConstructorMarker) null);
        aVar.h((d.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return aVar;
    }
}
