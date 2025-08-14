package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.link.result.LinkAccountType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B\u001b\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype;", "Landroid/os/Parcelable;", "json", "", "accountType", "Lcom/plaid/link/result/LinkAccountType;", "(Ljava/lang/String;Lcom/plaid/link/result/LinkAccountType;)V", "getAccountType", "()Lcom/plaid/link/result/LinkAccountType;", "getJson", "()Ljava/lang/String;", "CREDIT", "Companion", "DEPOSITORY", "INVESTMENT", "LOAN_SUBTYPE", "OTHER", "UNKNOWN", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "Lcom/plaid/link/result/LinkAccountSubtype$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$UNKNOWN;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LinkAccountSubtype implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<LinkAccountType, Map<String, LinkAccountSubtype>>> accountTypeToMap$delegate = o.a(LinkAccountSubtype$Companion$accountTypeToMap$2.INSTANCE);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, CREDIT>> creditMap$delegate = o.a(LinkAccountSubtype$Companion$creditMap$2.INSTANCE);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, DEPOSITORY>> depositoryMap$delegate = o.a(LinkAccountSubtype$Companion$depositoryMap$2.INSTANCE);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, INVESTMENT>> investmentMap$delegate = o.a(LinkAccountSubtype$Companion$investmentMap$2.INSTANCE);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, LOAN_SUBTYPE>> loanMap$delegate = o.a(LinkAccountSubtype$Companion$loanMap$2.INSTANCE);
    @NotNull
    private final LinkAccountType accountType;
    @NotNull
    private final String json;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0005\u0006\u0007B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$CREDIT;", "Lcom/plaid/link/result/LinkAccountSubtype;", "json", "", "(Ljava/lang/String;)V", "ALL", "CREDIT_CARD", "PAYPAL_CREDIT", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$CREDIT_CARD;", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$PAYPAL_CREDIT;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class CREDIT extends LinkAccountSubtype {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ALL extends CREDIT {
            @NotNull
            public static final Parcelable.Creator<ALL> CREATOR = new Creator();
            @NotNull
            public static final ALL INSTANCE = new ALL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ALL> {
                @NotNull
                public final ALL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ALL.INSTANCE;
                }

                @NotNull
                public final ALL[] newArray(int i10) {
                    return new ALL[i10];
                }
            }

            private ALL() {
                super("all", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$CREDIT_CARD;", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CREDIT_CARD extends CREDIT {
            @NotNull
            public static final Parcelable.Creator<CREDIT_CARD> CREATOR = new Creator();
            @NotNull
            public static final CREDIT_CARD INSTANCE = new CREDIT_CARD();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CREDIT_CARD> {
                @NotNull
                public final CREDIT_CARD createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CREDIT_CARD.INSTANCE;
                }

                @NotNull
                public final CREDIT_CARD[] newArray(int i10) {
                    return new CREDIT_CARD[i10];
                }
            }

            private CREDIT_CARD() {
                super("credit card", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$CREDIT$PAYPAL_CREDIT;", "Lcom/plaid/link/result/LinkAccountSubtype$CREDIT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PAYPAL_CREDIT extends CREDIT {
            @NotNull
            public static final Parcelable.Creator<PAYPAL_CREDIT> CREATOR = new Creator();
            @NotNull
            public static final PAYPAL_CREDIT INSTANCE = new PAYPAL_CREDIT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PAYPAL_CREDIT> {
                @NotNull
                public final PAYPAL_CREDIT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PAYPAL_CREDIT.INSTANCE;
                }

                @NotNull
                public final PAYPAL_CREDIT[] newArray(int i10) {
                    return new PAYPAL_CREDIT[i10];
                }
            }

            private PAYPAL_CREDIT() {
                super("paypal", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        private CREDIT(String str) {
            super(str, LinkAccountType.CREDIT.INSTANCE, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ CREDIT(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R3\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00070\u00078BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00078BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR'\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00078BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00078BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR'\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00078BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$Companion;", "", "", "subtypeJson", "accountTypeJson", "Lcom/plaid/link/result/LinkAccountSubtype;", "convert", "", "Lcom/plaid/link/result/LinkAccountType;", "accountTypeToMap$delegate", "Lsk/m;", "getAccountTypeToMap", "()Ljava/util/Map;", "accountTypeToMap", "creditMap$delegate", "getCreditMap", "creditMap", "depositoryMap$delegate", "getDepositoryMap", "depositoryMap", "investmentMap$delegate", "getInvestmentMap", "investmentMap", "loanMap$delegate", "getLoanMap", "loanMap", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<LinkAccountType, Map<String, LinkAccountSubtype>> getAccountTypeToMap() {
            return (Map) LinkAccountSubtype.accountTypeToMap$delegate.getValue();
        }

        /* access modifiers changed from: private */
        public final Map<String, LinkAccountSubtype> getCreditMap() {
            return (Map) LinkAccountSubtype.creditMap$delegate.getValue();
        }

        /* access modifiers changed from: private */
        public final Map<String, LinkAccountSubtype> getDepositoryMap() {
            return (Map) LinkAccountSubtype.depositoryMap$delegate.getValue();
        }

        /* access modifiers changed from: private */
        public final Map<String, LinkAccountSubtype> getInvestmentMap() {
            return (Map) LinkAccountSubtype.investmentMap$delegate.getValue();
        }

        /* access modifiers changed from: private */
        public final Map<String, LinkAccountSubtype> getLoanMap() {
            return (Map) LinkAccountSubtype.loanMap$delegate.getValue();
        }

        @NotNull
        public final LinkAccountSubtype convert(String str, String str2) {
            LinkAccountSubtype linkAccountSubtype;
            LinkAccountType.Companion companion = LinkAccountType.Companion;
            if (str2 == null) {
                str2 = "";
            }
            LinkAccountType convert = companion.convert(str2);
            if (Intrinsics.a(convert, LinkAccountType.OTHER.INSTANCE)) {
                return OTHER.C0342OTHER.INSTANCE;
            }
            Map map = getAccountTypeToMap().get(convert);
            if (map == null) {
                linkAccountSubtype = null;
            } else {
                linkAccountSubtype = (LinkAccountSubtype) map.get(str);
            }
            if (linkAccountSubtype == null) {
                if (str == null) {
                    str = "";
                }
                linkAccountSubtype = new UNKNOWN(str, convert);
            }
            return linkAccountSubtype;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "Lcom/plaid/link/result/LinkAccountSubtype;", "json", "", "(Ljava/lang/String;)V", "ALL", "CASH_MANAGEMENT", "CD", "CHECKING", "EBT", "HSA", "MONEY_MARKET", "PAYPAL", "PREPAID", "SAVINGS", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CASH_MANAGEMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CD;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CHECKING;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$EBT;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$HSA;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$MONEY_MARKET;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$PAYPAL;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$PREPAID;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$SAVINGS;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class DEPOSITORY extends LinkAccountSubtype {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ALL extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<ALL> CREATOR = new Creator();
            @NotNull
            public static final ALL INSTANCE = new ALL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ALL> {
                @NotNull
                public final ALL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ALL.INSTANCE;
                }

                @NotNull
                public final ALL[] newArray(int i10) {
                    return new ALL[i10];
                }
            }

            private ALL() {
                super("all", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CASH_MANAGEMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CASH_MANAGEMENT extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<CASH_MANAGEMENT> CREATOR = new Creator();
            @NotNull
            public static final CASH_MANAGEMENT INSTANCE = new CASH_MANAGEMENT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CASH_MANAGEMENT> {
                @NotNull
                public final CASH_MANAGEMENT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CASH_MANAGEMENT.INSTANCE;
                }

                @NotNull
                public final CASH_MANAGEMENT[] newArray(int i10) {
                    return new CASH_MANAGEMENT[i10];
                }
            }

            private CASH_MANAGEMENT() {
                super("cash management", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CD;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CD extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<CD> CREATOR = new Creator();
            @NotNull
            public static final CD INSTANCE = new CD();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CD> {
                @NotNull
                public final CD createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CD.INSTANCE;
                }

                @NotNull
                public final CD[] newArray(int i10) {
                    return new CD[i10];
                }
            }

            private CD() {
                super("cd", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$CHECKING;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CHECKING extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<CHECKING> CREATOR = new Creator();
            @NotNull
            public static final CHECKING INSTANCE = new CHECKING();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CHECKING> {
                @NotNull
                public final CHECKING createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CHECKING.INSTANCE;
                }

                @NotNull
                public final CHECKING[] newArray(int i10) {
                    return new CHECKING[i10];
                }
            }

            private CHECKING() {
                super("checking", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$EBT;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class EBT extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<EBT> CREATOR = new Creator();
            @NotNull
            public static final EBT INSTANCE = new EBT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<EBT> {
                @NotNull
                public final EBT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return EBT.INSTANCE;
                }

                @NotNull
                public final EBT[] newArray(int i10) {
                    return new EBT[i10];
                }
            }

            private EBT() {
                super("ebt", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$HSA;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class HSA extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<HSA> CREATOR = new Creator();
            @NotNull
            public static final HSA INSTANCE = new HSA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<HSA> {
                @NotNull
                public final HSA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return HSA.INSTANCE;
                }

                @NotNull
                public final HSA[] newArray(int i10) {
                    return new HSA[i10];
                }
            }

            private HSA() {
                super("hsa", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$MONEY_MARKET;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class MONEY_MARKET extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<MONEY_MARKET> CREATOR = new Creator();
            @NotNull
            public static final MONEY_MARKET INSTANCE = new MONEY_MARKET();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MONEY_MARKET> {
                @NotNull
                public final MONEY_MARKET createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return MONEY_MARKET.INSTANCE;
                }

                @NotNull
                public final MONEY_MARKET[] newArray(int i10) {
                    return new MONEY_MARKET[i10];
                }
            }

            private MONEY_MARKET() {
                super("money market", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$PAYPAL;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PAYPAL extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<PAYPAL> CREATOR = new Creator();
            @NotNull
            public static final PAYPAL INSTANCE = new PAYPAL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PAYPAL> {
                @NotNull
                public final PAYPAL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PAYPAL.INSTANCE;
                }

                @NotNull
                public final PAYPAL[] newArray(int i10) {
                    return new PAYPAL[i10];
                }
            }

            private PAYPAL() {
                super("paypal", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$PREPAID;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PREPAID extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<PREPAID> CREATOR = new Creator();
            @NotNull
            public static final PREPAID INSTANCE = new PREPAID();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PREPAID> {
                @NotNull
                public final PREPAID createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PREPAID.INSTANCE;
                }

                @NotNull
                public final PREPAID[] newArray(int i10) {
                    return new PREPAID[i10];
                }
            }

            private PREPAID() {
                super("prepaid", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY$SAVINGS;", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SAVINGS extends DEPOSITORY {
            @NotNull
            public static final Parcelable.Creator<SAVINGS> CREATOR = new Creator();
            @NotNull
            public static final SAVINGS INSTANCE = new SAVINGS();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SAVINGS> {
                @NotNull
                public final SAVINGS createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return SAVINGS.INSTANCE;
                }

                @NotNull
                public final SAVINGS[] newArray(int i10) {
                    return new SAVINGS[i10];
                }
            }

            private SAVINGS() {
                super("savings", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        private DEPOSITORY(String str) {
            super(str, LinkAccountType.DEPOSITORY.INSTANCE, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ DEPOSITORY(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    @Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:.\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./012B\u0011\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001.3456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`¨\u0006a"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "Lcom/plaid/link/result/LinkAccountSubtype;", "json", "", "(Ljava/lang/String;)V", "ALL", "BROKERAGE", "CASH_ISA", "EDUCATION_SAVINGS_ACCOUNT", "FIXED_ANNUITY", "GIC", "HEALTH_REIMBURSEMENT_ARRANGEMENT", "HSA", "INVESTMENT_401A", "INVESTMENT_401K", "INVESTMENT_403B", "INVESTMENT_457B", "INVESTMENT_529", "IRA", "ISA", "KEOGH", "LIF", "LIRA", "LRIF", "LRSP", "MUTUAL_FUND", "NON_TAXABLE_BROKERAGE_ACCOUNTT", "OTHER", "PENSION", "PRIF", "PROFIT_SHARING_PLAN", "QSHR", "RDSP", "RESP", "RETIREMENT", "RLIF", "ROTH", "ROTH_401K", "RRIF", "RRSP", "SARSEP", "SEP_IRA", "SIMPLE_IRA", "SIPP", "STOCK_PLAN", "TFSA", "THRIFT_SAVINGS_PLAN", "TRUST", "UGMA", "UTMA", "VARIABLE_ANNUITY", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$BROKERAGE;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$CASH_ISA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$EDUCATION_SAVINGS_ACCOUNT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$FIXED_ANNUITY;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$GIC;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$HEALTH_REIMBURSEMENT_ARRANGEMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$HSA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_401A;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_401K;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_403B;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_457B;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_529;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ISA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$KEOGH;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LIRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LRSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$MUTUAL_FUND;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$NON_TAXABLE_BROKERAGE_ACCOUNTT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PENSION;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PROFIT_SHARING_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$QSHR;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RDSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RESP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RETIREMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RLIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ROTH;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ROTH_401K;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RRSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SARSEP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SEP_IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SIMPLE_IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SIPP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$STOCK_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$TFSA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$THRIFT_SAVINGS_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$TRUST;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$UGMA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$UTMA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$VARIABLE_ANNUITY;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class INVESTMENT extends LinkAccountSubtype {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ALL extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<ALL> CREATOR = new Creator();
            @NotNull
            public static final ALL INSTANCE = new ALL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ALL> {
                @NotNull
                public final ALL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ALL.INSTANCE;
                }

                @NotNull
                public final ALL[] newArray(int i10) {
                    return new ALL[i10];
                }
            }

            private ALL() {
                super("all", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$BROKERAGE;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class BROKERAGE extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<BROKERAGE> CREATOR = new Creator();
            @NotNull
            public static final BROKERAGE INSTANCE = new BROKERAGE();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<BROKERAGE> {
                @NotNull
                public final BROKERAGE createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return BROKERAGE.INSTANCE;
                }

                @NotNull
                public final BROKERAGE[] newArray(int i10) {
                    return new BROKERAGE[i10];
                }
            }

            private BROKERAGE() {
                super("brokerage", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$CASH_ISA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CASH_ISA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<CASH_ISA> CREATOR = new Creator();
            @NotNull
            public static final CASH_ISA INSTANCE = new CASH_ISA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CASH_ISA> {
                @NotNull
                public final CASH_ISA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CASH_ISA.INSTANCE;
                }

                @NotNull
                public final CASH_ISA[] newArray(int i10) {
                    return new CASH_ISA[i10];
                }
            }

            private CASH_ISA() {
                super("cash isa", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$EDUCATION_SAVINGS_ACCOUNT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class EDUCATION_SAVINGS_ACCOUNT extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<EDUCATION_SAVINGS_ACCOUNT> CREATOR = new Creator();
            @NotNull
            public static final EDUCATION_SAVINGS_ACCOUNT INSTANCE = new EDUCATION_SAVINGS_ACCOUNT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<EDUCATION_SAVINGS_ACCOUNT> {
                @NotNull
                public final EDUCATION_SAVINGS_ACCOUNT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return EDUCATION_SAVINGS_ACCOUNT.INSTANCE;
                }

                @NotNull
                public final EDUCATION_SAVINGS_ACCOUNT[] newArray(int i10) {
                    return new EDUCATION_SAVINGS_ACCOUNT[i10];
                }
            }

            private EDUCATION_SAVINGS_ACCOUNT() {
                super("education savings account", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$FIXED_ANNUITY;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class FIXED_ANNUITY extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<FIXED_ANNUITY> CREATOR = new Creator();
            @NotNull
            public static final FIXED_ANNUITY INSTANCE = new FIXED_ANNUITY();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<FIXED_ANNUITY> {
                @NotNull
                public final FIXED_ANNUITY createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return FIXED_ANNUITY.INSTANCE;
                }

                @NotNull
                public final FIXED_ANNUITY[] newArray(int i10) {
                    return new FIXED_ANNUITY[i10];
                }
            }

            private FIXED_ANNUITY() {
                super("fixed annuity", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$GIC;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class GIC extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<GIC> CREATOR = new Creator();
            @NotNull
            public static final GIC INSTANCE = new GIC();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<GIC> {
                @NotNull
                public final GIC createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return GIC.INSTANCE;
                }

                @NotNull
                public final GIC[] newArray(int i10) {
                    return new GIC[i10];
                }
            }

            private GIC() {
                super("gic", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$HEALTH_REIMBURSEMENT_ARRANGEMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class HEALTH_REIMBURSEMENT_ARRANGEMENT extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<HEALTH_REIMBURSEMENT_ARRANGEMENT> CREATOR = new Creator();
            @NotNull
            public static final HEALTH_REIMBURSEMENT_ARRANGEMENT INSTANCE = new HEALTH_REIMBURSEMENT_ARRANGEMENT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<HEALTH_REIMBURSEMENT_ARRANGEMENT> {
                @NotNull
                public final HEALTH_REIMBURSEMENT_ARRANGEMENT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return HEALTH_REIMBURSEMENT_ARRANGEMENT.INSTANCE;
                }

                @NotNull
                public final HEALTH_REIMBURSEMENT_ARRANGEMENT[] newArray(int i10) {
                    return new HEALTH_REIMBURSEMENT_ARRANGEMENT[i10];
                }
            }

            private HEALTH_REIMBURSEMENT_ARRANGEMENT() {
                super("health reimbursement arrangement", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$HSA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class HSA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<HSA> CREATOR = new Creator();
            @NotNull
            public static final HSA INSTANCE = new HSA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<HSA> {
                @NotNull
                public final HSA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return HSA.INSTANCE;
                }

                @NotNull
                public final HSA[] newArray(int i10) {
                    return new HSA[i10];
                }
            }

            private HSA() {
                super("hsa", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_401A;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class INVESTMENT_401A extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<INVESTMENT_401A> CREATOR = new Creator();
            @NotNull
            public static final INVESTMENT_401A INSTANCE = new INVESTMENT_401A();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<INVESTMENT_401A> {
                @NotNull
                public final INVESTMENT_401A createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return INVESTMENT_401A.INSTANCE;
                }

                @NotNull
                public final INVESTMENT_401A[] newArray(int i10) {
                    return new INVESTMENT_401A[i10];
                }
            }

            private INVESTMENT_401A() {
                super("401a", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_401K;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class INVESTMENT_401K extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<INVESTMENT_401K> CREATOR = new Creator();
            @NotNull
            public static final INVESTMENT_401K INSTANCE = new INVESTMENT_401K();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<INVESTMENT_401K> {
                @NotNull
                public final INVESTMENT_401K createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return INVESTMENT_401K.INSTANCE;
                }

                @NotNull
                public final INVESTMENT_401K[] newArray(int i10) {
                    return new INVESTMENT_401K[i10];
                }
            }

            private INVESTMENT_401K() {
                super("401k", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_403B;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class INVESTMENT_403B extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<INVESTMENT_403B> CREATOR = new Creator();
            @NotNull
            public static final INVESTMENT_403B INSTANCE = new INVESTMENT_403B();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<INVESTMENT_403B> {
                @NotNull
                public final INVESTMENT_403B createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return INVESTMENT_403B.INSTANCE;
                }

                @NotNull
                public final INVESTMENT_403B[] newArray(int i10) {
                    return new INVESTMENT_403B[i10];
                }
            }

            private INVESTMENT_403B() {
                super("403B", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_457B;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class INVESTMENT_457B extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<INVESTMENT_457B> CREATOR = new Creator();
            @NotNull
            public static final INVESTMENT_457B INSTANCE = new INVESTMENT_457B();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<INVESTMENT_457B> {
                @NotNull
                public final INVESTMENT_457B createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return INVESTMENT_457B.INSTANCE;
                }

                @NotNull
                public final INVESTMENT_457B[] newArray(int i10) {
                    return new INVESTMENT_457B[i10];
                }
            }

            private INVESTMENT_457B() {
                super("457b", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$INVESTMENT_529;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class INVESTMENT_529 extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<INVESTMENT_529> CREATOR = new Creator();
            @NotNull
            public static final INVESTMENT_529 INSTANCE = new INVESTMENT_529();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<INVESTMENT_529> {
                @NotNull
                public final INVESTMENT_529 createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return INVESTMENT_529.INSTANCE;
                }

                @NotNull
                public final INVESTMENT_529[] newArray(int i10) {
                    return new INVESTMENT_529[i10];
                }
            }

            private INVESTMENT_529() {
                super("529", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class IRA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<IRA> CREATOR = new Creator();
            @NotNull
            public static final IRA INSTANCE = new IRA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<IRA> {
                @NotNull
                public final IRA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return IRA.INSTANCE;
                }

                @NotNull
                public final IRA[] newArray(int i10) {
                    return new IRA[i10];
                }
            }

            private IRA() {
                super("ira", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ISA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ISA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<ISA> CREATOR = new Creator();
            @NotNull
            public static final ISA INSTANCE = new ISA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ISA> {
                @NotNull
                public final ISA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ISA.INSTANCE;
                }

                @NotNull
                public final ISA[] newArray(int i10) {
                    return new ISA[i10];
                }
            }

            private ISA() {
                super("isa", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$KEOGH;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class KEOGH extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<KEOGH> CREATOR = new Creator();
            @NotNull
            public static final KEOGH INSTANCE = new KEOGH();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<KEOGH> {
                @NotNull
                public final KEOGH createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return KEOGH.INSTANCE;
                }

                @NotNull
                public final KEOGH[] newArray(int i10) {
                    return new KEOGH[i10];
                }
            }

            private KEOGH() {
                super("keogh", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LIF extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<LIF> CREATOR = new Creator();
            @NotNull
            public static final LIF INSTANCE = new LIF();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LIF> {
                @NotNull
                public final LIF createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LIF.INSTANCE;
                }

                @NotNull
                public final LIF[] newArray(int i10) {
                    return new LIF[i10];
                }
            }

            private LIF() {
                super("lif", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LIRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LIRA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<LIRA> CREATOR = new Creator();
            @NotNull
            public static final LIRA INSTANCE = new LIRA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LIRA> {
                @NotNull
                public final LIRA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LIRA.INSTANCE;
                }

                @NotNull
                public final LIRA[] newArray(int i10) {
                    return new LIRA[i10];
                }
            }

            private LIRA() {
                super("lira", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LRIF extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<LRIF> CREATOR = new Creator();
            @NotNull
            public static final LRIF INSTANCE = new LRIF();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LRIF> {
                @NotNull
                public final LRIF createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LRIF.INSTANCE;
                }

                @NotNull
                public final LRIF[] newArray(int i10) {
                    return new LRIF[i10];
                }
            }

            private LRIF() {
                super("lrif", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$LRSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LRSP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<LRSP> CREATOR = new Creator();
            @NotNull
            public static final LRSP INSTANCE = new LRSP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LRSP> {
                @NotNull
                public final LRSP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LRSP.INSTANCE;
                }

                @NotNull
                public final LRSP[] newArray(int i10) {
                    return new LRSP[i10];
                }
            }

            private LRSP() {
                super("lrsp", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$MUTUAL_FUND;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class MUTUAL_FUND extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<MUTUAL_FUND> CREATOR = new Creator();
            @NotNull
            public static final MUTUAL_FUND INSTANCE = new MUTUAL_FUND();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MUTUAL_FUND> {
                @NotNull
                public final MUTUAL_FUND createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return MUTUAL_FUND.INSTANCE;
                }

                @NotNull
                public final MUTUAL_FUND[] newArray(int i10) {
                    return new MUTUAL_FUND[i10];
                }
            }

            private MUTUAL_FUND() {
                super("mutual fund", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$NON_TAXABLE_BROKERAGE_ACCOUNTT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class NON_TAXABLE_BROKERAGE_ACCOUNTT extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<NON_TAXABLE_BROKERAGE_ACCOUNTT> CREATOR = new Creator();
            @NotNull
            public static final NON_TAXABLE_BROKERAGE_ACCOUNTT INSTANCE = new NON_TAXABLE_BROKERAGE_ACCOUNTT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<NON_TAXABLE_BROKERAGE_ACCOUNTT> {
                @NotNull
                public final NON_TAXABLE_BROKERAGE_ACCOUNTT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return NON_TAXABLE_BROKERAGE_ACCOUNTT.INSTANCE;
                }

                @NotNull
                public final NON_TAXABLE_BROKERAGE_ACCOUNTT[] newArray(int i10) {
                    return new NON_TAXABLE_BROKERAGE_ACCOUNTT[i10];
                }
            }

            private NON_TAXABLE_BROKERAGE_ACCOUNTT() {
                super("non-taxable brokerage account", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class OTHER extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<OTHER> CREATOR = new Creator();
            @NotNull
            public static final OTHER INSTANCE = new OTHER();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<OTHER> {
                @NotNull
                public final OTHER createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return OTHER.INSTANCE;
                }

                @NotNull
                public final OTHER[] newArray(int i10) {
                    return new OTHER[i10];
                }
            }

            private OTHER() {
                super("other", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PENSION;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PENSION extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<PENSION> CREATOR = new Creator();
            @NotNull
            public static final PENSION INSTANCE = new PENSION();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PENSION> {
                @NotNull
                public final PENSION createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PENSION.INSTANCE;
                }

                @NotNull
                public final PENSION[] newArray(int i10) {
                    return new PENSION[i10];
                }
            }

            private PENSION() {
                super("pension", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PRIF extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<PRIF> CREATOR = new Creator();
            @NotNull
            public static final PRIF INSTANCE = new PRIF();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PRIF> {
                @NotNull
                public final PRIF createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PRIF.INSTANCE;
                }

                @NotNull
                public final PRIF[] newArray(int i10) {
                    return new PRIF[i10];
                }
            }

            private PRIF() {
                super("prif", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$PROFIT_SHARING_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class PROFIT_SHARING_PLAN extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<PROFIT_SHARING_PLAN> CREATOR = new Creator();
            @NotNull
            public static final PROFIT_SHARING_PLAN INSTANCE = new PROFIT_SHARING_PLAN();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PROFIT_SHARING_PLAN> {
                @NotNull
                public final PROFIT_SHARING_PLAN createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return PROFIT_SHARING_PLAN.INSTANCE;
                }

                @NotNull
                public final PROFIT_SHARING_PLAN[] newArray(int i10) {
                    return new PROFIT_SHARING_PLAN[i10];
                }
            }

            private PROFIT_SHARING_PLAN() {
                super("profit sharing plan", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$QSHR;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class QSHR extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<QSHR> CREATOR = new Creator();
            @NotNull
            public static final QSHR INSTANCE = new QSHR();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<QSHR> {
                @NotNull
                public final QSHR createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return QSHR.INSTANCE;
                }

                @NotNull
                public final QSHR[] newArray(int i10) {
                    return new QSHR[i10];
                }
            }

            private QSHR() {
                super("qshr", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RDSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RDSP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RDSP> CREATOR = new Creator();
            @NotNull
            public static final RDSP INSTANCE = new RDSP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RDSP> {
                @NotNull
                public final RDSP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RDSP.INSTANCE;
                }

                @NotNull
                public final RDSP[] newArray(int i10) {
                    return new RDSP[i10];
                }
            }

            private RDSP() {
                super("rdsp", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RESP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RESP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RESP> CREATOR = new Creator();
            @NotNull
            public static final RESP INSTANCE = new RESP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RESP> {
                @NotNull
                public final RESP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RESP.INSTANCE;
                }

                @NotNull
                public final RESP[] newArray(int i10) {
                    return new RESP[i10];
                }
            }

            private RESP() {
                super("resp", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RETIREMENT;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RETIREMENT extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RETIREMENT> CREATOR = new Creator();
            @NotNull
            public static final RETIREMENT INSTANCE = new RETIREMENT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RETIREMENT> {
                @NotNull
                public final RETIREMENT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RETIREMENT.INSTANCE;
                }

                @NotNull
                public final RETIREMENT[] newArray(int i10) {
                    return new RETIREMENT[i10];
                }
            }

            private RETIREMENT() {
                super("retirement", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RLIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RLIF extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RLIF> CREATOR = new Creator();
            @NotNull
            public static final RLIF INSTANCE = new RLIF();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RLIF> {
                @NotNull
                public final RLIF createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RLIF.INSTANCE;
                }

                @NotNull
                public final RLIF[] newArray(int i10) {
                    return new RLIF[i10];
                }
            }

            private RLIF() {
                super("rlif", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ROTH;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ROTH extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<ROTH> CREATOR = new Creator();
            @NotNull
            public static final ROTH INSTANCE = new ROTH();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ROTH> {
                @NotNull
                public final ROTH createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ROTH.INSTANCE;
                }

                @NotNull
                public final ROTH[] newArray(int i10) {
                    return new ROTH[i10];
                }
            }

            private ROTH() {
                super("roth", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$ROTH_401K;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ROTH_401K extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<ROTH_401K> CREATOR = new Creator();
            @NotNull
            public static final ROTH_401K INSTANCE = new ROTH_401K();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ROTH_401K> {
                @NotNull
                public final ROTH_401K createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ROTH_401K.INSTANCE;
                }

                @NotNull
                public final ROTH_401K[] newArray(int i10) {
                    return new ROTH_401K[i10];
                }
            }

            private ROTH_401K() {
                super("roth 401k", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RRIF;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RRIF extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RRIF> CREATOR = new Creator();
            @NotNull
            public static final RRIF INSTANCE = new RRIF();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RRIF> {
                @NotNull
                public final RRIF createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RRIF.INSTANCE;
                }

                @NotNull
                public final RRIF[] newArray(int i10) {
                    return new RRIF[i10];
                }
            }

            private RRIF() {
                super("rrif", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$RRSP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class RRSP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<RRSP> CREATOR = new Creator();
            @NotNull
            public static final RRSP INSTANCE = new RRSP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<RRSP> {
                @NotNull
                public final RRSP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return RRSP.INSTANCE;
                }

                @NotNull
                public final RRSP[] newArray(int i10) {
                    return new RRSP[i10];
                }
            }

            private RRSP() {
                super("rrsp", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SARSEP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SARSEP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<SARSEP> CREATOR = new Creator();
            @NotNull
            public static final SARSEP INSTANCE = new SARSEP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SARSEP> {
                @NotNull
                public final SARSEP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return SARSEP.INSTANCE;
                }

                @NotNull
                public final SARSEP[] newArray(int i10) {
                    return new SARSEP[i10];
                }
            }

            private SARSEP() {
                super("sarsep", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SEP_IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SEP_IRA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<SEP_IRA> CREATOR = new Creator();
            @NotNull
            public static final SEP_IRA INSTANCE = new SEP_IRA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SEP_IRA> {
                @NotNull
                public final SEP_IRA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return SEP_IRA.INSTANCE;
                }

                @NotNull
                public final SEP_IRA[] newArray(int i10) {
                    return new SEP_IRA[i10];
                }
            }

            private SEP_IRA() {
                super("sep ira", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SIMPLE_IRA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SIMPLE_IRA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<SIMPLE_IRA> CREATOR = new Creator();
            @NotNull
            public static final SIMPLE_IRA INSTANCE = new SIMPLE_IRA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SIMPLE_IRA> {
                @NotNull
                public final SIMPLE_IRA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return SIMPLE_IRA.INSTANCE;
                }

                @NotNull
                public final SIMPLE_IRA[] newArray(int i10) {
                    return new SIMPLE_IRA[i10];
                }
            }

            private SIMPLE_IRA() {
                super("simple ira", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$SIPP;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class SIPP extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<SIPP> CREATOR = new Creator();
            @NotNull
            public static final SIPP INSTANCE = new SIPP();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<SIPP> {
                @NotNull
                public final SIPP createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return SIPP.INSTANCE;
                }

                @NotNull
                public final SIPP[] newArray(int i10) {
                    return new SIPP[i10];
                }
            }

            private SIPP() {
                super("sipp", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$STOCK_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class STOCK_PLAN extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<STOCK_PLAN> CREATOR = new Creator();
            @NotNull
            public static final STOCK_PLAN INSTANCE = new STOCK_PLAN();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<STOCK_PLAN> {
                @NotNull
                public final STOCK_PLAN createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return STOCK_PLAN.INSTANCE;
                }

                @NotNull
                public final STOCK_PLAN[] newArray(int i10) {
                    return new STOCK_PLAN[i10];
                }
            }

            private STOCK_PLAN() {
                super("stock plan", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$TFSA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class TFSA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<TFSA> CREATOR = new Creator();
            @NotNull
            public static final TFSA INSTANCE = new TFSA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<TFSA> {
                @NotNull
                public final TFSA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return TFSA.INSTANCE;
                }

                @NotNull
                public final TFSA[] newArray(int i10) {
                    return new TFSA[i10];
                }
            }

            private TFSA() {
                super("tfsa", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$THRIFT_SAVINGS_PLAN;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class THRIFT_SAVINGS_PLAN extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<THRIFT_SAVINGS_PLAN> CREATOR = new Creator();
            @NotNull
            public static final THRIFT_SAVINGS_PLAN INSTANCE = new THRIFT_SAVINGS_PLAN();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<THRIFT_SAVINGS_PLAN> {
                @NotNull
                public final THRIFT_SAVINGS_PLAN createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return THRIFT_SAVINGS_PLAN.INSTANCE;
                }

                @NotNull
                public final THRIFT_SAVINGS_PLAN[] newArray(int i10) {
                    return new THRIFT_SAVINGS_PLAN[i10];
                }
            }

            private THRIFT_SAVINGS_PLAN() {
                super("thrift savings plan", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$TRUST;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class TRUST extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<TRUST> CREATOR = new Creator();
            @NotNull
            public static final TRUST INSTANCE = new TRUST();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<TRUST> {
                @NotNull
                public final TRUST createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return TRUST.INSTANCE;
                }

                @NotNull
                public final TRUST[] newArray(int i10) {
                    return new TRUST[i10];
                }
            }

            private TRUST() {
                super("trust", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$UGMA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class UGMA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<UGMA> CREATOR = new Creator();
            @NotNull
            public static final UGMA INSTANCE = new UGMA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<UGMA> {
                @NotNull
                public final UGMA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return UGMA.INSTANCE;
                }

                @NotNull
                public final UGMA[] newArray(int i10) {
                    return new UGMA[i10];
                }
            }

            private UGMA() {
                super("ugma", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$UTMA;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class UTMA extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<UTMA> CREATOR = new Creator();
            @NotNull
            public static final UTMA INSTANCE = new UTMA();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<UTMA> {
                @NotNull
                public final UTMA createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return UTMA.INSTANCE;
                }

                @NotNull
                public final UTMA[] newArray(int i10) {
                    return new UTMA[i10];
                }
            }

            private UTMA() {
                super("utma", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT$VARIABLE_ANNUITY;", "Lcom/plaid/link/result/LinkAccountSubtype$INVESTMENT;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class VARIABLE_ANNUITY extends INVESTMENT {
            @NotNull
            public static final Parcelable.Creator<VARIABLE_ANNUITY> CREATOR = new Creator();
            @NotNull
            public static final VARIABLE_ANNUITY INSTANCE = new VARIABLE_ANNUITY();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<VARIABLE_ANNUITY> {
                @NotNull
                public final VARIABLE_ANNUITY createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return VARIABLE_ANNUITY.INSTANCE;
                }

                @NotNull
                public final VARIABLE_ANNUITY[] newArray(int i10) {
                    return new VARIABLE_ANNUITY[i10];
                }
            }

            private VARIABLE_ANNUITY() {
                super("variable annuity", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        private INVESTMENT(String str) {
            super(str, LinkAccountType.INVESTMENT.INSTANCE, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ INVESTMENT(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ INVESTMENT(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\r\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "Lcom/plaid/link/result/LinkAccountSubtype;", "json", "", "(Ljava/lang/String;)V", "ALL", "AUTO", "BUSINESS", "COMMERCIAL", "CONSTRUCTION", "CONSUMER", "HOME_EQUITY", "LINE_OF_CREDIT", "LOAN", "MORTGAGE", "OTHER", "OVERDRAFT", "STUDENT", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$AUTO;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$BUSINESS;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$COMMERCIAL;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$CONSTRUCTION;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$CONSUMER;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$HOME_EQUITY;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$LINE_OF_CREDIT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$LOAN;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$MORTGAGE;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$OVERDRAFT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$STUDENT;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class LOAN_SUBTYPE extends LinkAccountSubtype {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$ALL;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ALL extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<ALL> CREATOR = new Creator();
            @NotNull
            public static final ALL INSTANCE = new ALL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ALL> {
                @NotNull
                public final ALL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return ALL.INSTANCE;
                }

                @NotNull
                public final ALL[] newArray(int i10) {
                    return new ALL[i10];
                }
            }

            private ALL() {
                super("all", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$AUTO;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class AUTO extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<AUTO> CREATOR = new Creator();
            @NotNull
            public static final AUTO INSTANCE = new AUTO();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<AUTO> {
                @NotNull
                public final AUTO createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return AUTO.INSTANCE;
                }

                @NotNull
                public final AUTO[] newArray(int i10) {
                    return new AUTO[i10];
                }
            }

            private AUTO() {
                super(TtmlNode.TEXT_EMPHASIS_AUTO, (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$BUSINESS;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class BUSINESS extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<BUSINESS> CREATOR = new Creator();
            @NotNull
            public static final BUSINESS INSTANCE = new BUSINESS();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<BUSINESS> {
                @NotNull
                public final BUSINESS createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return BUSINESS.INSTANCE;
                }

                @NotNull
                public final BUSINESS[] newArray(int i10) {
                    return new BUSINESS[i10];
                }
            }

            private BUSINESS() {
                super("business", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$COMMERCIAL;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class COMMERCIAL extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<COMMERCIAL> CREATOR = new Creator();
            @NotNull
            public static final COMMERCIAL INSTANCE = new COMMERCIAL();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<COMMERCIAL> {
                @NotNull
                public final COMMERCIAL createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return COMMERCIAL.INSTANCE;
                }

                @NotNull
                public final COMMERCIAL[] newArray(int i10) {
                    return new COMMERCIAL[i10];
                }
            }

            private COMMERCIAL() {
                super("commercial", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$CONSTRUCTION;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CONSTRUCTION extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<CONSTRUCTION> CREATOR = new Creator();
            @NotNull
            public static final CONSTRUCTION INSTANCE = new CONSTRUCTION();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CONSTRUCTION> {
                @NotNull
                public final CONSTRUCTION createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CONSTRUCTION.INSTANCE;
                }

                @NotNull
                public final CONSTRUCTION[] newArray(int i10) {
                    return new CONSTRUCTION[i10];
                }
            }

            private CONSTRUCTION() {
                super("construction", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$CONSUMER;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class CONSUMER extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<CONSUMER> CREATOR = new Creator();
            @NotNull
            public static final CONSUMER INSTANCE = new CONSUMER();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<CONSUMER> {
                @NotNull
                public final CONSUMER createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return CONSUMER.INSTANCE;
                }

                @NotNull
                public final CONSUMER[] newArray(int i10) {
                    return new CONSUMER[i10];
                }
            }

            private CONSUMER() {
                super("consumer", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$HOME_EQUITY;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class HOME_EQUITY extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<HOME_EQUITY> CREATOR = new Creator();
            @NotNull
            public static final HOME_EQUITY INSTANCE = new HOME_EQUITY();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<HOME_EQUITY> {
                @NotNull
                public final HOME_EQUITY createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return HOME_EQUITY.INSTANCE;
                }

                @NotNull
                public final HOME_EQUITY[] newArray(int i10) {
                    return new HOME_EQUITY[i10];
                }
            }

            private HOME_EQUITY() {
                super("home equity", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$LINE_OF_CREDIT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LINE_OF_CREDIT extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<LINE_OF_CREDIT> CREATOR = new Creator();
            @NotNull
            public static final LINE_OF_CREDIT INSTANCE = new LINE_OF_CREDIT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LINE_OF_CREDIT> {
                @NotNull
                public final LINE_OF_CREDIT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LINE_OF_CREDIT.INSTANCE;
                }

                @NotNull
                public final LINE_OF_CREDIT[] newArray(int i10) {
                    return new LINE_OF_CREDIT[i10];
                }
            }

            private LINE_OF_CREDIT() {
                super("line of credit", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$LOAN;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class LOAN extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<LOAN> CREATOR = new Creator();
            @NotNull
            public static final LOAN INSTANCE = new LOAN();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LOAN> {
                @NotNull
                public final LOAN createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return LOAN.INSTANCE;
                }

                @NotNull
                public final LOAN[] newArray(int i10) {
                    return new LOAN[i10];
                }
            }

            private LOAN() {
                super("loan", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$MORTGAGE;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class MORTGAGE extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<MORTGAGE> CREATOR = new Creator();
            @NotNull
            public static final MORTGAGE INSTANCE = new MORTGAGE();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MORTGAGE> {
                @NotNull
                public final MORTGAGE createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return MORTGAGE.INSTANCE;
                }

                @NotNull
                public final MORTGAGE[] newArray(int i10) {
                    return new MORTGAGE[i10];
                }
            }

            private MORTGAGE() {
                super("mortgage", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class OTHER extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<OTHER> CREATOR = new Creator();
            @NotNull
            public static final OTHER INSTANCE = new OTHER();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<OTHER> {
                @NotNull
                public final OTHER createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return OTHER.INSTANCE;
                }

                @NotNull
                public final OTHER[] newArray(int i10) {
                    return new OTHER[i10];
                }
            }

            private OTHER() {
                super("other", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$OVERDRAFT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class OVERDRAFT extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<OVERDRAFT> CREATOR = new Creator();
            @NotNull
            public static final OVERDRAFT INSTANCE = new OVERDRAFT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<OVERDRAFT> {
                @NotNull
                public final OVERDRAFT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return OVERDRAFT.INSTANCE;
                }

                @NotNull
                public final OVERDRAFT[] newArray(int i10) {
                    return new OVERDRAFT[i10];
                }
            }

            private OVERDRAFT() {
                super("overdraft", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE$STUDENT;", "Lcom/plaid/link/result/LinkAccountSubtype$LOAN_SUBTYPE;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class STUDENT extends LOAN_SUBTYPE {
            @NotNull
            public static final Parcelable.Creator<STUDENT> CREATOR = new Creator();
            @NotNull
            public static final STUDENT INSTANCE = new STUDENT();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<STUDENT> {
                @NotNull
                public final STUDENT createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return STUDENT.INSTANCE;
                }

                @NotNull
                public final STUDENT[] newArray(int i10) {
                    return new STUDENT[i10];
                }
            }

            private STUDENT() {
                super("student", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        private LOAN_SUBTYPE(String str) {
            super(str, LinkAccountType.LOAN.INSTANCE, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ LOAN_SUBTYPE(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ LOAN_SUBTYPE(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype;", "json", "", "(Ljava/lang/String;)V", "OTHER", "Lcom/plaid/link/result/LinkAccountSubtype$OTHER$OTHER;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class OTHER extends LinkAccountSubtype {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$OTHER$OTHER;", "Lcom/plaid/link/result/LinkAccountSubtype$OTHER;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* renamed from: com.plaid.link.result.LinkAccountSubtype$OTHER$OTHER  reason: collision with other inner class name */
        public static final class C0342OTHER extends OTHER {
            @NotNull
            public static final Parcelable.Creator<C0342OTHER> CREATOR = new Creator();
            @NotNull
            public static final C0342OTHER INSTANCE = new C0342OTHER();

            @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
            /* renamed from: com.plaid.link.result.LinkAccountSubtype$OTHER$OTHER$Creator */
            public static final class Creator implements Parcelable.Creator<C0342OTHER> {
                @NotNull
                public final C0342OTHER createFromParcel(@NotNull Parcel parcel) {
                    parcel.readInt();
                    return C0342OTHER.INSTANCE;
                }

                @NotNull
                public final C0342OTHER[] newArray(int i10) {
                    return new C0342OTHER[i10];
                }
            }

            private C0342OTHER() {
                super("other", (DefaultConstructorMarker) null);
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeInt(1);
            }
        }

        private OTHER(String str) {
            super(str, LinkAccountType.OTHER.INSTANCE, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ OTHER(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/plaid/link/result/LinkAccountSubtype$UNKNOWN;", "Lcom/plaid/link/result/LinkAccountSubtype;", "name", "", "type", "Lcom/plaid/link/result/LinkAccountType;", "(Ljava/lang/String;Lcom/plaid/link/result/LinkAccountType;)V", "getName", "()Ljava/lang/String;", "getType", "()Lcom/plaid/link/result/LinkAccountType;", "describeContents", "", "equals", "", "other", "", "hashCode", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UNKNOWN extends LinkAccountSubtype {
        @NotNull
        public static final Parcelable.Creator<UNKNOWN> CREATOR = new Creator();
        @NotNull
        private final String name;
        @NotNull
        private final LinkAccountType type;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UNKNOWN> {
            @NotNull
            public final UNKNOWN createFromParcel(@NotNull Parcel parcel) {
                return new UNKNOWN(parcel.readString(), (LinkAccountType) parcel.readParcelable(UNKNOWN.class.getClassLoader()));
            }

            @NotNull
            public final UNKNOWN[] newArray(int i10) {
                return new UNKNOWN[i10];
            }
        }

        public UNKNOWN(@NotNull String str, @NotNull LinkAccountType linkAccountType) {
            super(str, linkAccountType, (DefaultConstructorMarker) null);
            this.name = str;
            this.type = linkAccountType;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            Class<UNKNOWN> cls2 = UNKNOWN.class;
            if (obj == null) {
                cls = null;
            } else {
                cls = obj.getClass();
            }
            if (!Intrinsics.a(cls2, cls)) {
                return false;
            }
            if (obj != null) {
                UNKNOWN unknown = (UNKNOWN) obj;
                if (Intrinsics.a(this.name, unknown.name) && Intrinsics.a(this.type, unknown.type)) {
                    return true;
                }
                return false;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.plaid.link.result.LinkAccountSubtype.UNKNOWN");
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final LinkAccountType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type.hashCode() + (this.name.hashCode() * 31);
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeParcelable(this.type, i10);
        }
    }

    private LinkAccountSubtype(String str, LinkAccountType linkAccountType) {
        this.json = str;
        this.accountType = linkAccountType;
    }

    public /* synthetic */ LinkAccountSubtype(String str, LinkAccountType linkAccountType, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, linkAccountType);
    }

    @NotNull
    public final LinkAccountType getAccountType() {
        return this.accountType;
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkAccountSubtype(String str, LinkAccountType linkAccountType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new LinkAccountType.UNKNOWN("") : linkAccountType, (DefaultConstructorMarker) null);
    }
}
