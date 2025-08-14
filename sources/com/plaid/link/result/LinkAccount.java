package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.plaid.internal.da;
import com.plaid.internal.u5;
import com.plaid.internal.w5;
import com.plaid.link.result.LinkAccountSubtype;
import com.plaid.link.result.LinkAccountType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 +2\u00020\u0001:\u0001+BC\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0019\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/plaid/link/result/LinkAccount;", "Landroid/os/Parcelable;", "id", "", "name", "mask", "subtype", "Lcom/plaid/link/result/LinkAccountSubtype;", "verificationStatus", "Lcom/plaid/link/result/LinkAccountVerificationStatus;", "balance", "Lcom/plaid/link/result/LinkAccountBalance;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/plaid/link/result/LinkAccountSubtype;Lcom/plaid/link/result/LinkAccountVerificationStatus;Lcom/plaid/link/result/LinkAccountBalance;)V", "getBalance", "()Lcom/plaid/link/result/LinkAccountBalance;", "getId", "()Ljava/lang/String;", "getMask", "getName", "getSubtype", "()Lcom/plaid/link/result/LinkAccountSubtype;", "getVerificationStatus", "()Lcom/plaid/link/result/LinkAccountVerificationStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Keep
public final class LinkAccount implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkAccount> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String NO_VALUE = "no_value";
    private final LinkAccountBalance balance;
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    private final String f23708id;
    private final String mask;
    private final String name;
    @NotNull
    private final LinkAccountSubtype subtype;
    private final LinkAccountVerificationStatus verificationStatus;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/plaid/link/result/LinkAccount$Companion;", "", "Lcom/plaid/internal/u5;", "account", "Lcom/plaid/link/result/LinkAccount;", "fromResponse$link_sdk_release", "(Lcom/plaid/internal/u5;)Lcom/plaid/link/result/LinkAccount;", "fromResponse", "", "NO_VALUE", "Ljava/lang/String;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkAccount fromResponse$link_sdk_release(@NotNull u5 u5Var) {
            String str;
            String str2;
            String f10 = u5Var.f();
            w5 b10 = u5Var.b();
            if (b10 == null) {
                str = null;
            } else {
                str = b10.a();
            }
            w5 b11 = u5Var.b();
            if (b11 == null) {
                str2 = null;
            } else {
                str2 = b11.b();
            }
            return new LinkAccount(f10, str, str2, LinkAccountSubtype.Companion.convert(u5Var.c(), u5Var.d()), LinkAccountVerificationStatus.Companion.convert(u5Var.e()), LinkAccountBalance.Companion.convert$link_sdk_release(u5Var.a()));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkAccount> {
        @NotNull
        public final LinkAccount createFromParcel(@NotNull Parcel parcel) {
            return new LinkAccount(parcel.readString(), parcel.readString(), parcel.readString(), (LinkAccountSubtype) parcel.readParcelable(LinkAccount.class.getClassLoader()), (LinkAccountVerificationStatus) parcel.readParcelable(LinkAccount.class.getClassLoader()), parcel.readInt() == 0 ? null : LinkAccountBalance.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        public final LinkAccount[] newArray(int i10) {
            return new LinkAccount[i10];
        }
    }

    public LinkAccount(@NotNull String str, String str2, String str3, @NotNull LinkAccountSubtype linkAccountSubtype, LinkAccountVerificationStatus linkAccountVerificationStatus, LinkAccountBalance linkAccountBalance) {
        this.f23708id = str;
        this.name = str2;
        this.mask = str3;
        this.subtype = linkAccountSubtype;
        this.verificationStatus = linkAccountVerificationStatus;
        this.balance = linkAccountBalance;
    }

    public static /* synthetic */ LinkAccount copy$default(LinkAccount linkAccount, String str, String str2, String str3, LinkAccountSubtype linkAccountSubtype, LinkAccountVerificationStatus linkAccountVerificationStatus, LinkAccountBalance linkAccountBalance, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = linkAccount.f23708id;
        }
        if ((i10 & 2) != 0) {
            str2 = linkAccount.name;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = linkAccount.mask;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            linkAccountSubtype = linkAccount.subtype;
        }
        LinkAccountSubtype linkAccountSubtype2 = linkAccountSubtype;
        if ((i10 & 16) != 0) {
            linkAccountVerificationStatus = linkAccount.verificationStatus;
        }
        LinkAccountVerificationStatus linkAccountVerificationStatus2 = linkAccountVerificationStatus;
        if ((i10 & 32) != 0) {
            linkAccountBalance = linkAccount.balance;
        }
        return linkAccount.copy(str, str4, str5, linkAccountSubtype2, linkAccountVerificationStatus2, linkAccountBalance);
    }

    @NotNull
    public final String component1() {
        return this.f23708id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.mask;
    }

    @NotNull
    public final LinkAccountSubtype component4() {
        return this.subtype;
    }

    public final LinkAccountVerificationStatus component5() {
        return this.verificationStatus;
    }

    public final LinkAccountBalance component6() {
        return this.balance;
    }

    @NotNull
    public final LinkAccount copy(@NotNull String str, String str2, String str3, @NotNull LinkAccountSubtype linkAccountSubtype, LinkAccountVerificationStatus linkAccountVerificationStatus, LinkAccountBalance linkAccountBalance) {
        return new LinkAccount(str, str2, str3, linkAccountSubtype, linkAccountVerificationStatus, linkAccountBalance);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkAccount)) {
            return false;
        }
        LinkAccount linkAccount = (LinkAccount) obj;
        return Intrinsics.a(this.f23708id, linkAccount.f23708id) && Intrinsics.a(this.name, linkAccount.name) && Intrinsics.a(this.mask, linkAccount.mask) && Intrinsics.a(this.subtype, linkAccount.subtype) && Intrinsics.a(this.verificationStatus, linkAccount.verificationStatus) && Intrinsics.a(this.balance, linkAccount.balance);
    }

    public final LinkAccountBalance getBalance() {
        return this.balance;
    }

    @NotNull
    public final String getId() {
        return this.f23708id;
    }

    public final String getMask() {
        return this.mask;
    }

    public final String getName() {
        return this.name;
    }

    @NotNull
    public final LinkAccountSubtype getSubtype() {
        return this.subtype;
    }

    public final LinkAccountVerificationStatus getVerificationStatus() {
        return this.verificationStatus;
    }

    public int hashCode() {
        int hashCode = this.f23708id.hashCode() * 31;
        String str = this.name;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mask;
        int hashCode3 = (this.subtype.hashCode() + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        LinkAccountVerificationStatus linkAccountVerificationStatus = this.verificationStatus;
        int hashCode4 = (hashCode3 + (linkAccountVerificationStatus == null ? 0 : linkAccountVerificationStatus.hashCode())) * 31;
        LinkAccountBalance linkAccountBalance = this.balance;
        if (linkAccountBalance != null) {
            i10 = linkAccountBalance.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkAccount(id=");
        a10.append(this.f23708id);
        a10.append(", name=");
        a10.append(this.name);
        a10.append(", mask=");
        a10.append(this.mask);
        a10.append(", subtype=");
        a10.append(this.subtype);
        a10.append(", verificationStatus=");
        a10.append(this.verificationStatus);
        a10.append(", balance=");
        a10.append(this.balance);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f23708id);
        parcel.writeString(this.name);
        parcel.writeString(this.mask);
        parcel.writeParcelable(this.subtype, i10);
        parcel.writeParcelable(this.verificationStatus, i10);
        LinkAccountBalance linkAccountBalance = this.balance;
        if (linkAccountBalance == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        linkAccountBalance.writeToParcel(parcel, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkAccount(String str, String str2, String str3, LinkAccountSubtype linkAccountSubtype, LinkAccountVerificationStatus linkAccountVerificationStatus, LinkAccountBalance linkAccountBalance, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? new LinkAccountSubtype.UNKNOWN("", new LinkAccountType.UNKNOWN("")) : linkAccountSubtype, linkAccountVerificationStatus, (i10 & 32) != 0 ? null : linkAccountBalance);
    }
}
