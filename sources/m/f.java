package m;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "", "id", "", "name", "description", "consentState", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;)V", "getConsentState", "()Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;", "getDescription", "()Ljava/lang/String;", "getId", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f12169a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f12170b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12171c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final g f12172d;

    public f(@NotNull String str, @NotNull String str2, String str3, @NotNull g gVar) {
        this.f12169a = str;
        this.f12170b = str2;
        this.f12171c = str3;
        this.f12172d = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f12169a, fVar.f12169a) && Intrinsics.a(this.f12170b, fVar.f12170b) && Intrinsics.a(this.f12171c, fVar.f12171c) && this.f12172d == fVar.f12172d;
    }

    public int hashCode() {
        int hashCode = ((this.f12169a.hashCode() * 31) + this.f12170b.hashCode()) * 31;
        String str = this.f12171c;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f12172d.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDKItem(id=" + this.f12169a + ", name=" + this.f12170b + ", description=" + this.f12171c + ", consentState=" + this.f12172d + ')';
    }
}
