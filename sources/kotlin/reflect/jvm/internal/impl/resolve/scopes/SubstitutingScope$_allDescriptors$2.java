package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import org.jetbrains.annotations.NotNull;
import pl.m;

final class SubstitutingScope$_allDescriptors$2 extends t implements Function0<Collection<? extends m>> {
    final /* synthetic */ SubstitutingScope this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubstitutingScope$_allDescriptors$2(SubstitutingScope substitutingScope) {
        super(0);
        this.this$0 = substitutingScope;
    }

    @NotNull
    public final Collection<m> invoke() {
        SubstitutingScope substitutingScope = this.this$0;
        return substitutingScope.k(k.a.a(substitutingScope.f42861b, (d) null, (Function1) null, 3, (Object) null));
    }
}
