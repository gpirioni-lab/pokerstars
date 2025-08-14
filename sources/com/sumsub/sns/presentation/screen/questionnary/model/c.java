package com.sumsub.sns.presentation.screen.questionnary.model;

import com.sumsub.sns.core.data.source.applicant.remote.p;
import com.sumsub.sns.core.data.source.applicant.remote.q;
import com.sumsub.sns.core.data.source.applicant.remote.s;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0000\u001a0\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u0000\u001a\"\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u001a(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "", "sectionId", "itemId", "valueToUpdate", "a", "", "valuesToUpdate", "b", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class c {
    @NotNull
    public static final p a(@NotNull p pVar, String str, String str2, String str3) {
        s sVar;
        a(pVar, str);
        if (str == null || str2 == null || (sVar = pVar.e().get(str)) == null) {
            return pVar;
        }
        if (str3 == null) {
            sVar.b().remove(str2);
            return pVar;
        }
        sVar.b().put(str2, new q(str3, (List) null, 2, (DefaultConstructorMarker) null));
        return pVar;
    }

    public static final List<String> b(@NotNull p pVar, String str, String str2) {
        s sVar;
        q qVar;
        if (str2 == null || str == null || (sVar = pVar.e().get(str)) == null || (qVar = sVar.b().get(str2)) == null) {
            return null;
        }
        return qVar.e();
    }

    @NotNull
    public static final p a(@NotNull p pVar, String str, String str2, List<String> list) {
        s sVar;
        a(pVar, str);
        if (str == null || str2 == null || (sVar = pVar.e().get(str)) == null) {
            return pVar;
        }
        if (list == null || list.isEmpty()) {
            sVar.b().remove(str2);
            return pVar;
        }
        sVar.b().put(str2, new q((String) null, (List) list, 1, (DefaultConstructorMarker) null));
        return pVar;
    }

    public static final String a(@NotNull p pVar, String str, String str2) {
        s sVar;
        q qVar;
        if (str2 == null || str == null || (sVar = pVar.e().get(str)) == null || (qVar = sVar.b().get(str2)) == null) {
            return null;
        }
        return qVar.c();
    }

    @NotNull
    public static final p a(@NotNull p pVar, String str) {
        if (str != null && pVar.e().get(str) == null) {
            pVar.e().put(str, new s((Map) null, 1, (DefaultConstructorMarker) null));
        }
        return pVar;
    }
}
