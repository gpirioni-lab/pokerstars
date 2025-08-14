package com.plaid.link.event;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \r2\u00020\u0001:\u001b\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u0001\u001a#$%&'()*+,-./0123456789:;<¨\u0006="}, d2 = {"Lcom/plaid/link/event/LinkEventViewName;", "Landroid/os/Parcelable;", "jsonValue", "", "(Ljava/lang/String;)V", "getJsonValue", "()Ljava/lang/String;", "setJsonValue", "ACCEPT_TOS", "BANK_INCOME_INSIGHTS_COMPLETED", "CONNECTED", "CONSENT", "CREDENTIAL", "Companion", "DOCUMENTARY_VERIFICATION", "ERROR", "EXIT", "KYC_CHECK", "LOADING", "MATCHED_CONSENT", "MATCHED_CREDENTIAL", "MATCHED_MFA", "MFA", "NUMBERS", "OAUTH", "RECAPTCHA", "RISK_CHECK", "SCREENING", "SELECT_ACCOUNT", "SELECT_AUTH_TYPE", "SELECT_INSTITUTION", "SELFIE_CHECK", "UNKNOWN", "UPLOAD_DOCUMENTS", "VERIFY_SMS", "Lcom/plaid/link/event/LinkEventViewName$ACCEPT_TOS;", "Lcom/plaid/link/event/LinkEventViewName$BANK_INCOME_INSIGHTS_COMPLETED;", "Lcom/plaid/link/event/LinkEventViewName$CONNECTED;", "Lcom/plaid/link/event/LinkEventViewName$CONSENT;", "Lcom/plaid/link/event/LinkEventViewName$CREDENTIAL;", "Lcom/plaid/link/event/LinkEventViewName$DOCUMENTARY_VERIFICATION;", "Lcom/plaid/link/event/LinkEventViewName$ERROR;", "Lcom/plaid/link/event/LinkEventViewName$EXIT;", "Lcom/plaid/link/event/LinkEventViewName$KYC_CHECK;", "Lcom/plaid/link/event/LinkEventViewName$LOADING;", "Lcom/plaid/link/event/LinkEventViewName$MATCHED_CONSENT;", "Lcom/plaid/link/event/LinkEventViewName$MATCHED_CREDENTIAL;", "Lcom/plaid/link/event/LinkEventViewName$MATCHED_MFA;", "Lcom/plaid/link/event/LinkEventViewName$MFA;", "Lcom/plaid/link/event/LinkEventViewName$NUMBERS;", "Lcom/plaid/link/event/LinkEventViewName$OAUTH;", "Lcom/plaid/link/event/LinkEventViewName$RECAPTCHA;", "Lcom/plaid/link/event/LinkEventViewName$RISK_CHECK;", "Lcom/plaid/link/event/LinkEventViewName$SCREENING;", "Lcom/plaid/link/event/LinkEventViewName$SELECT_ACCOUNT;", "Lcom/plaid/link/event/LinkEventViewName$SELECT_AUTH_TYPE;", "Lcom/plaid/link/event/LinkEventViewName$SELECT_INSTITUTION;", "Lcom/plaid/link/event/LinkEventViewName$SELFIE_CHECK;", "Lcom/plaid/link/event/LinkEventViewName$UPLOAD_DOCUMENTS;", "Lcom/plaid/link/event/LinkEventViewName$VERIFY_SMS;", "Lcom/plaid/link/event/LinkEventViewName$UNKNOWN;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LinkEventViewName implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, LinkEventViewName> map;
    @NotNull
    private String jsonValue;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$ACCEPT_TOS;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ACCEPT_TOS extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<ACCEPT_TOS> CREATOR = new Creator();
        @NotNull
        public static final ACCEPT_TOS INSTANCE = new ACCEPT_TOS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ACCEPT_TOS> {
            @NotNull
            public final ACCEPT_TOS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return ACCEPT_TOS.INSTANCE;
            }

            @NotNull
            public final ACCEPT_TOS[] newArray(int i10) {
                return new ACCEPT_TOS[i10];
            }
        }

        private ACCEPT_TOS() {
            super("ACCEPT_TOS", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$BANK_INCOME_INSIGHTS_COMPLETED;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class BANK_INCOME_INSIGHTS_COMPLETED extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<BANK_INCOME_INSIGHTS_COMPLETED> CREATOR = new Creator();
        @NotNull
        public static final BANK_INCOME_INSIGHTS_COMPLETED INSTANCE = new BANK_INCOME_INSIGHTS_COMPLETED();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BANK_INCOME_INSIGHTS_COMPLETED> {
            @NotNull
            public final BANK_INCOME_INSIGHTS_COMPLETED createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return BANK_INCOME_INSIGHTS_COMPLETED.INSTANCE;
            }

            @NotNull
            public final BANK_INCOME_INSIGHTS_COMPLETED[] newArray(int i10) {
                return new BANK_INCOME_INSIGHTS_COMPLETED[i10];
            }
        }

        private BANK_INCOME_INSIGHTS_COMPLETED() {
            super("BANK_INCOME_INSIGHTS_COMPLETED", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$CONNECTED;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CONNECTED extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<CONNECTED> CREATOR = new Creator();
        @NotNull
        public static final CONNECTED INSTANCE = new CONNECTED();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONNECTED> {
            @NotNull
            public final CONNECTED createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return CONNECTED.INSTANCE;
            }

            @NotNull
            public final CONNECTED[] newArray(int i10) {
                return new CONNECTED[i10];
            }
        }

        private CONNECTED() {
            super("CONNECTED", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$CONSENT;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CONSENT extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<CONSENT> CREATOR = new Creator();
        @NotNull
        public static final CONSENT INSTANCE = new CONSENT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CONSENT> {
            @NotNull
            public final CONSENT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return CONSENT.INSTANCE;
            }

            @NotNull
            public final CONSENT[] newArray(int i10) {
                return new CONSENT[i10];
            }
        }

        private CONSENT() {
            super("CONSENT", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$CREDENTIAL;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CREDENTIAL extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<CREDENTIAL> CREATOR = new Creator();
        @NotNull
        public static final CREDENTIAL INSTANCE = new CREDENTIAL();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CREDENTIAL> {
            @NotNull
            public final CREDENTIAL createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return CREDENTIAL.INSTANCE;
            }

            @NotNull
            public final CREDENTIAL[] newArray(int i10) {
                return new CREDENTIAL[i10];
            }
        }

        private CREDENTIAL() {
            super("CREDENTIAL", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\tR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$Companion;", "", "()V", "map", "", "", "Lcom/plaid/link/event/LinkEventViewName;", "fromString", "eventName", "fromString$link_sdk_release", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LinkEventViewName fromString$link_sdk_release(String str) {
            boolean z10;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            LinkEventViewName linkEventViewName = (LinkEventViewName) LinkEventViewName.map.get(str);
            if (linkEventViewName == null) {
                return new UNKNOWN(str);
            }
            return linkEventViewName;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$DOCUMENTARY_VERIFICATION;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DOCUMENTARY_VERIFICATION extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<DOCUMENTARY_VERIFICATION> CREATOR = new Creator();
        @NotNull
        public static final DOCUMENTARY_VERIFICATION INSTANCE = new DOCUMENTARY_VERIFICATION();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DOCUMENTARY_VERIFICATION> {
            @NotNull
            public final DOCUMENTARY_VERIFICATION createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return DOCUMENTARY_VERIFICATION.INSTANCE;
            }

            @NotNull
            public final DOCUMENTARY_VERIFICATION[] newArray(int i10) {
                return new DOCUMENTARY_VERIFICATION[i10];
            }
        }

        private DOCUMENTARY_VERIFICATION() {
            super("DOCUMENTARY_VERIFICATION", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$ERROR;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ERROR extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<ERROR> CREATOR = new Creator();
        @NotNull
        public static final ERROR INSTANCE = new ERROR();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ERROR> {
            @NotNull
            public final ERROR createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return ERROR.INSTANCE;
            }

            @NotNull
            public final ERROR[] newArray(int i10) {
                return new ERROR[i10];
            }
        }

        private ERROR() {
            super("ERROR", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$EXIT;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EXIT extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<EXIT> CREATOR = new Creator();
        @NotNull
        public static final EXIT INSTANCE = new EXIT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EXIT> {
            @NotNull
            public final EXIT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return EXIT.INSTANCE;
            }

            @NotNull
            public final EXIT[] newArray(int i10) {
                return new EXIT[i10];
            }
        }

        private EXIT() {
            super("EXIT", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$KYC_CHECK;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class KYC_CHECK extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<KYC_CHECK> CREATOR = new Creator();
        @NotNull
        public static final KYC_CHECK INSTANCE = new KYC_CHECK();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<KYC_CHECK> {
            @NotNull
            public final KYC_CHECK createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return KYC_CHECK.INSTANCE;
            }

            @NotNull
            public final KYC_CHECK[] newArray(int i10) {
                return new KYC_CHECK[i10];
            }
        }

        private KYC_CHECK() {
            super("KYC_CHECK", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$LOADING;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class LOADING extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<LOADING> CREATOR = new Creator();
        @NotNull
        public static final LOADING INSTANCE = new LOADING();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<LOADING> {
            @NotNull
            public final LOADING createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return LOADING.INSTANCE;
            }

            @NotNull
            public final LOADING[] newArray(int i10) {
                return new LOADING[i10];
            }
        }

        private LOADING() {
            super("LOADING", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$MATCHED_CONSENT;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MATCHED_CONSENT extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<MATCHED_CONSENT> CREATOR = new Creator();
        @NotNull
        public static final MATCHED_CONSENT INSTANCE = new MATCHED_CONSENT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MATCHED_CONSENT> {
            @NotNull
            public final MATCHED_CONSENT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return MATCHED_CONSENT.INSTANCE;
            }

            @NotNull
            public final MATCHED_CONSENT[] newArray(int i10) {
                return new MATCHED_CONSENT[i10];
            }
        }

        private MATCHED_CONSENT() {
            super("MATCHED_CONSENT", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$MATCHED_CREDENTIAL;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MATCHED_CREDENTIAL extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<MATCHED_CREDENTIAL> CREATOR = new Creator();
        @NotNull
        public static final MATCHED_CREDENTIAL INSTANCE = new MATCHED_CREDENTIAL();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MATCHED_CREDENTIAL> {
            @NotNull
            public final MATCHED_CREDENTIAL createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return MATCHED_CREDENTIAL.INSTANCE;
            }

            @NotNull
            public final MATCHED_CREDENTIAL[] newArray(int i10) {
                return new MATCHED_CREDENTIAL[i10];
            }
        }

        private MATCHED_CREDENTIAL() {
            super("MATCHED_CREDENTIAL", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$MATCHED_MFA;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MATCHED_MFA extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<MATCHED_MFA> CREATOR = new Creator();
        @NotNull
        public static final MATCHED_MFA INSTANCE = new MATCHED_MFA();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MATCHED_MFA> {
            @NotNull
            public final MATCHED_MFA createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return MATCHED_MFA.INSTANCE;
            }

            @NotNull
            public final MATCHED_MFA[] newArray(int i10) {
                return new MATCHED_MFA[i10];
            }
        }

        private MATCHED_MFA() {
            super("MATCHED_MFA", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$MFA;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MFA extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<MFA> CREATOR = new Creator();
        @NotNull
        public static final MFA INSTANCE = new MFA();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MFA> {
            @NotNull
            public final MFA createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return MFA.INSTANCE;
            }

            @NotNull
            public final MFA[] newArray(int i10) {
                return new MFA[i10];
            }
        }

        private MFA() {
            super("MFA", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$NUMBERS;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class NUMBERS extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<NUMBERS> CREATOR = new Creator();
        @NotNull
        public static final NUMBERS INSTANCE = new NUMBERS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NUMBERS> {
            @NotNull
            public final NUMBERS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return NUMBERS.INSTANCE;
            }

            @NotNull
            public final NUMBERS[] newArray(int i10) {
                return new NUMBERS[i10];
            }
        }

        private NUMBERS() {
            super("NUMBERS", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$OAUTH;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class OAUTH extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<OAUTH> CREATOR = new Creator();
        @NotNull
        public static final OAUTH INSTANCE = new OAUTH();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OAUTH> {
            @NotNull
            public final OAUTH createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return OAUTH.INSTANCE;
            }

            @NotNull
            public final OAUTH[] newArray(int i10) {
                return new OAUTH[i10];
            }
        }

        private OAUTH() {
            super("OAUTH", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$RECAPTCHA;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RECAPTCHA extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<RECAPTCHA> CREATOR = new Creator();
        @NotNull
        public static final RECAPTCHA INSTANCE = new RECAPTCHA();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RECAPTCHA> {
            @NotNull
            public final RECAPTCHA createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return RECAPTCHA.INSTANCE;
            }

            @NotNull
            public final RECAPTCHA[] newArray(int i10) {
                return new RECAPTCHA[i10];
            }
        }

        private RECAPTCHA() {
            super("RECAPTCHA", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$RISK_CHECK;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RISK_CHECK extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<RISK_CHECK> CREATOR = new Creator();
        @NotNull
        public static final RISK_CHECK INSTANCE = new RISK_CHECK();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RISK_CHECK> {
            @NotNull
            public final RISK_CHECK createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return RISK_CHECK.INSTANCE;
            }

            @NotNull
            public final RISK_CHECK[] newArray(int i10) {
                return new RISK_CHECK[i10];
            }
        }

        private RISK_CHECK() {
            super("RISK_CHECK", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$SCREENING;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SCREENING extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<SCREENING> CREATOR = new Creator();
        @NotNull
        public static final SCREENING INSTANCE = new SCREENING();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SCREENING> {
            @NotNull
            public final SCREENING createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SCREENING.INSTANCE;
            }

            @NotNull
            public final SCREENING[] newArray(int i10) {
                return new SCREENING[i10];
            }
        }

        private SCREENING() {
            super("SCREENING", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$SELECT_ACCOUNT;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SELECT_ACCOUNT extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<SELECT_ACCOUNT> CREATOR = new Creator();
        @NotNull
        public static final SELECT_ACCOUNT INSTANCE = new SELECT_ACCOUNT();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SELECT_ACCOUNT> {
            @NotNull
            public final SELECT_ACCOUNT createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SELECT_ACCOUNT.INSTANCE;
            }

            @NotNull
            public final SELECT_ACCOUNT[] newArray(int i10) {
                return new SELECT_ACCOUNT[i10];
            }
        }

        private SELECT_ACCOUNT() {
            super("SELECT_ACCOUNT", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$SELECT_AUTH_TYPE;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SELECT_AUTH_TYPE extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<SELECT_AUTH_TYPE> CREATOR = new Creator();
        @NotNull
        public static final SELECT_AUTH_TYPE INSTANCE = new SELECT_AUTH_TYPE();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SELECT_AUTH_TYPE> {
            @NotNull
            public final SELECT_AUTH_TYPE createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SELECT_AUTH_TYPE.INSTANCE;
            }

            @NotNull
            public final SELECT_AUTH_TYPE[] newArray(int i10) {
                return new SELECT_AUTH_TYPE[i10];
            }
        }

        private SELECT_AUTH_TYPE() {
            super("SELECT_AUTH_TYPE", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$SELECT_INSTITUTION;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SELECT_INSTITUTION extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<SELECT_INSTITUTION> CREATOR = new Creator();
        @NotNull
        public static final SELECT_INSTITUTION INSTANCE = new SELECT_INSTITUTION();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SELECT_INSTITUTION> {
            @NotNull
            public final SELECT_INSTITUTION createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SELECT_INSTITUTION.INSTANCE;
            }

            @NotNull
            public final SELECT_INSTITUTION[] newArray(int i10) {
                return new SELECT_INSTITUTION[i10];
            }
        }

        private SELECT_INSTITUTION() {
            super("SELECT_INSTITUTION", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$SELFIE_CHECK;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SELFIE_CHECK extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<SELFIE_CHECK> CREATOR = new Creator();
        @NotNull
        public static final SELFIE_CHECK INSTANCE = new SELFIE_CHECK();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SELFIE_CHECK> {
            @NotNull
            public final SELFIE_CHECK createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return SELFIE_CHECK.INSTANCE;
            }

            @NotNull
            public final SELFIE_CHECK[] newArray(int i10) {
                return new SELFIE_CHECK[i10];
            }
        }

        private SELFIE_CHECK() {
            super("SELFIE_CHECK", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$UNKNOWN;", "Lcom/plaid/link/event/LinkEventViewName;", "rawJson", "", "(Ljava/lang/String;)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UNKNOWN extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<UNKNOWN> CREATOR = new Creator();
        @NotNull
        private final String rawJson;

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
            this.rawJson = str;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.rawJson);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$UPLOAD_DOCUMENTS;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UPLOAD_DOCUMENTS extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<UPLOAD_DOCUMENTS> CREATOR = new Creator();
        @NotNull
        public static final UPLOAD_DOCUMENTS INSTANCE = new UPLOAD_DOCUMENTS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UPLOAD_DOCUMENTS> {
            @NotNull
            public final UPLOAD_DOCUMENTS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return UPLOAD_DOCUMENTS.INSTANCE;
            }

            @NotNull
            public final UPLOAD_DOCUMENTS[] newArray(int i10) {
                return new UPLOAD_DOCUMENTS[i10];
            }
        }

        private UPLOAD_DOCUMENTS() {
            super("UPLOAD_DOCUMENTS", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEventViewName$VERIFY_SMS;", "Lcom/plaid/link/event/LinkEventViewName;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class VERIFY_SMS extends LinkEventViewName {
        @NotNull
        public static final Parcelable.Creator<VERIFY_SMS> CREATOR = new Creator();
        @NotNull
        public static final VERIFY_SMS INSTANCE = new VERIFY_SMS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<VERIFY_SMS> {
            @NotNull
            public final VERIFY_SMS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return VERIFY_SMS.INSTANCE;
            }

            @NotNull
            public final VERIFY_SMS[] newArray(int i10) {
                return new VERIFY_SMS[i10];
            }
        }

        private VERIFY_SMS() {
            super("VERIFY_SMS", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    static {
        ACCEPT_TOS accept_tos = ACCEPT_TOS.INSTANCE;
        BANK_INCOME_INSIGHTS_COMPLETED bank_income_insights_completed = BANK_INCOME_INSIGHTS_COMPLETED.INSTANCE;
        CONNECTED connected = CONNECTED.INSTANCE;
        CONSENT consent = CONSENT.INSTANCE;
        CREDENTIAL credential = CREDENTIAL.INSTANCE;
        DOCUMENTARY_VERIFICATION documentary_verification = DOCUMENTARY_VERIFICATION.INSTANCE;
        ERROR error = ERROR.INSTANCE;
        EXIT exit = EXIT.INSTANCE;
        KYC_CHECK kyc_check = KYC_CHECK.INSTANCE;
        LOADING loading = LOADING.INSTANCE;
        MATCHED_CONSENT matched_consent = MATCHED_CONSENT.INSTANCE;
        MATCHED_CREDENTIAL matched_credential = MATCHED_CREDENTIAL.INSTANCE;
        MATCHED_MFA matched_mfa = MATCHED_MFA.INSTANCE;
        MFA mfa = MFA.INSTANCE;
        OAUTH oauth = OAUTH.INSTANCE;
        NUMBERS numbers = NUMBERS.INSTANCE;
        RECAPTCHA recaptcha = RECAPTCHA.INSTANCE;
        RISK_CHECK risk_check = RISK_CHECK.INSTANCE;
        SCREENING screening = SCREENING.INSTANCE;
        SELECT_ACCOUNT select_account = SELECT_ACCOUNT.INSTANCE;
        SELECT_AUTH_TYPE select_auth_type = SELECT_AUTH_TYPE.INSTANCE;
        SELECT_INSTITUTION select_institution = SELECT_INSTITUTION.INSTANCE;
        SELFIE_CHECK selfie_check = SELFIE_CHECK.INSTANCE;
        UPLOAD_DOCUMENTS upload_documents = UPLOAD_DOCUMENTS.INSTANCE;
        VERIFY_SMS verify_sms = VERIFY_SMS.INSTANCE;
        map = n0.l(y.a(accept_tos.getJsonValue(), accept_tos), y.a(bank_income_insights_completed.getJsonValue(), bank_income_insights_completed), y.a(connected.getJsonValue(), connected), y.a(consent.getJsonValue(), consent), y.a(credential.getJsonValue(), credential), y.a(documentary_verification.getJsonValue(), documentary_verification), y.a(error.getJsonValue(), error), y.a(exit.getJsonValue(), exit), y.a(kyc_check.getJsonValue(), kyc_check), y.a(loading.getJsonValue(), loading), y.a(matched_consent.getJsonValue(), matched_consent), y.a(matched_credential.getJsonValue(), matched_credential), y.a(matched_mfa.getJsonValue(), matched_mfa), y.a(mfa.getJsonValue(), mfa), y.a(oauth.getJsonValue(), oauth), y.a(numbers.getJsonValue(), numbers), y.a(recaptcha.getJsonValue(), recaptcha), y.a(risk_check.getJsonValue(), risk_check), y.a(screening.getJsonValue(), screening), y.a(select_account.getJsonValue(), select_account), y.a(select_auth_type.getJsonValue(), select_auth_type), y.a(select_institution.getJsonValue(), select_institution), y.a(selfie_check.getJsonValue(), selfie_check), y.a(upload_documents.getJsonValue(), upload_documents), y.a(verify_sms.getJsonValue(), verify_sms));
    }

    private LinkEventViewName(String str) {
        this.jsonValue = str;
    }

    public /* synthetic */ LinkEventViewName(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getJsonValue() {
        return this.jsonValue;
    }

    public final void setJsonValue(@NotNull String str) {
        this.jsonValue = str;
    }
}
