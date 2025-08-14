package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \b2\u00020\u0001:\u0007\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/plaid/link/result/LinkAccountType;", "Landroid/os/Parcelable;", "json", "", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "CREDIT", "Companion", "DEPOSITORY", "INVESTMENT", "LOAN", "OTHER", "UNKNOWN", "Lcom/plaid/link/result/LinkAccountType$CREDIT;", "Lcom/plaid/link/result/LinkAccountType$DEPOSITORY;", "Lcom/plaid/link/result/LinkAccountType$INVESTMENT;", "Lcom/plaid/link/result/LinkAccountType$LOAN;", "Lcom/plaid/link/result/LinkAccountType$OTHER;", "Lcom/plaid/link/result/LinkAccountType$UNKNOWN;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LinkAccountType implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, LinkAccountType>> jsonToObject$delegate = o.a(LinkAccountType$Companion$jsonToObject$2.INSTANCE);
    @NotNull
    private final String json;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$CREDIT;", "Lcom/plaid/link/result/LinkAccountType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CREDIT extends LinkAccountType {
        @NotNull
        public static final Parcelable.Creator<CREDIT> CREATOR = new Creator();
        @NotNull
        public static final CREDIT INSTANCE = new CREDIT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CREDIT> {
            @NotNull
            public final CREDIT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return CREDIT.INSTANCE;
            }

            @NotNull
            public final CREDIT[] newArray(int i10) {
                return new CREDIT[i10];
            }
        }

        private CREDIT() {
            super("credit", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$Companion;", "", "", "json", "Lcom/plaid/link/result/LinkAccountType;", "convert", "", "jsonToObject$delegate", "Lsk/m;", "getJsonToObject", "()Ljava/util/Map;", "jsonToObject", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, LinkAccountType> getJsonToObject() {
            return (Map) LinkAccountType.jsonToObject$delegate.getValue();
        }

        @NotNull
        public final LinkAccountType convert(String str) {
            LinkAccountType linkAccountType = getJsonToObject().get(str);
            if (linkAccountType == null) {
                if (str == null) {
                    str = "";
                }
                linkAccountType = new UNKNOWN(str);
            }
            return linkAccountType;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$DEPOSITORY;", "Lcom/plaid/link/result/LinkAccountType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DEPOSITORY extends LinkAccountType {
        @NotNull
        public static final Parcelable.Creator<DEPOSITORY> CREATOR = new Creator();
        @NotNull
        public static final DEPOSITORY INSTANCE = new DEPOSITORY();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DEPOSITORY> {
            @NotNull
            public final DEPOSITORY createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return DEPOSITORY.INSTANCE;
            }

            @NotNull
            public final DEPOSITORY[] newArray(int i10) {
                return new DEPOSITORY[i10];
            }
        }

        private DEPOSITORY() {
            super("depository", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$INVESTMENT;", "Lcom/plaid/link/result/LinkAccountType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INVESTMENT extends LinkAccountType {
        @NotNull
        public static final Parcelable.Creator<INVESTMENT> CREATOR = new Creator();
        @NotNull
        public static final INVESTMENT INSTANCE = new INVESTMENT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INVESTMENT> {
            @NotNull
            public final INVESTMENT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return INVESTMENT.INSTANCE;
            }

            @NotNull
            public final INVESTMENT[] newArray(int i10) {
                return new INVESTMENT[i10];
            }
        }

        private INVESTMENT() {
            super("investment", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$LOAN;", "Lcom/plaid/link/result/LinkAccountType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LOAN extends LinkAccountType {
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$OTHER;", "Lcom/plaid/link/result/LinkAccountType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class OTHER extends LinkAccountType {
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\u0019\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/plaid/link/result/LinkAccountType$UNKNOWN;", "Lcom/plaid/link/result/LinkAccountType;", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UNKNOWN extends LinkAccountType {
        @NotNull
        public static final Parcelable.Creator<UNKNOWN> CREATOR = new Creator();
        @NotNull
        private final String name;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UNKNOWN> {
            @NotNull
            public final UNKNOWN createFromParcel(@NotNull Parcel parcel) {
                return new UNKNOWN(parcel.readString());
            }

            @NotNull
            public final UNKNOWN[] newArray(int i10) {
                return new UNKNOWN[i10];
            }
        }

        public UNKNOWN(@NotNull String str) {
            super(str, (DefaultConstructorMarker) null);
            this.name = str;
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
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.plaid.link.result.LinkAccountType.UNKNOWN");
            } else if (!Intrinsics.a(this.name, ((UNKNOWN) obj).name)) {
                return false;
            } else {
                return true;
            }
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
        }
    }

    private LinkAccountType(String str) {
        this.json = str;
    }

    public /* synthetic */ LinkAccountType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkAccountType(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (DefaultConstructorMarker) null);
    }
}
