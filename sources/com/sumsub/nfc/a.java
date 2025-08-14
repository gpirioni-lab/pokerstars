package com.sumsub.nfc;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jmrtd.PassportService;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/nfc/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "d", "()Z", "usePace", "", "", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "files", "<init>", "(ZLjava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f32629a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Short> f32630b;

    public a() {
        this(false, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public a(boolean z10, @NotNull List<Short> list) {
        this.f32629a = z10;
        this.f32630b = list;
    }

    @NotNull
    public final List<Short> c() {
        return this.f32630b;
    }

    public final boolean d() {
        return this.f32629a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f32629a == aVar.f32629a && Intrinsics.a(this.f32630b, aVar.f32630b);
    }

    public int hashCode() {
        boolean z10 = this.f32629a;
        if (z10) {
            z10 = true;
        }
        return ((z10 ? 1 : 0) * true) + this.f32630b.hashCode();
    }

    @NotNull
    public String toString() {
        return "NfcConfig(usePace=" + this.f32629a + ", files=" + this.f32630b + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? r.m(Short.valueOf(PassportService.EF_COM), (short) 285, Short.valueOf(PassportService.EF_DG1), Short.valueOf(PassportService.EF_DG2)) : list);
    }
}
