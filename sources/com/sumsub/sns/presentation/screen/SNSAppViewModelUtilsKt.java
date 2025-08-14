package com.sumsub.sns.presentation.screen;

import com.sumsub.log.a;
import com.sumsub.log.c;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¨\u0006\u0006"}, d2 = {"", "Lcom/sumsub/sns/core/data/model/Document;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "filterVideoIdentUnSubmittedAndRejectedDocuments", "nextDocument", "idensic-mobile-sdk_release"}, k = 2, mv = {1, 7, 1})
public final class SNSAppViewModelUtilsKt {
    public static final List<Document> filterVideoIdentUnSubmittedAndRejectedDocuments(@NotNull List<Document> list, @NotNull g gVar) {
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z12 = false;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Document document = (Document) next;
            if (gVar.G().k()) {
                List<String> j10 = gVar.G().j();
                if (j10 == null || !j10.contains(document.getType().c())) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    z12 = true;
                }
            }
            if (z12) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : arrayList) {
            Document document2 = (Document) next2;
            if (!document2.isSubmitted() || document2.isRejected()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next2);
            }
        }
        a aVar = a.f32454a;
        String a10 = c.a(SNSAppViewModel.Companion);
        wg.a.d(aVar, a10, "moveToNextStep: total docs " + list.size() + ", videoIdent docs left " + arrayList2.size(), (Throwable) null, 4, (Object) null);
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        return null;
    }

    public static final Document nextDocument(@NotNull List<Document> list, @NotNull g gVar) {
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z12 = true;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Document document = (Document) next;
            if (gVar.G().k()) {
                List<String> j10 = gVar.G().j();
                if (j10 != null) {
                    z11 = j10.contains(document.getType().c());
                } else {
                    z11 = false;
                }
                if (!z11) {
                    z12 = false;
                }
            }
            if (z12) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : arrayList) {
            Document document2 = (Document) next2;
            if (!document2.isSubmitted() || document2.isRejected()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(next2);
            }
        }
        a aVar = a.f32454a;
        String a10 = c.a(SNSAppViewModel.Companion);
        wg.a.d(aVar, a10, "moveToNextStep: total docs " + list.size() + ", docs left " + arrayList2.size(), (Throwable) null, 4, (Object) null);
        return (Document) z.j0(arrayList2);
    }
}
