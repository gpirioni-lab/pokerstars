package com.plaid.link.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.da;
import com.plaid.link.exception.LinkConfigurationMissingTokenException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014HÖ\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/plaid/link/configuration/LinkTokenConfiguration;", "Landroid/os/Parcelable;", "token", "", "logLevel", "Lcom/plaid/link/configuration/LinkLogLevel;", "noLoadingState", "", "extraParams", "", "(Ljava/lang/String;Lcom/plaid/link/configuration/LinkLogLevel;ZLjava/util/Map;)V", "getExtraParams", "()Ljava/util/Map;", "getLogLevel", "()Lcom/plaid/link/configuration/LinkLogLevel;", "getNoLoadingState", "()Z", "getToken", "()Ljava/lang/String;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkTokenConfiguration implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkTokenConfiguration> CREATOR = new Creator();
    @NotNull
    private final Map<String, String> extraParams;
    @NotNull
    private final LinkLogLevel logLevel;
    private final boolean noLoadingState;
    @NotNull
    private final String token;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u001a\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0005R<\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0011@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/plaid/link/configuration/LinkTokenConfiguration$Builder;", "", "()V", "<set-?>", "", "", "extraParams", "getExtraParams", "()Ljava/util/Map;", "setExtraParams", "(Ljava/util/Map;)V", "Lcom/plaid/link/configuration/LinkLogLevel;", "logLevel", "getLogLevel", "()Lcom/plaid/link/configuration/LinkLogLevel;", "setLogLevel", "(Lcom/plaid/link/configuration/LinkLogLevel;)V", "", "noLoadingState", "getNoLoadingState", "()Z", "setNoLoadingState", "(Z)V", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "build", "Lcom/plaid/link/configuration/LinkTokenConfiguration;", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
        @NotNull
        private Map<String, String> extraParams = n0.i();
        @NotNull
        private LinkLogLevel logLevel = LinkLogLevel.ASSERT;
        private boolean noLoadingState;
        private String token;

        @NotNull
        public final LinkTokenConfiguration build() {
            String str = this.token;
            if (str != null) {
                return new LinkTokenConfiguration(str, getLogLevel(), getNoLoadingState(), n0.v(getExtraParams()), (DefaultConstructorMarker) null);
            }
            throw LinkConfigurationMissingTokenException.INSTANCE;
        }

        @NotNull
        public final Builder extraParams(@NotNull Map<String, String> map) {
            setExtraParams(n0.v(map));
            return this;
        }

        @NotNull
        public final Map<String, String> getExtraParams() {
            return this.extraParams;
        }

        @NotNull
        public final LinkLogLevel getLogLevel() {
            return this.logLevel;
        }

        public final boolean getNoLoadingState() {
            return this.noLoadingState;
        }

        public final String getToken() {
            return this.token;
        }

        @NotNull
        public final Builder logLevel(@NotNull LinkLogLevel linkLogLevel) {
            setLogLevel(linkLogLevel);
            return this;
        }

        @NotNull
        public final Builder noLoadingState(boolean z10) {
            setNoLoadingState(z10);
            return this;
        }

        public final /* synthetic */ void setExtraParams(Map map) {
            this.extraParams = map;
        }

        public final /* synthetic */ void setLogLevel(LinkLogLevel linkLogLevel) {
            this.logLevel = linkLogLevel;
        }

        public final /* synthetic */ void setNoLoadingState(boolean z10) {
            this.noLoadingState = z10;
        }

        public final /* synthetic */ void setToken(String str) {
            this.token = str;
        }

        @NotNull
        public final Builder token(@NotNull String str) {
            setToken(str);
            return this;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkTokenConfiguration> {
        @NotNull
        public final LinkTokenConfiguration createFromParcel(@NotNull Parcel parcel) {
            String readString = parcel.readString();
            LinkLogLevel valueOf = LinkLogLevel.valueOf(parcel.readString());
            boolean z10 = parcel.readInt() != 0;
            int readInt = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new LinkTokenConfiguration(readString, valueOf, z10, linkedHashMap, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final LinkTokenConfiguration[] newArray(int i10) {
            return new LinkTokenConfiguration[i10];
        }
    }

    private LinkTokenConfiguration(String str, LinkLogLevel linkLogLevel, boolean z10, Map<String, String> map) {
        this.token = str;
        this.logLevel = linkLogLevel;
        this.noLoadingState = z10;
        this.extraParams = map;
    }

    public /* synthetic */ LinkTokenConfiguration(String str, LinkLogLevel linkLogLevel, boolean z10, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, linkLogLevel, z10, map);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<LinkTokenConfiguration> cls2 = LinkTokenConfiguration.class;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!Intrinsics.a(cls2, cls)) {
            return false;
        }
        if (obj != null) {
            LinkTokenConfiguration linkTokenConfiguration = (LinkTokenConfiguration) obj;
            if (this.logLevel == linkTokenConfiguration.logLevel && Intrinsics.a(this.token, linkTokenConfiguration.token) && this.noLoadingState == linkTokenConfiguration.noLoadingState && Intrinsics.a(this.extraParams, linkTokenConfiguration.extraParams)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.link.configuration.LinkTokenConfiguration");
    }

    @NotNull
    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    @NotNull
    public final LinkLogLevel getLogLevel() {
        return this.logLevel;
    }

    public final boolean getNoLoadingState() {
        return this.noLoadingState;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.token, this.logLevel, Boolean.valueOf(this.noLoadingState), this.extraParams});
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkTokenConfiguration(token=");
        a10.append(this.token);
        a10.append(", logLevel=");
        a10.append(this.logLevel);
        a10.append(", noLoadingState=");
        a10.append(this.noLoadingState);
        a10.append(", extraParams=");
        a10.append(this.extraParams);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.token);
        parcel.writeString(this.logLevel.name());
        parcel.writeInt(this.noLoadingState ? 1 : 0);
        Map<String, String> map = this.extraParams;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkTokenConfiguration(String str, LinkLogLevel linkLogLevel, boolean z10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? LinkLogLevel.ASSERT : linkLogLevel, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? n0.i() : map);
    }
}
