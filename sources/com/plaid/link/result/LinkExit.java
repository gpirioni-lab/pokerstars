package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.da;
import com.plaid.internal.k9;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001d\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/plaid/link/result/LinkExit;", "Lcom/plaid/link/result/LinkResult;", "error", "Lcom/plaid/link/result/LinkError;", "metadata", "Lcom/plaid/link/result/LinkExitMetadata;", "(Lcom/plaid/link/result/LinkError;Lcom/plaid/link/result/LinkExitMetadata;)V", "getError", "()Lcom/plaid/link/result/LinkError;", "getMetadata", "()Lcom/plaid/link/result/LinkExitMetadata;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkExit implements LinkResult {
    @NotNull
    public static final Parcelable.Creator<LinkExit> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final LinkError error;
    @NotNull
    private final LinkExitMetadata metadata;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/plaid/link/result/LinkExit$Companion;", "", "()V", "fromMap", "Lcom/plaid/link/result/LinkExit;", "linkData", "", "", "fromMap$link_sdk_release", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkExit fromMap$link_sdk_release(@NotNull Map<String, String> map) {
            LinkError linkError;
            boolean z10;
            LinkInstitution linkInstitution;
            if (map.get("error_code") != null) {
                linkError = new LinkError(LinkErrorCode.Companion.convert(k9.a(map, "error_code", (String) null, 2)), k9.a(map, "error_message", (String) null, 2), k9.a(map, "error_display_message", (String) null, 2), k9.a(map, "error_json", (String) null, 2));
            } else {
                linkError = null;
            }
            LinkExitMetadataStatus fromString = LinkExitMetadataStatus.Companion.fromString(k9.a(map, "status", (String) null, 2));
            String a10 = k9.a(map, "institution_id", (String) null, 2);
            String a11 = k9.a(map, "institution_name", (String) null, 2);
            boolean z11 = false;
            if (a10 == null || a10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (a11 == null || a11.length() == 0) {
                    z11 = true;
                }
                if (!z11) {
                    linkInstitution = new LinkInstitution(a10, a11);
                    return new LinkExit(linkError, new LinkExitMetadata(fromString, linkInstitution, k9.a(map, "link_session_id", (String) null, 2), k9.a(map, "request_id", (String) null, 2), k9.a(map, "metadata_json", (String) null, 2)));
                }
            }
            linkInstitution = null;
            return new LinkExit(linkError, new LinkExitMetadata(fromString, linkInstitution, k9.a(map, "link_session_id", (String) null, 2), k9.a(map, "request_id", (String) null, 2), k9.a(map, "metadata_json", (String) null, 2)));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkExit> {
        @NotNull
        public final LinkExit createFromParcel(@NotNull Parcel parcel) {
            return new LinkExit(parcel.readInt() == 0 ? null : LinkError.CREATOR.createFromParcel(parcel), LinkExitMetadata.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        public final LinkExit[] newArray(int i10) {
            return new LinkExit[i10];
        }
    }

    public LinkExit() {
        this((LinkError) null, (LinkExitMetadata) null, 3, (DefaultConstructorMarker) null);
    }

    public LinkExit(LinkError linkError, @NotNull LinkExitMetadata linkExitMetadata) {
        this.error = linkError;
        this.metadata = linkExitMetadata;
    }

    public static /* synthetic */ LinkExit copy$default(LinkExit linkExit, LinkError linkError, LinkExitMetadata linkExitMetadata, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            linkError = linkExit.error;
        }
        if ((i10 & 2) != 0) {
            linkExitMetadata = linkExit.metadata;
        }
        return linkExit.copy(linkError, linkExitMetadata);
    }

    public final LinkError component1() {
        return this.error;
    }

    @NotNull
    public final LinkExitMetadata component2() {
        return this.metadata;
    }

    @NotNull
    public final LinkExit copy(LinkError linkError, @NotNull LinkExitMetadata linkExitMetadata) {
        return new LinkExit(linkError, linkExitMetadata);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkExit)) {
            return false;
        }
        LinkExit linkExit = (LinkExit) obj;
        return Intrinsics.a(this.error, linkExit.error) && Intrinsics.a(this.metadata, linkExit.metadata);
    }

    public final LinkError getError() {
        return this.error;
    }

    @NotNull
    public final LinkExitMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        LinkError linkError = this.error;
        return this.metadata.hashCode() + ((linkError == null ? 0 : linkError.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkExit(error=");
        a10.append(this.error);
        a10.append(", metadata=");
        a10.append(this.metadata);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        LinkError linkError = this.error;
        if (linkError == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            linkError.writeToParcel(parcel, i10);
        }
        this.metadata.writeToParcel(parcel, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkExit(LinkError linkError, LinkExitMetadata linkExitMetadata, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : linkError, (i10 & 2) != 0 ? new LinkExitMetadata((LinkExitMetadataStatus) null, (LinkInstitution) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : linkExitMetadata);
    }
}
