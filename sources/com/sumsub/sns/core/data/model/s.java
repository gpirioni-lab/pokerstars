package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.remote.response.c;
import com.sumsub.sns.core.data.model.remote.response.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/data/model/s;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/remote/response/c;", "a", "Lcom/sumsub/sns/core/data/model/remote/response/c;", "e", "()Lcom/sumsub/sns/core/data/model/remote/response/c;", "review", "", "Lcom/sumsub/sns/core/data/model/Document;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "documents", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "c", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "f", "()Lcom/sumsub/sns/core/data/model/remote/response/h;", "workflowStatus", "<init>", "(Lcom/sumsub/sns/core/data/model/remote/response/c;Ljava/util/List;Lcom/sumsub/sns/core/data/model/remote/response/h;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class s {

    /* renamed from: a  reason: collision with root package name */
    private final c f34114a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Document> f34115b;

    /* renamed from: c  reason: collision with root package name */
    private final h f34116c;

    public s(c cVar, @NotNull List<Document> list, h hVar) {
        this.f34114a = cVar;
        this.f34115b = list;
        this.f34116c = hVar;
    }

    @NotNull
    public final List<Document> d() {
        return this.f34115b;
    }

    public final c e() {
        return this.f34114a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.a(this.f34114a, sVar.f34114a) && Intrinsics.a(this.f34115b, sVar.f34115b) && Intrinsics.a(this.f34116c, sVar.f34116c);
    }

    public final h f() {
        return this.f34116c;
    }

    public int hashCode() {
        c cVar = this.f34114a;
        int i10 = 0;
        int hashCode = (((cVar == null ? 0 : cVar.hashCode()) * 31) + this.f34115b.hashCode()) * 31;
        h hVar = this.f34116c;
        if (hVar != null) {
            i10 = hVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "RequiredIdDocStatus(review=" + this.f34114a + ", documents=" + this.f34115b + ", workflowStatus=" + this.f34116c + ')';
    }
}
