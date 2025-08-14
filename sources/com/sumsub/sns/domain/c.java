package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.model.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015j\u0002`\u001b\u0012 \b\u0002\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00150\u0015¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0015j\u0002`\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R/\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00150\u00158\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019¨\u0006$"}, d2 = {"Lcom/sumsub/sns/domain/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/g;", "a", "Lcom/sumsub/sns/core/data/model/g;", "g", "()Lcom/sumsub/sns/core/data/model/g;", "applicant", "Lcom/sumsub/sns/core/data/model/e;", "b", "Lcom/sumsub/sns/core/data/model/e;", "f", "()Lcom/sumsub/sns/core/data/model/e;", "appConfig", "", "c", "Ljava/util/Map;", "j", "()Ljava/util/Map;", "genders", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "d", "h", "countries", "e", "i", "countryStates", "<init>", "(Lcom/sumsub/sns/core/data/model/g;Lcom/sumsub/sns/core/data/model/e;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final g f34848a;

    /* renamed from: b  reason: collision with root package name */
    private final e f34849b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f34850c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, String> f34851d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Map<String, String>> f34852e;

    public c() {
        this((g) null, (e) null, (Map) null, (Map) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    public c(g gVar, e eVar, @NotNull Map<String, String> map, @NotNull Map<String, String> map2, @NotNull Map<String, ? extends Map<String, String>> map3) {
        this.f34848a = gVar;
        this.f34849b = eVar;
        this.f34850c = map;
        this.f34851d = map2;
        this.f34852e = map3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f34848a, cVar.f34848a) && Intrinsics.a(this.f34849b, cVar.f34849b) && Intrinsics.a(this.f34850c, cVar.f34850c) && Intrinsics.a(this.f34851d, cVar.f34851d) && Intrinsics.a(this.f34852e, cVar.f34852e);
    }

    public final e f() {
        return this.f34849b;
    }

    public final g g() {
        return this.f34848a;
    }

    @NotNull
    public final Map<String, String> h() {
        return this.f34851d;
    }

    public int hashCode() {
        g gVar = this.f34848a;
        int i10 = 0;
        int hashCode = (gVar == null ? 0 : gVar.hashCode()) * 31;
        e eVar = this.f34849b;
        if (eVar != null) {
            i10 = eVar.hashCode();
        }
        return ((((((hashCode + i10) * 31) + this.f34850c.hashCode()) * 31) + this.f34851d.hashCode()) * 31) + this.f34852e.hashCode();
    }

    @NotNull
    public final Map<String, Map<String, String>> i() {
        return this.f34852e;
    }

    @NotNull
    public final Map<String, String> j() {
        return this.f34850c;
    }

    @NotNull
    public String toString() {
        return "ApplicantDataResources(applicant=" + this.f34848a + ", appConfig=" + this.f34849b + ", genders=" + this.f34850c + ", countries=" + this.f34851d + ", countryStates=" + this.f34852e + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(com.sumsub.sns.core.data.model.g r4, com.sumsub.sns.core.data.model.e r5, java.util.Map r6, java.util.Map r7, java.util.Map r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L_0x0007
            r10 = r0
            goto L_0x0008
        L_0x0007:
            r10 = r4
        L_0x0008:
            r4 = r9 & 2
            if (r4 == 0) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r0 = r5
        L_0x000e:
            r4 = r9 & 4
            if (r4 == 0) goto L_0x0016
            java.util.Map r6 = kotlin.collections.n0.i()
        L_0x0016:
            r1 = r6
            r4 = r9 & 8
            if (r4 == 0) goto L_0x001f
            java.util.Map r7 = kotlin.collections.n0.i()
        L_0x001f:
            r2 = r7
            r4 = r9 & 16
            if (r4 == 0) goto L_0x0028
            java.util.Map r8 = kotlin.collections.n0.i()
        L_0x0028:
            r9 = r8
            r4 = r3
            r5 = r10
            r6 = r0
            r7 = r1
            r8 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.domain.c.<init>(com.sumsub.sns.core.data.model.g, com.sumsub.sns.core.data.model.e, java.util.Map, java.util.Map, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
