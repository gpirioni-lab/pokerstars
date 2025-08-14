package com.plaid.link.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.link.exception.LinkConfigurationMalformedLinkTokenException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\tHÖ\u0001J\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/plaid/link/configuration/PlaidEnvironment;", "", "Landroid/os/Parcelable;", "json", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getJson", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "PRODUCTION", "DEVELOPMENT", "SANDBOX", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum PlaidEnvironment implements Parcelable {
    PRODUCTION("production"),
    DEVELOPMENT("development"),
    SANDBOX("sandbox");
    
    @NotNull
    public static final Parcelable.Creator<PlaidEnvironment> CREATOR = null;
    @NotNull
    public static final Companion Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, PlaidEnvironment> map = null;
    @NotNull
    private final String json;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/plaid/link/configuration/PlaidEnvironment$Companion;", "", "()V", "map", "", "", "Lcom/plaid/link/configuration/PlaidEnvironment;", "fromJson", "json", "fromLinkToken", "token", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaidEnvironment fromJson(@NotNull String str) {
            PlaidEnvironment plaidEnvironment = (PlaidEnvironment) PlaidEnvironment.map.get(str);
            return plaidEnvironment == null ? PlaidEnvironment.SANDBOX : plaidEnvironment;
        }

        @NotNull
        public final PlaidEnvironment fromLinkToken(@NotNull String str) {
            PlaidEnvironment[] values = PlaidEnvironment.values();
            int length = values.length;
            PlaidEnvironment plaidEnvironment = null;
            int i10 = 0;
            while (i10 < length) {
                PlaidEnvironment plaidEnvironment2 = values[i10];
                i10++;
                if (s.W(str, plaidEnvironment2.getJson(), false, 2, (Object) null)) {
                    plaidEnvironment = plaidEnvironment2;
                }
            }
            if (plaidEnvironment != null) {
                return plaidEnvironment;
            }
            throw LinkConfigurationMalformedLinkTokenException.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlaidEnvironment> {
        @NotNull
        public final PlaidEnvironment createFromParcel(@NotNull Parcel parcel) {
            return PlaidEnvironment.valueOf(parcel.readString());
        }

        @NotNull
        public final PlaidEnvironment[] newArray(int i10) {
            return new PlaidEnvironment[i10];
        }
    }

    /* access modifiers changed from: public */
    static {
        PlaidEnvironment plaidEnvironment;
        PlaidEnvironment plaidEnvironment2;
        PlaidEnvironment plaidEnvironment3;
        Companion = new Companion((DefaultConstructorMarker) null);
        CREATOR = new Creator();
        map = n0.l(y.a(plaidEnvironment.json, plaidEnvironment), y.a(plaidEnvironment2.json, plaidEnvironment2), y.a(plaidEnvironment3.json, plaidEnvironment3));
    }

    private PlaidEnvironment(String str) {
        this.json = str;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(name());
    }
}
