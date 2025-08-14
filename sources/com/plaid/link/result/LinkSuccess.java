package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.da;
import com.plaid.internal.k9;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/plaid/link/result/LinkSuccess;", "Lcom/plaid/link/result/LinkResult;", "publicToken", "", "metadata", "Lcom/plaid/link/result/LinkSuccessMetadata;", "(Ljava/lang/String;Lcom/plaid/link/result/LinkSuccessMetadata;)V", "getMetadata", "()Lcom/plaid/link/result/LinkSuccessMetadata;", "getPublicToken", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkSuccess implements LinkResult {
    @NotNull
    public static final Parcelable.Creator<LinkSuccess> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final LinkSuccessMetadata metadata;
    @NotNull
    private final String publicToken;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/plaid/link/result/LinkSuccess$Companion;", "", "()V", "fromMap", "Lcom/plaid/link/result/LinkSuccess;", "linkData", "", "", "accounts", "", "Lcom/plaid/link/result/LinkAccount;", "fromMap$link_sdk_release", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkSuccess fromMap$link_sdk_release(@NotNull Map<String, String> map, @NotNull List<LinkAccount> list) {
            boolean z10;
            LinkInstitution linkInstitution = null;
            String a10 = k9.a(map, "public_token", (String) null, 2);
            String a11 = k9.a(map, "institution_id", (String) null, 2);
            String a12 = k9.a(map, "institution_name", (String) null, 2);
            String a13 = k9.a(map, "link_session_id", (String) null, 2);
            String a14 = k9.a(map, "metadata_json", (String) null, 2);
            boolean z11 = false;
            if (a11 == null || a11.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (a12 == null || a12.length() == 0) {
                    z11 = true;
                }
                if (!z11) {
                    linkInstitution = new LinkInstitution(a11, a12);
                }
            }
            return new LinkSuccess(a10, new LinkSuccessMetadata(linkInstitution, list, a13, a14));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkSuccess> {
        @NotNull
        public final LinkSuccess createFromParcel(@NotNull Parcel parcel) {
            return new LinkSuccess(parcel.readString(), LinkSuccessMetadata.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        public final LinkSuccess[] newArray(int i10) {
            return new LinkSuccess[i10];
        }
    }

    public LinkSuccess(@NotNull String str, @NotNull LinkSuccessMetadata linkSuccessMetadata) {
        this.publicToken = str;
        this.metadata = linkSuccessMetadata;
    }

    public static /* synthetic */ LinkSuccess copy$default(LinkSuccess linkSuccess, String str, LinkSuccessMetadata linkSuccessMetadata, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = linkSuccess.publicToken;
        }
        if ((i10 & 2) != 0) {
            linkSuccessMetadata = linkSuccess.metadata;
        }
        return linkSuccess.copy(str, linkSuccessMetadata);
    }

    @NotNull
    public final String component1() {
        return this.publicToken;
    }

    @NotNull
    public final LinkSuccessMetadata component2() {
        return this.metadata;
    }

    @NotNull
    public final LinkSuccess copy(@NotNull String str, @NotNull LinkSuccessMetadata linkSuccessMetadata) {
        return new LinkSuccess(str, linkSuccessMetadata);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkSuccess)) {
            return false;
        }
        LinkSuccess linkSuccess = (LinkSuccess) obj;
        return Intrinsics.a(this.publicToken, linkSuccess.publicToken) && Intrinsics.a(this.metadata, linkSuccess.metadata);
    }

    @NotNull
    public final LinkSuccessMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getPublicToken() {
        return this.publicToken;
    }

    public int hashCode() {
        return this.metadata.hashCode() + (this.publicToken.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkSuccess(publicToken=");
        a10.append(this.publicToken);
        a10.append(", metadata=");
        a10.append(this.metadata);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.publicToken);
        this.metadata.writeToParcel(parcel, i10);
    }
}
