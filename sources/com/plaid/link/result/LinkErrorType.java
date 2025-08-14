package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000b2\u00020\u0001:\u0010\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0011\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0001\u000f\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, d2 = {"Lcom/plaid/link/result/LinkErrorType;", "Landroid/os/Parcelable;", "json", "", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "toString", "API_ERROR", "ASSET_REPORT_ERROR", "BANK_TRANSFER_ERROR", "Companion", "DEPOSIT_SWITCH_ERROR", "INSTITUTION_ERROR", "INTERNAL_ERROR_TYPE", "INVALID_INPUT", "INVALID_REQUEST", "ITEM_ERROR", "OAUTH_ERROR", "PAYMENT_ERROR", "RATE_LIMIT_EXCEEDED", "RECAPTCHA_ERROR", "SANDBOX_ERROR", "UNKNOWN", "Lcom/plaid/link/result/LinkErrorType$INVALID_REQUEST;", "Lcom/plaid/link/result/LinkErrorType$INVALID_INPUT;", "Lcom/plaid/link/result/LinkErrorType$INSTITUTION_ERROR;", "Lcom/plaid/link/result/LinkErrorType$RATE_LIMIT_EXCEEDED;", "Lcom/plaid/link/result/LinkErrorType$API_ERROR;", "Lcom/plaid/link/result/LinkErrorType$ITEM_ERROR;", "Lcom/plaid/link/result/LinkErrorType$ASSET_REPORT_ERROR;", "Lcom/plaid/link/result/LinkErrorType$RECAPTCHA_ERROR;", "Lcom/plaid/link/result/LinkErrorType$OAUTH_ERROR;", "Lcom/plaid/link/result/LinkErrorType$PAYMENT_ERROR;", "Lcom/plaid/link/result/LinkErrorType$DEPOSIT_SWITCH_ERROR;", "Lcom/plaid/link/result/LinkErrorType$SANDBOX_ERROR;", "Lcom/plaid/link/result/LinkErrorType$BANK_TRANSFER_ERROR;", "Lcom/plaid/link/result/LinkErrorType$INTERNAL_ERROR_TYPE;", "Lcom/plaid/link/result/LinkErrorType$UNKNOWN;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LinkErrorType implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final m<Map<String, LinkErrorType>> jsonToObject$delegate = o.a(LinkErrorType$Companion$jsonToObject$2.INSTANCE);
    @NotNull
    private final String json;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$API_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class API_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<API_ERROR> CREATOR = new Creator();
        @NotNull
        public static final API_ERROR INSTANCE = new API_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<API_ERROR> {
            @NotNull
            public final API_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return API_ERROR.INSTANCE;
            }

            @NotNull
            public final API_ERROR[] newArray(int i10) {
                return new API_ERROR[i10];
            }
        }

        private API_ERROR() {
            super("API_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$ASSET_REPORT_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ASSET_REPORT_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<ASSET_REPORT_ERROR> CREATOR = new Creator();
        @NotNull
        public static final ASSET_REPORT_ERROR INSTANCE = new ASSET_REPORT_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ASSET_REPORT_ERROR> {
            @NotNull
            public final ASSET_REPORT_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return ASSET_REPORT_ERROR.INSTANCE;
            }

            @NotNull
            public final ASSET_REPORT_ERROR[] newArray(int i10) {
                return new ASSET_REPORT_ERROR[i10];
            }
        }

        private ASSET_REPORT_ERROR() {
            super("ASSET_REPORT_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$BANK_TRANSFER_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class BANK_TRANSFER_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<BANK_TRANSFER_ERROR> CREATOR = new Creator();
        @NotNull
        public static final BANK_TRANSFER_ERROR INSTANCE = new BANK_TRANSFER_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BANK_TRANSFER_ERROR> {
            @NotNull
            public final BANK_TRANSFER_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return BANK_TRANSFER_ERROR.INSTANCE;
            }

            @NotNull
            public final BANK_TRANSFER_ERROR[] newArray(int i10) {
                return new BANK_TRANSFER_ERROR[i10];
            }
        }

        private BANK_TRANSFER_ERROR() {
            super("BANK_TRANSFER_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$Companion;", "", "", "json", "Lcom/plaid/link/result/LinkErrorType;", "convert", "", "jsonToObject$delegate", "Lsk/m;", "getJsonToObject", "()Ljava/util/Map;", "jsonToObject", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, LinkErrorType> getJsonToObject() {
            return (Map) LinkErrorType.jsonToObject$delegate.getValue();
        }

        @NotNull
        public final LinkErrorType convert(String str) {
            LinkErrorType linkErrorType = getJsonToObject().get(str);
            if (linkErrorType == null) {
                if (str == null) {
                    str = "";
                }
                linkErrorType = new UNKNOWN(str);
            }
            return linkErrorType;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$DEPOSIT_SWITCH_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DEPOSIT_SWITCH_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<DEPOSIT_SWITCH_ERROR> CREATOR = new Creator();
        @NotNull
        public static final DEPOSIT_SWITCH_ERROR INSTANCE = new DEPOSIT_SWITCH_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DEPOSIT_SWITCH_ERROR> {
            @NotNull
            public final DEPOSIT_SWITCH_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return DEPOSIT_SWITCH_ERROR.INSTANCE;
            }

            @NotNull
            public final DEPOSIT_SWITCH_ERROR[] newArray(int i10) {
                return new DEPOSIT_SWITCH_ERROR[i10];
            }
        }

        private DEPOSIT_SWITCH_ERROR() {
            super("DEPOSIT_SWITCH_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$INSTITUTION_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTITUTION_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<INSTITUTION_ERROR> CREATOR = new Creator();
        @NotNull
        public static final INSTITUTION_ERROR INSTANCE = new INSTITUTION_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INSTITUTION_ERROR> {
            @NotNull
            public final INSTITUTION_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return INSTITUTION_ERROR.INSTANCE;
            }

            @NotNull
            public final INSTITUTION_ERROR[] newArray(int i10) {
                return new INSTITUTION_ERROR[i10];
            }
        }

        private INSTITUTION_ERROR() {
            super("INSTITUTION_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$INTERNAL_ERROR_TYPE;", "Lcom/plaid/link/result/LinkErrorType;", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INTERNAL_ERROR_TYPE extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<INTERNAL_ERROR_TYPE> CREATOR = new Creator();
        @NotNull
        private final String name;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INTERNAL_ERROR_TYPE> {
            @NotNull
            public final INTERNAL_ERROR_TYPE createFromParcel(@NotNull Parcel parcel) {
                return new INTERNAL_ERROR_TYPE(parcel.readString());
            }

            @NotNull
            public final INTERNAL_ERROR_TYPE[] newArray(int i10) {
                return new INTERNAL_ERROR_TYPE[i10];
            }
        }

        public INTERNAL_ERROR_TYPE(@NotNull String str) {
            super(str, (DefaultConstructorMarker) null);
            this.name = str;
        }

        public int describeContents() {
            return 0;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$INVALID_INPUT;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INVALID_INPUT extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<INVALID_INPUT> CREATOR = new Creator();
        @NotNull
        public static final INVALID_INPUT INSTANCE = new INVALID_INPUT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INVALID_INPUT> {
            @NotNull
            public final INVALID_INPUT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return INVALID_INPUT.INSTANCE;
            }

            @NotNull
            public final INVALID_INPUT[] newArray(int i10) {
                return new INVALID_INPUT[i10];
            }
        }

        private INVALID_INPUT() {
            super("INVALID_INPUT", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$INVALID_REQUEST;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INVALID_REQUEST extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<INVALID_REQUEST> CREATOR = new Creator();
        @NotNull
        public static final INVALID_REQUEST INSTANCE = new INVALID_REQUEST();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INVALID_REQUEST> {
            @NotNull
            public final INVALID_REQUEST createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return INVALID_REQUEST.INSTANCE;
            }

            @NotNull
            public final INVALID_REQUEST[] newArray(int i10) {
                return new INVALID_REQUEST[i10];
            }
        }

        private INVALID_REQUEST() {
            super("INVALID_REQUEST", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$ITEM_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ITEM_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<ITEM_ERROR> CREATOR = new Creator();
        @NotNull
        public static final ITEM_ERROR INSTANCE = new ITEM_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ITEM_ERROR> {
            @NotNull
            public final ITEM_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return ITEM_ERROR.INSTANCE;
            }

            @NotNull
            public final ITEM_ERROR[] newArray(int i10) {
                return new ITEM_ERROR[i10];
            }
        }

        private ITEM_ERROR() {
            super("ITEM_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$OAUTH_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class OAUTH_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<OAUTH_ERROR> CREATOR = new Creator();
        @NotNull
        public static final OAUTH_ERROR INSTANCE = new OAUTH_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OAUTH_ERROR> {
            @NotNull
            public final OAUTH_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return OAUTH_ERROR.INSTANCE;
            }

            @NotNull
            public final OAUTH_ERROR[] newArray(int i10) {
                return new OAUTH_ERROR[i10];
            }
        }

        private OAUTH_ERROR() {
            super("OAUTH_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$PAYMENT_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PAYMENT_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<PAYMENT_ERROR> CREATOR = new Creator();
        @NotNull
        public static final PAYMENT_ERROR INSTANCE = new PAYMENT_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PAYMENT_ERROR> {
            @NotNull
            public final PAYMENT_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return PAYMENT_ERROR.INSTANCE;
            }

            @NotNull
            public final PAYMENT_ERROR[] newArray(int i10) {
                return new PAYMENT_ERROR[i10];
            }
        }

        private PAYMENT_ERROR() {
            super("PAYMENT_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$RATE_LIMIT_EXCEEDED;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RATE_LIMIT_EXCEEDED extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<RATE_LIMIT_EXCEEDED> CREATOR = new Creator();
        @NotNull
        public static final RATE_LIMIT_EXCEEDED INSTANCE = new RATE_LIMIT_EXCEEDED();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RATE_LIMIT_EXCEEDED> {
            @NotNull
            public final RATE_LIMIT_EXCEEDED createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return RATE_LIMIT_EXCEEDED.INSTANCE;
            }

            @NotNull
            public final RATE_LIMIT_EXCEEDED[] newArray(int i10) {
                return new RATE_LIMIT_EXCEEDED[i10];
            }
        }

        private RATE_LIMIT_EXCEEDED() {
            super("RATE_LIMIT_EXCEEDED", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$RECAPTCHA_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RECAPTCHA_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<RECAPTCHA_ERROR> CREATOR = new Creator();
        @NotNull
        public static final RECAPTCHA_ERROR INSTANCE = new RECAPTCHA_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RECAPTCHA_ERROR> {
            @NotNull
            public final RECAPTCHA_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return RECAPTCHA_ERROR.INSTANCE;
            }

            @NotNull
            public final RECAPTCHA_ERROR[] newArray(int i10) {
                return new RECAPTCHA_ERROR[i10];
            }
        }

        private RECAPTCHA_ERROR() {
            super("RECAPTCHA_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$SANDBOX_ERROR;", "Lcom/plaid/link/result/LinkErrorType;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SANDBOX_ERROR extends LinkErrorType {
        @NotNull
        public static final Parcelable.Creator<SANDBOX_ERROR> CREATOR = new Creator();
        @NotNull
        public static final SANDBOX_ERROR INSTANCE = new SANDBOX_ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SANDBOX_ERROR> {
            @NotNull
            public final SANDBOX_ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SANDBOX_ERROR.INSTANCE;
            }

            @NotNull
            public final SANDBOX_ERROR[] newArray(int i10) {
                return new SANDBOX_ERROR[i10];
            }
        }

        private SANDBOX_ERROR() {
            super("SANDBOX_ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/plaid/link/result/LinkErrorType$UNKNOWN;", "Lcom/plaid/link/result/LinkErrorType;", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UNKNOWN extends LinkErrorType {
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

        @NotNull
        public final String getName() {
            return this.name;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
        }
    }

    private LinkErrorType(String str) {
        this.json = str;
    }

    public /* synthetic */ LinkErrorType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    @NotNull
    public String toString() {
        return this.json;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkErrorType(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (DefaultConstructorMarker) null);
    }
}
