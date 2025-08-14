package com.sumsub.sns.presentation.screen.preview.applicantdata;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.g;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/g;", "Lcom/sumsub/sns/core/data/model/DocumentType;", "type", "Lcom/sumsub/sns/core/data/model/g$c$a;", "b", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    /* access modifiers changed from: private */
    public static final g.c.a b(g gVar, DocumentType documentType) {
        T t10;
        Iterator<T> it = gVar.G().g().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (Intrinsics.a(((g.c.a) t10).m(), documentType)) {
                break;
            }
        }
        return (g.c.a) t10;
    }
}
