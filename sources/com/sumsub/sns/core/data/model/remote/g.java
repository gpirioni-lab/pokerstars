package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.FlowActionType;
import com.sumsub.sns.core.data.model.a;
import com.sumsub.sns.core.data.model.remote.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0002\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\u0002\u001a\u00020\u0006*\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$c$c;", "Lcom/sumsub/sns/core/data/model/a$a;", "a", "Lcom/sumsub/sns/core/data/model/remote/f$d;", "Lcom/sumsub/sns/core/data/model/a$b;", "Lcom/sumsub/sns/core/data/model/remote/f;", "Lcom/sumsub/sns/core/data/model/a;", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class g {
    @NotNull
    public static final a.C0548a a(@NotNull f.c.C0557c cVar) {
        return new a.C0548a(cVar.d(), cVar.f(), cVar.h());
    }

    @NotNull
    public static final a.b a(@NotNull f.d dVar) {
        return new a.b(dVar.l(), dVar.j(), dVar.n(), dVar.f(), dVar.h());
    }

    @NotNull
    public static final a a(@NotNull f fVar) {
        String n10 = fVar.n();
        String h10 = fVar.h();
        FlowActionType t10 = fVar.t();
        String j10 = fVar.j();
        String l10 = fVar.l();
        List<f.c.C0557c> b10 = fVar.p().b();
        ArrayList arrayList = new ArrayList(s.u(b10, 10));
        for (f.c.C0557c a10 : b10) {
            arrayList.add(a(a10));
        }
        return new a(n10, h10, t10, j10, l10, arrayList, a(fVar.r()));
    }
}
