package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.b0;
import com.plaid.internal.da;
import com.plaid.link.result.LinkErrorCode;
import com.plaid.link.result.LinkErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 !2\u00020\u0001:\u0001!B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\""}, d2 = {"Lcom/plaid/link/result/LinkError;", "Landroid/os/Parcelable;", "errorCode", "Lcom/plaid/link/result/LinkErrorCode;", "errorMessage", "", "displayMessage", "errorJson", "(Lcom/plaid/link/result/LinkErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayMessage", "()Ljava/lang/String;", "getErrorCode", "()Lcom/plaid/link/result/LinkErrorCode;", "getErrorJson", "getErrorMessage", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkError implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkError> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final String displayMessage;
    @NotNull
    private final LinkErrorCode errorCode;
    private final String errorJson;
    @NotNull
    private final String errorMessage;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/plaid/link/result/LinkError$Companion;", "", "()V", "fromException", "Lcom/plaid/link/result/LinkError;", "exception", "", "fromException$link_sdk_release", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkError fromException$link_sdk_release(Throwable th2) {
            String str;
            String str2;
            String str3;
            String str4 = "Internal Error";
            if (th2 == null || (str = th2.getMessage()) == null) {
                str = str4;
            }
            if (th2 != null) {
                str4 = th2.getClass().getSimpleName();
            }
            LinkErrorCode.INTERNAL_ERROR internal_error = new LinkErrorCode.INTERNAL_ERROR(str, new LinkErrorType.INTERNAL_ERROR_TYPE(str4));
            if (th2 == null || (str2 = th2.getLocalizedMessage()) == null) {
                str2 = "Internal exception occurred";
            }
            String str5 = str2;
            if (th2 == null || (str3 = th2.getMessage()) == null) {
                str3 = "An unknown error occurred, please try again later";
            }
            return new LinkError(internal_error, str5, str3, (String) null, 8, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkError> {
        @NotNull
        public final LinkError createFromParcel(@NotNull Parcel parcel) {
            return new LinkError((LinkErrorCode) parcel.readParcelable(LinkError.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final LinkError[] newArray(int i10) {
            return new LinkError[i10];
        }
    }

    public LinkError(@NotNull LinkErrorCode linkErrorCode, @NotNull String str, String str2, String str3) {
        this.errorCode = linkErrorCode;
        this.errorMessage = str;
        this.displayMessage = str2;
        this.errorJson = str3;
    }

    public static /* synthetic */ LinkError copy$default(LinkError linkError, LinkErrorCode linkErrorCode, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            linkErrorCode = linkError.errorCode;
        }
        if ((i10 & 2) != 0) {
            str = linkError.errorMessage;
        }
        if ((i10 & 4) != 0) {
            str2 = linkError.displayMessage;
        }
        if ((i10 & 8) != 0) {
            str3 = linkError.errorJson;
        }
        return linkError.copy(linkErrorCode, str, str2, str3);
    }

    @NotNull
    public final LinkErrorCode component1() {
        return this.errorCode;
    }

    @NotNull
    public final String component2() {
        return this.errorMessage;
    }

    public final String component3() {
        return this.displayMessage;
    }

    public final String component4() {
        return this.errorJson;
    }

    @NotNull
    public final LinkError copy(@NotNull LinkErrorCode linkErrorCode, @NotNull String str, String str2, String str3) {
        return new LinkError(linkErrorCode, str, str2, str3);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkError)) {
            return false;
        }
        LinkError linkError = (LinkError) obj;
        return Intrinsics.a(this.errorCode, linkError.errorCode) && Intrinsics.a(this.errorMessage, linkError.errorMessage) && Intrinsics.a(this.displayMessage, linkError.displayMessage) && Intrinsics.a(this.errorJson, linkError.errorJson);
    }

    public final String getDisplayMessage() {
        return this.displayMessage;
    }

    @NotNull
    public final LinkErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorJson() {
        return this.errorJson;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int a10 = b0.a(this.errorMessage, this.errorCode.hashCode() * 31, 31);
        String str = this.displayMessage;
        int i10 = 0;
        int hashCode = (a10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorJson;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkError(errorCode=");
        a10.append(this.errorCode);
        a10.append(", errorMessage=");
        a10.append(this.errorMessage);
        a10.append(", displayMessage=");
        a10.append(this.displayMessage);
        a10.append(", errorJson=");
        a10.append(this.errorJson);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.errorCode, i10);
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.displayMessage);
        parcel.writeString(this.errorJson);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkError(LinkErrorCode linkErrorCode, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkErrorCode, str, str2, (i10 & 8) != 0 ? null : str3);
    }
}
