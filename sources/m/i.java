package m;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "", "id", "", "name", "consentState", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItemConsentState;", "(Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItemConsentState;)V", "getConsentState", "()Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItemConsentState;", "setConsentState", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItemConsentState;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f12194a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f12195b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public j f12196c;

    public i(@NotNull String str, @NotNull String str2, @NotNull j jVar) {
        this.f12194a = str;
        this.f12195b = str2;
        this.f12196c = jVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f12194a, iVar.f12194a) && Intrinsics.a(this.f12195b, iVar.f12195b) && this.f12196c == iVar.f12196c;
    }

    public int hashCode() {
        return (((this.f12194a.hashCode() * 31) + this.f12195b.hashCode()) * 31) + this.f12196c.hashCode();
    }

    @NotNull
    public String toString() {
        return "VendorItem(id=" + this.f12194a + ", name=" + this.f12195b + ", consentState=" + this.f12196c + ')';
    }
}
