package com.plaid.link.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.da;
import com.plaid.internal.k9;
import com.urbanairship.analytics.CustomEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/plaid/link/event/LinkEvent;", "Landroid/os/Parcelable;", "eventName", "Lcom/plaid/link/event/LinkEventName;", "metadata", "Lcom/plaid/link/event/LinkEventMetadata;", "(Lcom/plaid/link/event/LinkEventName;Lcom/plaid/link/event/LinkEventMetadata;)V", "getEventName", "()Lcom/plaid/link/event/LinkEventName;", "getMetadata", "()Lcom/plaid/link/event/LinkEventMetadata;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkEvent implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkEvent> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final LinkEventName eventName;
    @NotNull
    private final LinkEventMetadata metadata;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0000¢\u0006\u0002\b\bJ\b\u0010\t\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/plaid/link/event/LinkEvent$Companion;", "", "()V", "fromMap", "Lcom/plaid/link/event/LinkEvent;", "linkData", "", "", "fromMap$link_sdk_release", "getTimestamp", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getTimestamp() {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH).format(new Date());
        }

        @NotNull
        public final LinkEvent fromMap$link_sdk_release(@NotNull Map<String, String> map) {
            Map<String, String> map2 = map;
            LinkEventName fromString$link_sdk_release = LinkEventName.Companion.fromString$link_sdk_release(k9.a(map2, CustomEvent.EVENT_NAME, (String) null, 2));
            return new LinkEvent(fromString$link_sdk_release, new LinkEventMetadata((String) null, k9.a(map2, "error_code", (String) null, 2), k9.a(map2, "error_message", (String) null, 2), k9.a(map2, "error_type", (String) null, 2), k9.a(map2, "exit_status", (String) null, 2), k9.a(map2, "institution_id", (String) null, 2), k9.a(map2, "institution_name", (String) null, 2), k9.a(map2, "institution_search_query", (String) null, 2), k9.a(map2, "link_session_id", (String) null, 2), k9.a(map2, "mfa_type", (String) null, 2), k9.a(map2, "request_id", (String) null, 2), (String) null, k9.a(map2, "timestamp", getTimestamp()), LinkEventViewName.Companion.fromString$link_sdk_release(k9.a(map2, "view_name", (String) null, 2)), k9.a(map2, "metadata_json", (String) null, 2), (String) null, 34817, (DefaultConstructorMarker) null));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkEvent> {
        @NotNull
        public final LinkEvent createFromParcel(@NotNull Parcel parcel) {
            return new LinkEvent((LinkEventName) parcel.readParcelable(LinkEvent.class.getClassLoader()), LinkEventMetadata.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        public final LinkEvent[] newArray(int i10) {
            return new LinkEvent[i10];
        }
    }

    public LinkEvent(@NotNull LinkEventName linkEventName, @NotNull LinkEventMetadata linkEventMetadata) {
        this.eventName = linkEventName;
        this.metadata = linkEventMetadata;
    }

    public static /* synthetic */ LinkEvent copy$default(LinkEvent linkEvent, LinkEventName linkEventName, LinkEventMetadata linkEventMetadata, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            linkEventName = linkEvent.eventName;
        }
        if ((i10 & 2) != 0) {
            linkEventMetadata = linkEvent.metadata;
        }
        return linkEvent.copy(linkEventName, linkEventMetadata);
    }

    @NotNull
    public final LinkEventName component1() {
        return this.eventName;
    }

    @NotNull
    public final LinkEventMetadata component2() {
        return this.metadata;
    }

    @NotNull
    public final LinkEvent copy(@NotNull LinkEventName linkEventName, @NotNull LinkEventMetadata linkEventMetadata) {
        return new LinkEvent(linkEventName, linkEventMetadata);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkEvent)) {
            return false;
        }
        LinkEvent linkEvent = (LinkEvent) obj;
        return Intrinsics.a(this.eventName, linkEvent.eventName) && Intrinsics.a(this.metadata, linkEvent.metadata);
    }

    @NotNull
    public final LinkEventName getEventName() {
        return this.eventName;
    }

    @NotNull
    public final LinkEventMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return this.metadata.hashCode() + (this.eventName.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkEvent(eventName=");
        a10.append(this.eventName);
        a10.append(", metadata=");
        a10.append(this.metadata);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.eventName, i10);
        this.metadata.writeToParcel(parcel, i10);
    }
}
