package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/model/l;", "Ljava/util/Comparator;", "Lcom/sumsub/sns/core/data/model/Document;", "Lkotlin/Comparator;", "document1", "document2", "", "a", "Lcom/sumsub/sns/core/data/model/g;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "", "Lcom/sumsub/sns/core/data/model/DocumentType;", "b", "Ljava/util/List;", "updateDocSetOrder", "<init>", "(Lcom/sumsub/sns/core/data/model/g;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class l implements Comparator<Document> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f33862a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<DocumentType> f33863b;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f33864a;

        public a(List list) {
            this.f33864a = list;
        }

        public final int compare(T t10, T t11) {
            return b.a(Integer.valueOf(this.f33864a.contains(((DocumentType) t10).c()) ^ true ? 1 : 0), Integer.valueOf(this.f33864a.contains(((DocumentType) t11).c()) ^ true ? 1 : 0));
        }
    }

    public l(@NotNull g gVar) {
        this.f33862a = gVar;
        List<g.c.a> g10 = gVar.G().g();
        List arrayList = new ArrayList(s.u(g10, 10));
        for (g.c.a m10 : g10) {
            arrayList.add(m10.m().c());
        }
        List j10 = !this.f33862a.G().k() ? null : this.f33862a.G().j();
        arrayList = j10 != null ? j10 : arrayList;
        List<g.c.a> g11 = this.f33862a.G().g();
        ArrayList arrayList2 = new ArrayList(s.u(g11, 10));
        for (g.c.a m11 : g11) {
            arrayList2.add(m11.m());
        }
        this.f33863b = z.L0(arrayList2, new a(arrayList));
    }

    /* renamed from: a */
    public int compare(Document document, Document document2) {
        int i10;
        int i11 = 0;
        int i12 = -1;
        if (document != null) {
            Iterator<DocumentType> it = this.f33863b.iterator();
            i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.a(it.next(), document.getType())) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        i10 = -1;
        if (document2 != null) {
            Iterator<DocumentType> it2 = this.f33863b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (Intrinsics.a(it2.next(), document2.getType())) {
                    i12 = i11;
                    break;
                } else {
                    i11++;
                }
            }
        }
        return i10 - i12;
    }
}
