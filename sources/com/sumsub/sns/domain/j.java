package com.sumsub.sns.domain;

import com.sumsub.sns.core.data.model.remote.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/domain/j;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "label", "Lcom/sumsub/sns/core/data/model/remote/n;", "b", "Lcom/sumsub/sns/core/data/model/remote/n;", "h", "()Lcom/sumsub/sns/core/data/model/remote/n;", "tinInfo", "c", "f", "hint", "d", "e", "example", "<init>", "(Ljava/lang/CharSequence;Lcom/sumsub/sns/core/data/model/remote/n;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f34926a;

    /* renamed from: b  reason: collision with root package name */
    private final n f34927b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f34928c;

    /* renamed from: d  reason: collision with root package name */
    private final CharSequence f34929d;

    public j(CharSequence charSequence, n nVar, CharSequence charSequence2, CharSequence charSequence3) {
        this.f34926a = charSequence;
        this.f34927b = nVar;
        this.f34928c = charSequence2;
        this.f34929d = charSequence3;
    }

    public final CharSequence e() {
        return this.f34929d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.a(this.f34926a, jVar.f34926a) && Intrinsics.a(this.f34927b, jVar.f34927b) && Intrinsics.a(this.f34928c, jVar.f34928c) && Intrinsics.a(this.f34929d, jVar.f34929d);
    }

    public final CharSequence f() {
        return this.f34928c;
    }

    public final CharSequence g() {
        return this.f34926a;
    }

    public int hashCode() {
        CharSequence charSequence = this.f34926a;
        int i10 = 0;
        int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        n nVar = this.f34927b;
        int hashCode2 = (hashCode + (nVar == null ? 0 : nVar.hashCode())) * 31;
        CharSequence charSequence2 = this.f34928c;
        int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.f34929d;
        if (charSequence3 != null) {
            i10 = charSequence3.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        return "Tin(label=" + this.f34926a + ", tinInfo=" + this.f34927b + ", hint=" + this.f34928c + ", example=" + this.f34929d + ')';
    }
}
