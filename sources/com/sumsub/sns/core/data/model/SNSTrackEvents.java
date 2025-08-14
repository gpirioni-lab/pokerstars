package com.sumsub.sns.core.data.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.a;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u0000 %2\u00020\u0001:\u0002&%B3\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0004\b\u001f\u0010 BK\b\u0017\u0012\u0006\u0010!\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0001\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001f\u0010$J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u0010\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R.\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00198\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "write$Self", "", "toString", "", "hashCode", "other", "", "equals", "activity", "Ljava/lang/String;", "getActivity", "()Ljava/lang/String;", "getActivity$annotations", "()V", "ts", "getTs", "getTs$annotations", "", "payload", "Ljava/util/Map;", "getPayload", "()Ljava/util/Map;", "getPayload$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/z1;)V", "Companion", "$serializer", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
@j
public final class SNSTrackEvents {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final String activity;
    private final Map<String, Object> payload;
    private final String ts;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSTrackEvents$Companion;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "serializer", "<init>", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<SNSTrackEvents> serializer() {
            return SNSTrackEvents$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SNSTrackEvents(int i10, String str, String str2, Map map, z1 z1Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, SNSTrackEvents$$serializer.INSTANCE.getDescriptor());
        }
        this.activity = str;
        if ((i10 & 2) == 0) {
            this.ts = null;
        } else {
            this.ts = str2;
        }
        if ((i10 & 4) == 0) {
            this.payload = null;
        } else {
            this.payload = map;
        }
    }

    public static final void write$Self(@NotNull SNSTrackEvents sNSTrackEvents, @NotNull d dVar, @NotNull f fVar) {
        dVar.y(fVar, 0, sNSTrackEvents.activity);
        boolean z10 = true;
        if (dVar.z(fVar, 1) || sNSTrackEvents.ts != null) {
            dVar.i(fVar, 1, e2.f43502a, sNSTrackEvents.ts);
        }
        if (!dVar.z(fVar, 2) && sNSTrackEvents.payload == null) {
            z10 = false;
        }
        if (z10) {
            dVar.i(fVar, 2, new v0(e2.f43502a, new a(n0.b(Object.class), (c) null, new c[0])), sNSTrackEvents.payload);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSTrackEvents)) {
            return false;
        }
        SNSTrackEvents sNSTrackEvents = (SNSTrackEvents) obj;
        return Intrinsics.a(this.activity, sNSTrackEvents.activity) && Intrinsics.a(this.ts, sNSTrackEvents.ts) && Intrinsics.a(this.payload, sNSTrackEvents.payload);
    }

    @NotNull
    public final String getActivity() {
        return this.activity;
    }

    public final Map<String, Object> getPayload() {
        return this.payload;
    }

    public int hashCode() {
        int hashCode = this.activity.hashCode() * 31;
        String str = this.ts;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.payload;
        if (map != null) {
            i10 = map.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "SNSTrackEvents(activity=" + this.activity + ", ts=" + this.ts + ", payload=" + this.payload + ')';
    }

    public SNSTrackEvents(@NotNull String str, String str2, Map<String, ? extends Object> map) {
        this.activity = str;
        this.ts = str2;
        this.payload = map;
    }
}
