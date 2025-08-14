package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b!\u0010\f¨\u0006%"}, d2 = {"Lcom/sumsub/sns/core/data/model/r;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "applicantId", "Lcom/sumsub/sns/core/data/model/Document;", "b", "Lcom/sumsub/sns/core/data/model/Document;", "j", "()Lcom/sumsub/sns/core/data/model/Document;", "document", "c", "k", "idDocType", "d", "i", "country", "e", "n", "mrtdSeed", "f", "m", "mrtdDataFilesToRead", "g", "l", "imageId", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/model/Document;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33896a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Document f33897b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33898c;

    /* renamed from: d  reason: collision with root package name */
    private final String f33899d;

    /* renamed from: e  reason: collision with root package name */
    private final String f33900e;

    /* renamed from: f  reason: collision with root package name */
    private final String f33901f;

    /* renamed from: g  reason: collision with root package name */
    private final String f33902g;

    public r(@NotNull String str, @NotNull Document document, String str2, String str3, String str4, String str5, String str6) {
        this.f33896a = str;
        this.f33897b = document;
        this.f33898c = str2;
        this.f33899d = str3;
        this.f33900e = str4;
        this.f33901f = str5;
        this.f33902g = str6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.a(this.f33896a, rVar.f33896a) && Intrinsics.a(this.f33897b, rVar.f33897b) && Intrinsics.a(this.f33898c, rVar.f33898c) && Intrinsics.a(this.f33899d, rVar.f33899d) && Intrinsics.a(this.f33900e, rVar.f33900e) && Intrinsics.a(this.f33901f, rVar.f33901f) && Intrinsics.a(this.f33902g, rVar.f33902g);
    }

    @NotNull
    public final String h() {
        return this.f33896a;
    }

    public int hashCode() {
        int hashCode = ((this.f33896a.hashCode() * 31) + this.f33897b.hashCode()) * 31;
        String str = this.f33898c;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33899d;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33900e;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33901f;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f33902g;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode5 + i10;
    }

    public final String i() {
        return this.f33899d;
    }

    @NotNull
    public final Document j() {
        return this.f33897b;
    }

    public final String k() {
        return this.f33898c;
    }

    public final String l() {
        return this.f33902g;
    }

    public final String m() {
        return this.f33901f;
    }

    public final String n() {
        return this.f33900e;
    }

    @NotNull
    public String toString() {
        return "MRTDDocument(applicantId=" + this.f33896a + ", document=" + this.f33897b + ", idDocType=" + this.f33898c + ", country=" + this.f33899d + ", mrtdSeed=" + this.f33900e + ", mrtdDataFilesToRead=" + this.f33901f + ", imageId=" + this.f33902g + ')';
    }
}
