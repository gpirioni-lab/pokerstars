package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.remote.l;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0002\u001a\u00020\u0004*\u00020\u0003¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/l$c;", "Lcom/sumsub/sns/core/data/model/Document$b$b;", "a", "Lcom/sumsub/sns/core/data/model/remote/l;", "Lcom/sumsub/sns/core/data/model/Document$b;", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class m {
    @NotNull
    public static final Document.b.C0542b a(@NotNull l.c cVar) {
        return new Document.b.C0542b(cVar.e(), cVar.i(), cVar.g(), cVar.k());
    }

    @NotNull
    public static final Document.b a(@NotNull l lVar) {
        l.c n10 = lVar.n();
        LinkedHashMap linkedHashMap = null;
        Document.b.C0542b a10 = n10 != null ? a(n10) : null;
        String f10 = lVar.f();
        String h10 = lVar.h();
        List<Integer> j10 = lVar.j();
        Map<Integer, l.c> l10 = lVar.l();
        if (l10 != null) {
            linkedHashMap = new LinkedHashMap(m0.e(l10.size()));
            for (Map.Entry entry : l10.entrySet()) {
                linkedHashMap.put(entry.getKey(), a((l.c) entry.getValue()));
            }
        }
        return new Document.b(a10, f10, h10, j10, linkedHashMap);
    }
}
