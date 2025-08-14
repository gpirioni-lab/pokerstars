package com.plaid.link.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.plaid.internal.b0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 G2\u00020\u0001:\u0001GB¿\u0001\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003JÅ\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u00108\u001a\u000209HÖ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u000209HÖ\u0001J\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030@J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\u0019\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u000209HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006H"}, d2 = {"Lcom/plaid/link/event/LinkEventMetadata;", "Landroid/os/Parcelable;", "brandName", "", "errorCode", "errorMessage", "errorType", "exitStatus", "institutionId", "institutionName", "institutionSearchQuery", "linkSessionId", "mfaType", "requestId", "selection", "timestamp", "viewName", "Lcom/plaid/link/event/LinkEventViewName;", "metadataJson", "routingNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/plaid/link/event/LinkEventViewName;Ljava/lang/String;Ljava/lang/String;)V", "getBrandName", "()Ljava/lang/String;", "getErrorCode", "getErrorMessage", "getErrorType", "getExitStatus", "getInstitutionId", "getInstitutionName", "getInstitutionSearchQuery", "getLinkSessionId", "getMetadataJson", "getMfaType", "getRequestId", "getRoutingNumber", "getSelection", "getTimestamp", "getViewName", "()Lcom/plaid/link/event/LinkEventViewName;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toMap", "", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkEventMetadata implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkEventMetadata> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @SerializedName("brand_name")
    private final String brandName;
    @SerializedName("error_code")
    private final String errorCode;
    @SerializedName("error_message")
    private final String errorMessage;
    @SerializedName("error_type")
    private final String errorType;
    @SerializedName("exit_status")
    private final String exitStatus;
    @SerializedName("institution_id")
    private final String institutionId;
    @SerializedName("institution_name")
    private final String institutionName;
    @SerializedName("institution_search_query")
    private final String institutionSearchQuery;
    @SerializedName("link_session_id")
    @NotNull
    private final String linkSessionId;
    @SerializedName("metadata_json")
    private final String metadataJson;
    @SerializedName("mfa_type")
    private final String mfaType;
    @SerializedName("request_id")
    private final String requestId;
    @SerializedName("routing_number")
    private final String routingNumber;
    @SerializedName("selection")
    private final String selection;
    @SerializedName("timestamp")
    @NotNull
    private final String timestamp;
    @SerializedName("view_name")
    private final LinkEventViewName viewName;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/plaid/link/event/LinkEventMetadata$Companion;", "", "()V", "fromMap", "Lcom/plaid/link/event/LinkEventMetadata;", "linkData", "", "", "linkSessionId", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkEventMetadata fromMap(@NotNull Map<String, String> map, String str) {
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            Map<String, String> map2 = map;
            String str8 = map2.get("error_code");
            String str9 = map2.get("error_message");
            String str10 = map2.get("error_type");
            String str11 = map2.get("exit_status");
            String str12 = map2.get("institution_id");
            String str13 = map2.get("institution_name");
            String str14 = map2.get("institution_search_query");
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String str15 = map2.get("mfa_type");
            String str16 = map2.get("request_id");
            if (str16 == null) {
                str3 = "";
            } else {
                str3 = str16;
            }
            if (map2.containsKey("routing_number")) {
                str4 = map2.get("routing_number");
            } else {
                str4 = null;
            }
            String str17 = map2.get("timestamp");
            if (str17 == null) {
                str5 = "";
            } else {
                str5 = str17;
            }
            LinkEventViewName fromString$link_sdk_release = LinkEventViewName.Companion.fromString$link_sdk_release(map2.get("view_name"));
            if (map2.containsKey("selection")) {
                str6 = map2.get("selection");
            } else {
                str6 = null;
            }
            if (map2.containsKey("brand_name")) {
                str7 = map2.get("brand_name");
            } else {
                str7 = null;
            }
            return new LinkEventMetadata(str7, str8, str9, str10, str11, str12, str13, str14, str2, str15, str3, str6, str5, fromString$link_sdk_release, map2.get("metadata_json"), str4);
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkEventMetadata> {
        @NotNull
        public final LinkEventMetadata createFromParcel(@NotNull Parcel parcel) {
            return new LinkEventMetadata(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (LinkEventViewName) parcel.readParcelable(LinkEventMetadata.class.getClassLoader()), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final LinkEventMetadata[] newArray(int i10) {
            return new LinkEventMetadata[i10];
        }
    }

    public LinkEventMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, @NotNull String str9, String str10, String str11, String str12, @NotNull String str13, LinkEventViewName linkEventViewName, String str14, String str15) {
        this.brandName = str;
        this.errorCode = str2;
        this.errorMessage = str3;
        this.errorType = str4;
        this.exitStatus = str5;
        this.institutionId = str6;
        this.institutionName = str7;
        this.institutionSearchQuery = str8;
        this.linkSessionId = str9;
        this.mfaType = str10;
        this.requestId = str11;
        this.selection = str12;
        this.timestamp = str13;
        this.viewName = linkEventViewName;
        this.metadataJson = str14;
        this.routingNumber = str15;
    }

    public static /* synthetic */ LinkEventMetadata copy$default(LinkEventMetadata linkEventMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, LinkEventViewName linkEventViewName, String str14, String str15, int i10, Object obj) {
        LinkEventMetadata linkEventMetadata2 = linkEventMetadata;
        int i11 = i10;
        return linkEventMetadata.copy((i11 & 1) != 0 ? linkEventMetadata2.brandName : str, (i11 & 2) != 0 ? linkEventMetadata2.errorCode : str2, (i11 & 4) != 0 ? linkEventMetadata2.errorMessage : str3, (i11 & 8) != 0 ? linkEventMetadata2.errorType : str4, (i11 & 16) != 0 ? linkEventMetadata2.exitStatus : str5, (i11 & 32) != 0 ? linkEventMetadata2.institutionId : str6, (i11 & 64) != 0 ? linkEventMetadata2.institutionName : str7, (i11 & 128) != 0 ? linkEventMetadata2.institutionSearchQuery : str8, (i11 & 256) != 0 ? linkEventMetadata2.linkSessionId : str9, (i11 & 512) != 0 ? linkEventMetadata2.mfaType : str10, (i11 & 1024) != 0 ? linkEventMetadata2.requestId : str11, (i11 & 2048) != 0 ? linkEventMetadata2.selection : str12, (i11 & 4096) != 0 ? linkEventMetadata2.timestamp : str13, (i11 & 8192) != 0 ? linkEventMetadata2.viewName : linkEventViewName, (i11 & 16384) != 0 ? linkEventMetadata2.metadataJson : str14, (i11 & 32768) != 0 ? linkEventMetadata2.routingNumber : str15);
    }

    public final String component1() {
        return this.brandName;
    }

    public final String component10() {
        return this.mfaType;
    }

    public final String component11() {
        return this.requestId;
    }

    public final String component12() {
        return this.selection;
    }

    @NotNull
    public final String component13() {
        return this.timestamp;
    }

    public final LinkEventViewName component14() {
        return this.viewName;
    }

    public final String component15() {
        return this.metadataJson;
    }

    public final String component16() {
        return this.routingNumber;
    }

    public final String component2() {
        return this.errorCode;
    }

    public final String component3() {
        return this.errorMessage;
    }

    public final String component4() {
        return this.errorType;
    }

    public final String component5() {
        return this.exitStatus;
    }

    public final String component6() {
        return this.institutionId;
    }

    public final String component7() {
        return this.institutionName;
    }

    public final String component8() {
        return this.institutionSearchQuery;
    }

    @NotNull
    public final String component9() {
        return this.linkSessionId;
    }

    @NotNull
    public final LinkEventMetadata copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, @NotNull String str9, String str10, String str11, String str12, @NotNull String str13, LinkEventViewName linkEventViewName, String str14, String str15) {
        return new LinkEventMetadata(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, linkEventViewName, str14, str15);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkEventMetadata)) {
            return false;
        }
        LinkEventMetadata linkEventMetadata = (LinkEventMetadata) obj;
        return Intrinsics.a(this.brandName, linkEventMetadata.brandName) && Intrinsics.a(this.errorCode, linkEventMetadata.errorCode) && Intrinsics.a(this.errorMessage, linkEventMetadata.errorMessage) && Intrinsics.a(this.errorType, linkEventMetadata.errorType) && Intrinsics.a(this.exitStatus, linkEventMetadata.exitStatus) && Intrinsics.a(this.institutionId, linkEventMetadata.institutionId) && Intrinsics.a(this.institutionName, linkEventMetadata.institutionName) && Intrinsics.a(this.institutionSearchQuery, linkEventMetadata.institutionSearchQuery) && Intrinsics.a(this.linkSessionId, linkEventMetadata.linkSessionId) && Intrinsics.a(this.mfaType, linkEventMetadata.mfaType) && Intrinsics.a(this.requestId, linkEventMetadata.requestId) && Intrinsics.a(this.selection, linkEventMetadata.selection) && Intrinsics.a(this.timestamp, linkEventMetadata.timestamp) && Intrinsics.a(this.viewName, linkEventMetadata.viewName) && Intrinsics.a(this.metadataJson, linkEventMetadata.metadataJson) && Intrinsics.a(this.routingNumber, linkEventMetadata.routingNumber);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getExitStatus() {
        return this.exitStatus;
    }

    public final String getInstitutionId() {
        return this.institutionId;
    }

    public final String getInstitutionName() {
        return this.institutionName;
    }

    public final String getInstitutionSearchQuery() {
        return this.institutionSearchQuery;
    }

    @NotNull
    public final String getLinkSessionId() {
        return this.linkSessionId;
    }

    public final String getMetadataJson() {
        return this.metadataJson;
    }

    public final String getMfaType() {
        return this.mfaType;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRoutingNumber() {
        return this.routingNumber;
    }

    public final String getSelection() {
        return this.selection;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final LinkEventViewName getViewName() {
        return this.viewName;
    }

    public int hashCode() {
        String str = this.brandName;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorCode;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorMessage;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorType;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.exitStatus;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.institutionId;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.institutionName;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.institutionSearchQuery;
        int a10 = b0.a(this.linkSessionId, (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31, 31);
        String str9 = this.mfaType;
        int hashCode8 = (a10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.requestId;
        int hashCode9 = (hashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.selection;
        int a11 = b0.a(this.timestamp, (hashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31, 31);
        LinkEventViewName linkEventViewName = this.viewName;
        int hashCode10 = (a11 + (linkEventViewName == null ? 0 : linkEventViewName.hashCode())) * 31;
        String str12 = this.metadataJson;
        int hashCode11 = (hashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.routingNumber;
        if (str13 != null) {
            i10 = str13.hashCode();
        }
        return hashCode11 + i10;
    }

    @NotNull
    public final Map<String, String> toMap() {
        String str;
        boolean z10;
        Pair[] pairArr = new Pair[15];
        pairArr[0] = y.a("brand_name", this.brandName);
        pairArr[1] = y.a("error_code", this.errorCode);
        pairArr[2] = y.a("error_message", this.errorMessage);
        pairArr[3] = y.a("error_type", this.errorType);
        pairArr[4] = y.a("exit_status", this.exitStatus);
        pairArr[5] = y.a("institution_id", this.institutionId);
        pairArr[6] = y.a("institution_name", this.institutionName);
        pairArr[7] = y.a("institution_search_query", this.institutionSearchQuery);
        pairArr[8] = y.a("link_session_id", this.linkSessionId);
        pairArr[9] = y.a("mfa_type", this.mfaType);
        pairArr[10] = y.a("request_id", this.requestId);
        pairArr[11] = y.a("routing_number", this.routingNumber);
        pairArr[12] = y.a("selection", this.selection);
        pairArr[13] = y.a("timestamp", this.timestamp);
        LinkEventViewName linkEventViewName = this.viewName;
        if (linkEventViewName == null || (str = linkEventViewName.getJsonValue()) == null) {
            str = null;
        }
        pairArr[14] = y.a("view_name", str);
        Map l10 = n0.l(pairArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : l10.entrySet()) {
            CharSequence charSequence = (CharSequence) entry.getValue();
            if (charSequence == null || charSequence.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public String toString() {
        return "LinkEventMetadata(brandName=" + this.brandName + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", errorType=" + this.errorType + ", exitStatus=" + this.exitStatus + ", institutionId=" + this.institutionId + ", institutionName=" + this.institutionName + ", institutionSearchQuery=" + this.institutionSearchQuery + ", linkSessionId=" + this.linkSessionId + ", mfaType=" + this.mfaType + ", requestId=" + this.requestId + ", selection=" + this.selection + ", timestamp=" + this.timestamp + ", viewName=" + this.viewName + ", metadataJson=" + this.metadataJson + ", routingNumber=" + this.routingNumber + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.brandName);
        parcel.writeString(this.errorCode);
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.errorType);
        parcel.writeString(this.exitStatus);
        parcel.writeString(this.institutionId);
        parcel.writeString(this.institutionName);
        parcel.writeString(this.institutionSearchQuery);
        parcel.writeString(this.linkSessionId);
        parcel.writeString(this.mfaType);
        parcel.writeString(this.requestId);
        parcel.writeString(this.selection);
        parcel.writeString(this.timestamp);
        parcel.writeParcelable(this.viewName, i10);
        parcel.writeString(this.metadataJson);
        parcel.writeString(this.routingNumber);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LinkEventMetadata(java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, com.plaid.link.event.LinkEventViewName r34, java.lang.String r35, java.lang.String r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r21
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r22
        L_0x0013:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001b
        L_0x0019:
            r6 = r23
        L_0x001b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0021
            r7 = r2
            goto L_0x0023
        L_0x0021:
            r7 = r24
        L_0x0023:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0029
            r8 = r2
            goto L_0x002b
        L_0x0029:
            r8 = r25
        L_0x002b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r26
        L_0x0033:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0039
            r10 = r2
            goto L_0x003b
        L_0x0039:
            r10 = r27
        L_0x003b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0041
            r11 = r2
            goto L_0x0043
        L_0x0041:
            r11 = r28
        L_0x0043:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0049
            r13 = r2
            goto L_0x004b
        L_0x0049:
            r13 = r30
        L_0x004b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0051
            r14 = r2
            goto L_0x0053
        L_0x0051:
            r14 = r31
        L_0x0053:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0059
            r15 = r2
            goto L_0x005b
        L_0x0059:
            r15 = r32
        L_0x005b:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x0062
            r17 = r2
            goto L_0x0064
        L_0x0062:
            r17 = r34
        L_0x0064:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x006b
            r18 = r2
            goto L_0x006d
        L_0x006b:
            r18 = r35
        L_0x006d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0076
            r19 = r2
            goto L_0x0078
        L_0x0076:
            r19 = r36
        L_0x0078:
            r3 = r20
            r12 = r29
            r16 = r33
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.link.event.LinkEventMetadata.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.plaid.link.event.LinkEventViewName, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
