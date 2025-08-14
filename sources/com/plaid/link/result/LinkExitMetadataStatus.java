package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u0001\t\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus;", "Landroid/os/Parcelable;", "jsonValue", "", "(Ljava/lang/String;)V", "getJsonValue", "()Ljava/lang/String;", "setJsonValue", "CHOOSE_DEVICE", "Companion", "INSTITUTION_NOT_FOUND", "REQUIRES_ACCOUNT_SELECTION", "REQUIRES_CODE", "REQUIRES_CREDENTIALS", "REQUIRES_OAUTH", "REQUIRES_QUESTIONS", "REQUIRES_SELECTIONS", "UNKNOWN", "Lcom/plaid/link/result/LinkExitMetadataStatus$CHOOSE_DEVICE;", "Lcom/plaid/link/result/LinkExitMetadataStatus$INSTITUTION_NOT_FOUND;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_ACCOUNT_SELECTION;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_CODE;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_CREDENTIALS;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_OAUTH;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_QUESTIONS;", "Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_SELECTIONS;", "Lcom/plaid/link/result/LinkExitMetadataStatus$UNKNOWN;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class LinkExitMetadataStatus implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, LinkExitMetadataStatus> map = n0.l(y.a("choose_device", CHOOSE_DEVICE.INSTANCE), y.a("institution_not_found", INSTITUTION_NOT_FOUND.INSTANCE), y.a("requires_account_selection", REQUIRES_ACCOUNT_SELECTION.INSTANCE), y.a("requires_code", REQUIRES_CODE.INSTANCE), y.a("requires_credentials", REQUIRES_CREDENTIALS.INSTANCE), y.a("requires_oauth", REQUIRES_OAUTH.INSTANCE), y.a("requires_questions", REQUIRES_QUESTIONS.INSTANCE), y.a("requires_selections", REQUIRES_SELECTIONS.INSTANCE));
    @NotNull
    private String jsonValue;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$CHOOSE_DEVICE;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CHOOSE_DEVICE extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<CHOOSE_DEVICE> CREATOR = new Creator();
        @NotNull
        public static final CHOOSE_DEVICE INSTANCE = new CHOOSE_DEVICE();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CHOOSE_DEVICE> {
            @NotNull
            public final CHOOSE_DEVICE createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return CHOOSE_DEVICE.INSTANCE;
            }

            @NotNull
            public final CHOOSE_DEVICE[] newArray(int i10) {
                return new CHOOSE_DEVICE[i10];
            }
        }

        private CHOOSE_DEVICE() {
            super("choose_device", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$Companion;", "", "()V", "map", "", "", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "fromString", "eventName", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LinkExitMetadataStatus fromString(String str) {
            boolean z10;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            LinkExitMetadataStatus linkExitMetadataStatus = (LinkExitMetadataStatus) LinkExitMetadataStatus.map.get(str);
            if (linkExitMetadataStatus == null) {
                return new UNKNOWN(str);
            }
            return linkExitMetadataStatus;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$INSTITUTION_NOT_FOUND;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class INSTITUTION_NOT_FOUND extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<INSTITUTION_NOT_FOUND> CREATOR = new Creator();
        @NotNull
        public static final INSTITUTION_NOT_FOUND INSTANCE = new INSTITUTION_NOT_FOUND();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<INSTITUTION_NOT_FOUND> {
            @NotNull
            public final INSTITUTION_NOT_FOUND createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return INSTITUTION_NOT_FOUND.INSTANCE;
            }

            @NotNull
            public final INSTITUTION_NOT_FOUND[] newArray(int i10) {
                return new INSTITUTION_NOT_FOUND[i10];
            }
        }

        private INSTITUTION_NOT_FOUND() {
            super("institution_not_found", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_ACCOUNT_SELECTION;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_ACCOUNT_SELECTION extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_ACCOUNT_SELECTION> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_ACCOUNT_SELECTION INSTANCE = new REQUIRES_ACCOUNT_SELECTION();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_ACCOUNT_SELECTION> {
            @NotNull
            public final REQUIRES_ACCOUNT_SELECTION createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_ACCOUNT_SELECTION.INSTANCE;
            }

            @NotNull
            public final REQUIRES_ACCOUNT_SELECTION[] newArray(int i10) {
                return new REQUIRES_ACCOUNT_SELECTION[i10];
            }
        }

        private REQUIRES_ACCOUNT_SELECTION() {
            super("requires_account_selection", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_CODE;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_CODE extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_CODE> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_CODE INSTANCE = new REQUIRES_CODE();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_CODE> {
            @NotNull
            public final REQUIRES_CODE createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_CODE.INSTANCE;
            }

            @NotNull
            public final REQUIRES_CODE[] newArray(int i10) {
                return new REQUIRES_CODE[i10];
            }
        }

        private REQUIRES_CODE() {
            super("requires_code", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_CREDENTIALS;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_CREDENTIALS extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_CREDENTIALS> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_CREDENTIALS INSTANCE = new REQUIRES_CREDENTIALS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_CREDENTIALS> {
            @NotNull
            public final REQUIRES_CREDENTIALS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_CREDENTIALS.INSTANCE;
            }

            @NotNull
            public final REQUIRES_CREDENTIALS[] newArray(int i10) {
                return new REQUIRES_CREDENTIALS[i10];
            }
        }

        private REQUIRES_CREDENTIALS() {
            super("requires_credentials", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_OAUTH;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_OAUTH extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_OAUTH> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_OAUTH INSTANCE = new REQUIRES_OAUTH();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_OAUTH> {
            @NotNull
            public final REQUIRES_OAUTH createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_OAUTH.INSTANCE;
            }

            @NotNull
            public final REQUIRES_OAUTH[] newArray(int i10) {
                return new REQUIRES_OAUTH[i10];
            }
        }

        private REQUIRES_OAUTH() {
            super("requires_oauth", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_QUESTIONS;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_QUESTIONS extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_QUESTIONS> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_QUESTIONS INSTANCE = new REQUIRES_QUESTIONS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_QUESTIONS> {
            @NotNull
            public final REQUIRES_QUESTIONS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_QUESTIONS.INSTANCE;
            }

            @NotNull
            public final REQUIRES_QUESTIONS[] newArray(int i10) {
                return new REQUIRES_QUESTIONS[i10];
            }
        }

        private REQUIRES_QUESTIONS() {
            super("requires_questions", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$REQUIRES_SELECTIONS;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class REQUIRES_SELECTIONS extends LinkExitMetadataStatus {
        @NotNull
        public static final Parcelable.Creator<REQUIRES_SELECTIONS> CREATOR = new Creator();
        @NotNull
        public static final REQUIRES_SELECTIONS INSTANCE = new REQUIRES_SELECTIONS();

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<REQUIRES_SELECTIONS> {
            @NotNull
            public final REQUIRES_SELECTIONS createFromParcel(@NotNull Parcel parcel) {
                parcel.readInt();
                return REQUIRES_SELECTIONS.INSTANCE;
            }

            @NotNull
            public final REQUIRES_SELECTIONS[] newArray(int i10) {
                return new REQUIRES_SELECTIONS[i10];
            }
        }

        private REQUIRES_SELECTIONS() {
            super("requires_selections", (DefaultConstructorMarker) null);
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/plaid/link/result/LinkExitMetadataStatus$UNKNOWN;", "Lcom/plaid/link/result/LinkExitMetadataStatus;", "rawJson", "", "(Ljava/lang/String;)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UNKNOWN extends LinkExitMetadataStatus {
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

    private LinkExitMetadataStatus(String str) {
        this.jsonValue = str;
    }

    public /* synthetic */ LinkExitMetadataStatus(String str, DefaultConstructorMarker defaultConstructorMarker) {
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
