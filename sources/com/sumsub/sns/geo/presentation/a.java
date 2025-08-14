package com.sumsub.sns.geo.presentation;

import com.sumsub.sns.core.data.model.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u0006 "}, d2 = {"Lcom/sumsub/sns/geo/presentation/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/h$d;", "a", "Lcom/sumsub/sns/core/data/model/h$d;", "g", "()Lcom/sumsub/sns/core/data/model/h$d;", "field", "", "b", "Ljava/lang/CharSequence;", "j", "()Ljava/lang/CharSequence;", "value", "c", "i", "title", "d", "h", "hint", "e", "f", "error", "<init>", "(Lcom/sumsub/sns/core/data/model/h$d;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h.d f35011a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f35012b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f35013c;

    /* renamed from: d  reason: collision with root package name */
    private final CharSequence f35014d;

    /* renamed from: e  reason: collision with root package name */
    private final CharSequence f35015e;

    public a(@NotNull h.d dVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        this.f35011a = dVar;
        this.f35012b = charSequence;
        this.f35013c = charSequence2;
        this.f35014d = charSequence3;
        this.f35015e = charSequence4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f35011a, aVar.f35011a) && Intrinsics.a(this.f35012b, aVar.f35012b) && Intrinsics.a(this.f35013c, aVar.f35013c) && Intrinsics.a(this.f35014d, aVar.f35014d) && Intrinsics.a(this.f35015e, aVar.f35015e);
    }

    public final CharSequence f() {
        return this.f35015e;
    }

    @NotNull
    public final h.d g() {
        return this.f35011a;
    }

    public final CharSequence h() {
        return this.f35014d;
    }

    public int hashCode() {
        int hashCode = this.f35011a.hashCode() * 31;
        CharSequence charSequence = this.f35012b;
        int i10 = 0;
        int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.f35013c;
        int hashCode3 = (hashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.f35014d;
        int hashCode4 = (hashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.f35015e;
        if (charSequence4 != null) {
            i10 = charSequence4.hashCode();
        }
        return hashCode4 + i10;
    }

    public final CharSequence i() {
        return this.f35013c;
    }

    public final CharSequence j() {
        return this.f35012b;
    }

    @NotNull
    public String toString() {
        return "LocationItem(field=" + this.f35011a + ", value=" + this.f35012b + ", title=" + this.f35013c + ", hint=" + this.f35014d + ", error=" + this.f35015e + ')';
    }
}
