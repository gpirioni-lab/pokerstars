package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/domain/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/h;", "a", "Lcom/sumsub/sns/core/data/model/h;", "c", "()Lcom/sumsub/sns/core/data/model/h;", "field", "", "b", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "text", "<init>", "(Lcom/sumsub/sns/core/data/model/h;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h f34846a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f34847b;

    public b(@NotNull h hVar, CharSequence charSequence) {
        this.f34846a = hVar;
        this.f34847b = charSequence;
    }

    @NotNull
    public final h c() {
        return this.f34846a;
    }

    public final CharSequence d() {
        return this.f34847b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f34846a, bVar.f34846a) && Intrinsics.a(this.f34847b, bVar.f34847b);
    }

    public int hashCode() {
        int hashCode = this.f34846a.hashCode() * 31;
        CharSequence charSequence = this.f34847b;
        return hashCode + (charSequence == null ? 0 : charSequence.hashCode());
    }

    @NotNull
    public String toString() {
        return "ApplicantDataError(field=" + this.f34846a + ", text=" + this.f34847b + ')';
    }
}
