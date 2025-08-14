package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.b0;
import com.plaid.internal.da;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006$"}, d2 = {"Lcom/plaid/link/result/LinkSuccessMetadata;", "Landroid/os/Parcelable;", "institution", "Lcom/plaid/link/result/LinkInstitution;", "accounts", "", "Lcom/plaid/link/result/LinkAccount;", "linkSessionId", "", "metadataJson", "(Lcom/plaid/link/result/LinkInstitution;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAccounts", "()Ljava/util/List;", "getInstitution", "()Lcom/plaid/link/result/LinkInstitution;", "getLinkSessionId", "()Ljava/lang/String;", "getMetadataJson", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkSuccessMetadata implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkSuccessMetadata> CREATOR = new Creator();
    @NotNull
    private final List<LinkAccount> accounts;
    private final LinkInstitution institution;
    @NotNull
    private final String linkSessionId;
    @NotNull
    private final String metadataJson;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkSuccessMetadata> {
        @NotNull
        public final LinkSuccessMetadata createFromParcel(@NotNull Parcel parcel) {
            LinkInstitution createFromParcel = parcel.readInt() == 0 ? null : LinkInstitution.CREATOR.createFromParcel(parcel);
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                arrayList.add(LinkAccount.CREATOR.createFromParcel(parcel));
            }
            return new LinkSuccessMetadata(createFromParcel, arrayList, parcel.readString(), parcel.readString());
        }

        @NotNull
        public final LinkSuccessMetadata[] newArray(int i10) {
            return new LinkSuccessMetadata[i10];
        }
    }

    public LinkSuccessMetadata(LinkInstitution linkInstitution, @NotNull List<LinkAccount> list, @NotNull String str, @NotNull String str2) {
        this.institution = linkInstitution;
        this.accounts = list;
        this.linkSessionId = str;
        this.metadataJson = str2;
    }

    public static /* synthetic */ LinkSuccessMetadata copy$default(LinkSuccessMetadata linkSuccessMetadata, LinkInstitution linkInstitution, List<LinkAccount> list, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            linkInstitution = linkSuccessMetadata.institution;
        }
        if ((i10 & 2) != 0) {
            list = linkSuccessMetadata.accounts;
        }
        if ((i10 & 4) != 0) {
            str = linkSuccessMetadata.linkSessionId;
        }
        if ((i10 & 8) != 0) {
            str2 = linkSuccessMetadata.metadataJson;
        }
        return linkSuccessMetadata.copy(linkInstitution, list, str, str2);
    }

    public final LinkInstitution component1() {
        return this.institution;
    }

    @NotNull
    public final List<LinkAccount> component2() {
        return this.accounts;
    }

    @NotNull
    public final String component3() {
        return this.linkSessionId;
    }

    @NotNull
    public final String component4() {
        return this.metadataJson;
    }

    @NotNull
    public final LinkSuccessMetadata copy(LinkInstitution linkInstitution, @NotNull List<LinkAccount> list, @NotNull String str, @NotNull String str2) {
        return new LinkSuccessMetadata(linkInstitution, list, str, str2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkSuccessMetadata)) {
            return false;
        }
        LinkSuccessMetadata linkSuccessMetadata = (LinkSuccessMetadata) obj;
        return Intrinsics.a(this.institution, linkSuccessMetadata.institution) && Intrinsics.a(this.accounts, linkSuccessMetadata.accounts) && Intrinsics.a(this.linkSessionId, linkSuccessMetadata.linkSessionId) && Intrinsics.a(this.metadataJson, linkSuccessMetadata.metadataJson);
    }

    @NotNull
    public final List<LinkAccount> getAccounts() {
        return this.accounts;
    }

    public final LinkInstitution getInstitution() {
        return this.institution;
    }

    @NotNull
    public final String getLinkSessionId() {
        return this.linkSessionId;
    }

    @NotNull
    public final String getMetadataJson() {
        return this.metadataJson;
    }

    public int hashCode() {
        LinkInstitution linkInstitution = this.institution;
        int hashCode = linkInstitution == null ? 0 : linkInstitution.hashCode();
        return this.metadataJson.hashCode() + b0.a(this.linkSessionId, (this.accounts.hashCode() + (hashCode * 31)) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkSuccessMetadata(institution=");
        a10.append(this.institution);
        a10.append(", accounts=");
        a10.append(this.accounts);
        a10.append(", linkSessionId=");
        a10.append(this.linkSessionId);
        a10.append(", metadataJson=");
        a10.append(this.metadataJson);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        LinkInstitution linkInstitution = this.institution;
        if (linkInstitution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            linkInstitution.writeToParcel(parcel, i10);
        }
        List<LinkAccount> list = this.accounts;
        parcel.writeInt(list.size());
        for (LinkAccount writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.linkSessionId);
        parcel.writeString(this.metadataJson);
    }
}
