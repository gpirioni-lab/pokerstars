package b5;

import b5.m;
import f5.i;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u001a\f\u0010\t\u001a\u00020\u0003*\u00020\u0003H\u0002¨\u0006\n"}, d2 = {"", "D", "Lb5/m;", "Lb5/i;", "customScalarAdapters", "", "withDefaultBooleanValues", "Lb5/m$a;", "b", "a", "apollo-api"}, k = 2, mv = {1, 5, 1})
public final class n {
    private static final i a(i iVar) {
        return iVar.f().a(iVar.e().a().c(Boolean.TRUE).a()).c();
    }

    @NotNull
    public static final <D> m.a b(@NotNull m<D> mVar, @NotNull i iVar, boolean z10) {
        i iVar2 = new i();
        iVar2.f();
        if (z10) {
            iVar = a(iVar);
        }
        mVar.a(iVar2, iVar);
        iVar2.j();
        return new m.a((Map) iVar2.d());
    }
}
