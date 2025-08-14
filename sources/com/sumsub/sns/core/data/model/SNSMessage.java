package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.util.Attributes;
import com.urbanairship.util.PlatformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage;", "", "<init>", "()V", "ServerMessage", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class SNSMessage {

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0016\b\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*B\u000f\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fB'\b\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\u001a\u0010\r\u001a\u00020\t8\u0002X\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u0012\u0004\b\u000b\u0010\f¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "Lcom/sumsub/sns/core/data/model/SNSMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "getType$annotations", "()V", "type", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "ScreenShotPayload", "p", "Type", "q", "r", "s", "t", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @wn.j
    public static class ServerMessage extends SNSMessage {
        @NotNull
        public static final j Companion = new j((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Type f33633a;

        @Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u0000 32\u00020\u0001:\u0003\b\u001e4BC\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b-\u0010.BW\b\u0017\u0012\u0006\u0010/\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\t\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b-\u00102J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R*\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u0016\u0012\u0004\b!\u0010\u001c\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR*\u0010%\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b \u0010\u0016\u0012\u0004\b$\u0010\u001c\u001a\u0004\b#\u0010\u0018\"\u0004\b\b\u0010\u001aR*\u0010(\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u0016\u0012\u0004\b'\u0010\u001c\u001a\u0004\b&\u0010\u0018\"\u0004\b\u001e\u0010\u001aR*\u0010,\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b)\u0010\u0016\u0012\u0004\b+\u0010\u001c\u001a\u0004\b*\u0010\u0018\"\u0004\b)\u0010\u001a¨\u00065"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "getType$annotations", "()V", "type", "b", "j", "c", "getIdDocSubType$annotations", "idDocSubType", "f", "getCountry$annotations", "country", "h", "getIdDocSetType$annotations", "idDocSetType", "e", "n", "getVariant$annotations", "variant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "Variant", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class ScreenShotPayload implements Parcelable {
            @NotNull
            public static final Parcelable.Creator<ScreenShotPayload> CREATOR = new c();
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: a  reason: collision with root package name */
            private String f33634a;

            /* renamed from: b  reason: collision with root package name */
            private String f33635b;

            /* renamed from: c  reason: collision with root package name */
            private String f33636c;

            /* renamed from: d  reason: collision with root package name */
            private String f33637d;

            /* renamed from: e  reason: collision with root package name */
            private String f33638e;

            @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload$Variant;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "b", "SCREENSHOT", "UPLOAD", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public enum Variant {
                SCREENSHOT("SCREENSHOT"),
                UPLOAD("UPLOAD");
                
                @NotNull
                public static final b Companion = null;
                @NotNull
                private final String value;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ScreenShotPayload.Variant.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload$Variant;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<Variant> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33639a = null;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33640b = null;

                    static {
                        f33639a = new a();
                        d0 d0Var = new d0("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ScreenShotPayload.Variant", 2);
                        d0Var.k("SCREENSHOT", false);
                        d0Var.k("UPLOAD", false);
                        f33640b = d0Var;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public Variant deserialize(@NotNull yn.e eVar) {
                        return Variant.values()[eVar.e(getDescriptor())];
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        return new wn.c[]{e2.f43502a};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33640b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull Variant variant) {
                        fVar.k(getDescriptor(), variant.ordinal());
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload$Variant$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload$Variant;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<Variant> serializer() {
                        return a.f33639a;
                    }
                }

                static {
                    Companion = new b((DefaultConstructorMarker) null);
                }

                private Variant(String str) {
                    this.value = str;
                }

                @NotNull
                public final String getValue() {
                    return this.value;
                }
            }

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ScreenShotPayload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<ScreenShotPayload> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33641a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33642b;

                static {
                    a aVar = new a();
                    f33641a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ScreenShotPayload", aVar, 5);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
                    pluginGeneratedSerialDescriptor.k("idDocSubType", true);
                    pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, true);
                    pluginGeneratedSerialDescriptor.k("idDocSetType", true);
                    pluginGeneratedSerialDescriptor.k("variant", true);
                    f33642b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ScreenShotPayload deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
                    /*
                        r16 = this;
                        kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                        r1 = r17
                        yn.c r1 = r1.b(r0)
                        boolean r2 = r1.o()
                        r3 = 3
                        r4 = 4
                        r5 = 2
                        r6 = 0
                        r7 = 0
                        r8 = 1
                        if (r2 == 0) goto L_0x0032
                        kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r6 = r1.p(r0, r6, r2, r7)
                        java.lang.Object r8 = r1.p(r0, r8, r2, r7)
                        java.lang.Object r5 = r1.p(r0, r5, r2, r7)
                        java.lang.Object r3 = r1.p(r0, r3, r2, r7)
                        java.lang.Object r2 = r1.p(r0, r4, r2, r7)
                        r4 = 31
                        r10 = r5
                        r5 = 31
                        goto L_0x0085
                    L_0x0032:
                        r9 = r7
                        r10 = r9
                        r11 = r10
                        r12 = r11
                        r2 = 0
                        r13 = 1
                    L_0x0038:
                        if (r13 == 0) goto L_0x0080
                        int r14 = r1.n(r0)
                        r15 = -1
                        if (r14 == r15) goto L_0x007e
                        if (r14 == 0) goto L_0x0075
                        if (r14 == r8) goto L_0x006c
                        if (r14 == r5) goto L_0x0063
                        if (r14 == r3) goto L_0x005a
                        if (r14 != r4) goto L_0x0054
                        kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r12 = r1.p(r0, r4, r14, r12)
                        r2 = r2 | 16
                        goto L_0x0038
                    L_0x0054:
                        wn.r r0 = new wn.r
                        r0.<init>((int) r14)
                        throw r0
                    L_0x005a:
                        kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r11 = r1.p(r0, r3, r14, r11)
                        r2 = r2 | 8
                        goto L_0x0038
                    L_0x0063:
                        kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r10 = r1.p(r0, r5, r14, r10)
                        r2 = r2 | 4
                        goto L_0x0038
                    L_0x006c:
                        kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r9 = r1.p(r0, r8, r14, r9)
                        r2 = r2 | 2
                        goto L_0x0038
                    L_0x0075:
                        kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                        java.lang.Object r7 = r1.p(r0, r6, r14, r7)
                        r2 = r2 | 1
                        goto L_0x0038
                    L_0x007e:
                        r13 = 0
                        goto L_0x0038
                    L_0x0080:
                        r5 = r2
                        r6 = r7
                        r8 = r9
                        r3 = r11
                        r2 = r12
                    L_0x0085:
                        r1.c(r0)
                        com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$ScreenShotPayload r0 = new com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$ScreenShotPayload
                        java.lang.String r6 = (java.lang.String) r6
                        r7 = r8
                        java.lang.String r7 = (java.lang.String) r7
                        r8 = r10
                        java.lang.String r8 = (java.lang.String) r8
                        r9 = r3
                        java.lang.String r9 = (java.lang.String) r9
                        r10 = r2
                        java.lang.String r10 = (java.lang.String) r10
                        r11 = 0
                        r4 = r0
                        r4.<init>((int) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (kotlinx.serialization.internal.z1) r11)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ScreenShotPayload.a.deserialize(yn.e):com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$ScreenShotPayload");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    e2 e2Var = e2.f43502a;
                    return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33642b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull ScreenShotPayload screenShotPayload) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    ScreenShotPayload.a(screenShotPayload, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<ScreenShotPayload> serializer() {
                    return a.f33641a;
                }
            }

            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class c implements Parcelable.Creator<ScreenShotPayload> {
                @NotNull
                /* renamed from: a */
                public final ScreenShotPayload createFromParcel(@NotNull Parcel parcel) {
                    return new ScreenShotPayload(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                }

                @NotNull
                /* renamed from: a */
                public final ScreenShotPayload[] newArray(int i10) {
                    return new ScreenShotPayload[i10];
                }
            }

            public ScreenShotPayload() {
                this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
            }

            public /* synthetic */ ScreenShotPayload(int i10, String str, String str2, String str3, String str4, String str5, z1 z1Var) {
                if ((i10 & 0) != 0) {
                    p1.a(i10, 0, a.f33641a.getDescriptor());
                }
                if ((i10 & 1) == 0) {
                    this.f33634a = "";
                } else {
                    this.f33634a = str;
                }
                if ((i10 & 2) == 0) {
                    this.f33635b = "";
                } else {
                    this.f33635b = str2;
                }
                if ((i10 & 4) == 0) {
                    this.f33636c = "";
                } else {
                    this.f33636c = str3;
                }
                if ((i10 & 8) == 0) {
                    this.f33637d = "";
                } else {
                    this.f33637d = str4;
                }
                if ((i10 & 16) == 0) {
                    this.f33638e = "";
                } else {
                    this.f33638e = str5;
                }
            }

            public static final void a(@NotNull ScreenShotPayload screenShotPayload, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                boolean z10;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14 = false;
                if (!dVar.z(fVar, 0) && Intrinsics.a(screenShotPayload.f33634a, "")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    dVar.i(fVar, 0, e2.f43502a, screenShotPayload.f33634a);
                }
                if (!dVar.z(fVar, 1) && Intrinsics.a(screenShotPayload.f33635b, "")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    dVar.i(fVar, 1, e2.f43502a, screenShotPayload.f33635b);
                }
                if (!dVar.z(fVar, 2) && Intrinsics.a(screenShotPayload.f33636c, "")) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    dVar.i(fVar, 2, e2.f43502a, screenShotPayload.f33636c);
                }
                if (!dVar.z(fVar, 3) && Intrinsics.a(screenShotPayload.f33637d, "")) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    dVar.i(fVar, 3, e2.f43502a, screenShotPayload.f33637d);
                }
                if (dVar.z(fVar, 4) || !Intrinsics.a(screenShotPayload.f33638e, "")) {
                    z14 = true;
                }
                if (z14) {
                    dVar.i(fVar, 4, e2.f43502a, screenShotPayload.f33638e);
                }
            }

            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ScreenShotPayload)) {
                    return false;
                }
                ScreenShotPayload screenShotPayload = (ScreenShotPayload) obj;
                return Intrinsics.a(this.f33634a, screenShotPayload.f33634a) && Intrinsics.a(this.f33635b, screenShotPayload.f33635b) && Intrinsics.a(this.f33636c, screenShotPayload.f33636c) && Intrinsics.a(this.f33637d, screenShotPayload.f33637d) && Intrinsics.a(this.f33638e, screenShotPayload.f33638e);
            }

            public int hashCode() {
                String str = this.f33634a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f33635b;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f33636c;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f33637d;
                int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f33638e;
                if (str5 != null) {
                    i10 = str5.hashCode();
                }
                return hashCode4 + i10;
            }

            @NotNull
            public String toString() {
                return "ScreenShotPayload(type=" + this.f33634a + ", idDocSubType=" + this.f33635b + ", country=" + this.f33636c + ", idDocSetType=" + this.f33637d + ", variant=" + this.f33638e + ')';
            }

            public void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.f33634a);
                parcel.writeString(this.f33635b);
                parcel.writeString(this.f33636c);
                parcel.writeString(this.f33637d);
                parcel.writeString(this.f33638e);
            }

            public ScreenShotPayload(String str, String str2, String str3, String str4, String str5) {
                this.f33634a = str;
                this.f33635b = str2;
                this.f33636c = str3;
                this.f33637d = str4;
                this.f33638e = str5;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ ScreenShotPayload(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
                /*
                    r4 = this;
                    r11 = r10 & 1
                    java.lang.String r0 = ""
                    if (r11 == 0) goto L_0x0008
                    r11 = r0
                    goto L_0x0009
                L_0x0008:
                    r11 = r5
                L_0x0009:
                    r5 = r10 & 2
                    if (r5 == 0) goto L_0x000f
                    r1 = r0
                    goto L_0x0010
                L_0x000f:
                    r1 = r6
                L_0x0010:
                    r5 = r10 & 4
                    if (r5 == 0) goto L_0x0016
                    r2 = r0
                    goto L_0x0017
                L_0x0016:
                    r2 = r7
                L_0x0017:
                    r5 = r10 & 8
                    if (r5 == 0) goto L_0x001d
                    r3 = r0
                    goto L_0x001e
                L_0x001d:
                    r3 = r8
                L_0x001e:
                    r5 = r10 & 16
                    if (r5 == 0) goto L_0x0024
                    r10 = r0
                    goto L_0x0025
                L_0x0024:
                    r10 = r9
                L_0x0025:
                    r5 = r4
                    r6 = r11
                    r7 = r1
                    r8 = r2
                    r9 = r3
                    r5.<init>(r6, r7, r8, r9, r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ScreenShotPayload.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "b", "MODERATOR_NAME", "COMPLETED", "READY_FOR_SCREENSHOT", "MAKE_SCREENSHOT", "CANCEL_SCREENSHOT", "UPDATE_REQUIRED_ID_DOCS", "STEP_CHANGE", "VERIFY_MOBILE_PHONE_TAN", "CANCEL_VERIFY_MOBILE_PHONE_TAN", "APPLICANT_STATUS_CHANGE", "APPLICANT_ACTION_STATUS_CHANGE", "APPLICANT_LEVEL_CHANGE", "ADDED_ID_DOC", "WELCOME", "APPLICANT_IMAGE_REVIEWED", "APPLICANT_QUEUE_STATUS", "UNKNOWN", "EMPTY", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public enum Type {
            MODERATOR_NAME("moderatorName"),
            COMPLETED("completed"),
            READY_FOR_SCREENSHOT("readyForScreenshot"),
            MAKE_SCREENSHOT("makeScreenshot"),
            CANCEL_SCREENSHOT("cancelScreenshot"),
            UPDATE_REQUIRED_ID_DOCS("updateRequiredIdDocs"),
            STEP_CHANGE("stepChange"),
            VERIFY_MOBILE_PHONE_TAN("verifyMobilePhoneTan"),
            CANCEL_VERIFY_MOBILE_PHONE_TAN("cancelVerifyMobilePhoneTan"),
            APPLICANT_STATUS_CHANGE("applicantStatusChange"),
            APPLICANT_ACTION_STATUS_CHANGE("applicantActionStatusChange"),
            APPLICANT_LEVEL_CHANGE("applicantLevelChange"),
            ADDED_ID_DOC("addedIdDoc"),
            WELCOME("welcome"),
            APPLICANT_IMAGE_REVIEWED("applicantImageReviewed"),
            APPLICANT_QUEUE_STATUS("applicantQueueStatus"),
            UNKNOWN(PlatformUtils.UNKNOWN),
            EMPTY("empty");
            
            @NotNull
            public static final b Companion = null;
            @NotNull
            private final String type;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.Type.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<Type> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33643a = null;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33644b = null;

                static {
                    f33643a = new a();
                    d0 d0Var = new d0("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Type", 18);
                    d0Var.k("moderatorName", false);
                    d0Var.k("completed", false);
                    d0Var.k("readyForScreenshot", false);
                    d0Var.k("makeScreenshot", false);
                    d0Var.k("cancelScreenshot", false);
                    d0Var.k("updateRequiredIdDocs", false);
                    d0Var.k("stepChange", false);
                    d0Var.k("verifyMobilePhoneTan", false);
                    d0Var.k("cancelVerifyMobilePhoneTan", false);
                    d0Var.k("applicantStatusChange", false);
                    d0Var.k("applicantActionStatusChange", false);
                    d0Var.k("applicantLevelChange", false);
                    d0Var.k("addedIdDoc", false);
                    d0Var.k("welcome", false);
                    d0Var.k("applicantImageReviewed", false);
                    d0Var.k("applicantQueueStatus", false);
                    d0Var.k(PlatformUtils.UNKNOWN, false);
                    d0Var.k("empty", false);
                    f33644b = d0Var;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public Type deserialize(@NotNull yn.e eVar) {
                    return Type.values()[eVar.e(getDescriptor())];
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{e2.f43502a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33644b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull Type type) {
                    fVar.k(getDescriptor(), type.ordinal());
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<Type> serializer() {
                    return a.f33643a;
                }
            }

            static {
                Companion = new b((DefaultConstructorMarker) null);
            }

            private Type(String str) {
                this.type = str;
            }

            @NotNull
            public final String getType() {
                return this.type;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<ServerMessage> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33645a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f33646b;

            static {
                a aVar = new a();
                f33645a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage", aVar, 1);
                pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                f33646b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @NotNull
            /* renamed from: a */
            public ServerMessage deserialize(@NotNull yn.e eVar) {
                Object obj;
                kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                yn.c b10 = eVar.b(descriptor);
                int i10 = 1;
                if (b10.o()) {
                    obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                } else {
                    obj = null;
                    int i11 = 0;
                    while (i10 != 0) {
                        int n10 = b10.n(descriptor);
                        if (n10 == -1) {
                            i10 = 0;
                        } else if (n10 == 0) {
                            obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                            i11 |= 1;
                        } else {
                            throw new wn.r(n10);
                        }
                    }
                    i10 = i11;
                }
                b10.c(descriptor);
                return new ServerMessage(i10, (Type) obj, (z1) null);
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                return new wn.c[]{Type.a.f33643a};
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f33646b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull ServerMessage serverMessage) {
                kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                yn.d b10 = fVar.b(descriptor);
                ServerMessage.a(serverMessage, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class b extends ServerMessage {
            @NotNull
            public static final C0545b Companion = new C0545b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33647b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.AddedIdDoc.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<b> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33648a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33649b;

                static {
                    a aVar = new a();
                    f33648a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.AddedIdDoc", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33649b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public b deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33652a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33652a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new b(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33652a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33649b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull b bVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    b.a(bVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$b$b  reason: collision with other inner class name */
            public static final class C0545b {
                private C0545b() {
                }

                public /* synthetic */ C0545b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<b> serializer() {
                    return a.f33648a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000  2\u00020\u0001:\u0002\b\u0016B\u001f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bB3\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001a\u0010\u001fJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getImageId$annotations", "()V", "imageId", "b", "e", "getSessionId$annotations", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final C0546b Companion = new C0546b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33650a;

                /* renamed from: b  reason: collision with root package name */
                private final String f33651b;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.AddedIdDoc.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33652a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33653b;

                    static {
                        a aVar = new a();
                        f33652a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.AddedIdDoc.Payload", aVar, 2);
                        pluginGeneratedSerialDescriptor.k("imageId", true);
                        pluginGeneratedSerialDescriptor.k("sessionId", true);
                        f33653b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        int i10;
                        Object obj;
                        Object obj2;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        if (b10.o()) {
                            e2 e2Var = e2.f43502a;
                            obj = b10.p(descriptor, 0, e2Var, null);
                            obj2 = b10.p(descriptor, 1, e2Var, null);
                            i10 = 3;
                        } else {
                            obj2 = null;
                            Object obj3 = null;
                            int i11 = 0;
                            boolean z10 = true;
                            while (z10) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    z10 = false;
                                } else if (n10 == 0) {
                                    obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                                    i11 |= 1;
                                } else if (n10 == 1) {
                                    obj2 = b10.p(descriptor, 1, e2.f43502a, obj2);
                                    i11 |= 2;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            obj = obj3;
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (String) obj, (String) obj2, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33653b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$b$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$b$c$b  reason: collision with other inner class name */
                public static final class C0546b {
                    private C0546b() {
                    }

                    public /* synthetic */ C0546b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33652a;
                    }
                }

                public c() {
                    this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, String str, String str2, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33652a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33650a = null;
                    } else {
                        this.f33650a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f33651b = null;
                    } else {
                        this.f33651b = str2;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f33650a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33650a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f33651b != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 1, e2.f43502a, cVar.f33651b);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.a(this.f33650a, cVar.f33650a) && Intrinsics.a(this.f33651b, cVar.f33651b);
                }

                public int hashCode() {
                    String str = this.f33650a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f33651b;
                    if (str2 != null) {
                        i10 = str2.hashCode();
                    }
                    return hashCode + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(imageId=" + this.f33650a + ", sessionId=" + this.f33651b + ')';
                }

                public c(String str, String str2) {
                    this.f33650a = str;
                    this.f33651b = str2;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
                }
            }

            public b() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ b(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33648a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33647b = null;
                } else {
                    this.f33647b = cVar;
                }
            }

            public static final void a(@NotNull b bVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(bVar, dVar, fVar);
                if (dVar.z(fVar, 1) || bVar.f33647b != null) {
                    dVar.i(fVar, 1, c.a.f33652a, bVar.f33647b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.a(this.f33647b, ((b) obj).f33647b);
            }

            public int hashCode() {
                c cVar = this.f33647b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "AddedIdDoc(payload=" + this.f33647b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ b(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public b(c cVar) {
                super(Type.ADDED_ID_DOC);
                this.f33647b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class c extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final C0547c f33654b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantActionStatusChange.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<c> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33655a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33656b;

                static {
                    a aVar = new a();
                    f33655a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantActionStatusChange", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33656b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public c deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, C0547c.a.f33660a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, C0547c.a.f33660a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new c(i10, (Type) obj2, (C0547c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(C0547c.a.f33660a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33656b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    c.a(cVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<c> serializer() {
                    return a.f33655a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 $2\u00020\u0001:\u0002\b\u0016B+\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\u001fB?\b\u0017\u0012\u0006\u0010 \u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001e\u0010#J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001b\u0010\u0012¨\u0006%"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "getSessionId$annotations", "()V", "sessionId", "b", "h", "getStatus$annotations", "status", "c", "d", "getNewToken$annotations", "newToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            /* renamed from: com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c  reason: collision with other inner class name */
            public static final class C0547c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33657a;

                /* renamed from: b  reason: collision with root package name */
                private final String f33658b;

                /* renamed from: c  reason: collision with root package name */
                private final String f33659c;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantActionStatusChange.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c$a */
                public static final class a implements i0<C0547c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33660a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33661b;

                    static {
                        a aVar = new a();
                        f33660a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantActionStatusChange.Payload", aVar, 3);
                        pluginGeneratedSerialDescriptor.k("sessionId", true);
                        pluginGeneratedSerialDescriptor.k("status", true);
                        pluginGeneratedSerialDescriptor.k("newToken", true);
                        f33661b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    /* JADX WARNING: Multi-variable type inference failed */
                    @org.jetbrains.annotations.NotNull
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.c.C0547c deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
                        /*
                            r11 = this;
                            kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                            yn.c r12 = r12.b(r0)
                            boolean r1 = r12.o()
                            r2 = 0
                            r3 = 2
                            r4 = 0
                            r5 = 1
                            if (r1 == 0) goto L_0x0023
                            kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r4 = r12.p(r0, r4, r1, r2)
                            java.lang.Object r5 = r12.p(r0, r5, r1, r2)
                            java.lang.Object r1 = r12.p(r0, r3, r1, r2)
                            r2 = 7
                            r3 = 7
                            goto L_0x005e
                        L_0x0023:
                            r1 = r2
                            r6 = r1
                            r7 = r6
                            r2 = 0
                            r8 = 1
                        L_0x0028:
                            if (r8 == 0) goto L_0x005a
                            int r9 = r12.n(r0)
                            r10 = -1
                            if (r9 == r10) goto L_0x0058
                            if (r9 == 0) goto L_0x004f
                            if (r9 == r5) goto L_0x0046
                            if (r9 != r3) goto L_0x0040
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r7 = r12.p(r0, r3, r9, r7)
                            r2 = r2 | 4
                            goto L_0x0028
                        L_0x0040:
                            wn.r r12 = new wn.r
                            r12.<init>((int) r9)
                            throw r12
                        L_0x0046:
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r6 = r12.p(r0, r5, r9, r6)
                            r2 = r2 | 2
                            goto L_0x0028
                        L_0x004f:
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r1 = r12.p(r0, r4, r9, r1)
                            r2 = r2 | 1
                            goto L_0x0028
                        L_0x0058:
                            r8 = 0
                            goto L_0x0028
                        L_0x005a:
                            r4 = r1
                            r3 = r2
                            r5 = r6
                            r1 = r7
                        L_0x005e:
                            r12.c(r0)
                            com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c r12 = new com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c
                            java.lang.String r4 = (java.lang.String) r4
                            java.lang.String r5 = (java.lang.String) r5
                            r6 = r1
                            java.lang.String r6 = (java.lang.String) r6
                            r7 = 0
                            r2 = r12
                            r2.<init>((int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (kotlinx.serialization.internal.z1) r7)
                            return r12
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.c.C0547c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c");
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33661b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull C0547c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        C0547c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$c$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                /* renamed from: com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$c$c$b */
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<C0547c> serializer() {
                        return a.f33660a;
                    }
                }

                public C0547c() {
                    this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ C0547c(int i10, String str, String str2, String str3, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33660a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33657a = null;
                    } else {
                        this.f33657a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f33658b = null;
                    } else {
                        this.f33658b = str2;
                    }
                    if ((i10 & 4) == 0) {
                        this.f33659c = null;
                    } else {
                        this.f33659c = str3;
                    }
                }

                public static final void a(@NotNull C0547c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f33657a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33657a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f33658b != null) {
                        dVar.i(fVar, 1, e2.f43502a, cVar.f33658b);
                    }
                    if (dVar.z(fVar, 2) || cVar.f33659c != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 2, e2.f43502a, cVar.f33659c);
                    }
                }

                public final String d() {
                    return this.f33659c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0547c)) {
                        return false;
                    }
                    C0547c cVar = (C0547c) obj;
                    return Intrinsics.a(this.f33657a, cVar.f33657a) && Intrinsics.a(this.f33658b, cVar.f33658b) && Intrinsics.a(this.f33659c, cVar.f33659c);
                }

                public int hashCode() {
                    String str = this.f33657a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f33658b;
                    int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.f33659c;
                    if (str3 != null) {
                        i10 = str3.hashCode();
                    }
                    return hashCode2 + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(sessionId=" + this.f33657a + ", status=" + this.f33658b + ", newToken=" + this.f33659c + ')';
                }

                public C0547c(String str, String str2, String str3) {
                    this.f33657a = str;
                    this.f33658b = str2;
                    this.f33659c = str3;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ C0547c(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
                }
            }

            public c() {
                this((C0547c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ c(int i10, Type type, C0547c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33655a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33654b = null;
                } else {
                    this.f33654b = cVar;
                }
            }

            public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(cVar, dVar, fVar);
                if (dVar.z(fVar, 1) || cVar.f33654b != null) {
                    dVar.i(fVar, 1, C0547c.a.f33660a, cVar.f33654b);
                }
            }

            public final C0547c c() {
                return this.f33654b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.a(this.f33654b, ((c) obj).f33654b);
            }

            public int hashCode() {
                C0547c cVar = this.f33654b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApplicantActionStatusChange(payload=" + this.f33654b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ c(C0547c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public c(C0547c cVar) {
                super(Type.APPLICANT_ACTION_STATUS_CHANGE);
                this.f33654b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class d extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33662b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantImageReviewed.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<d> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33663a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33664b;

                static {
                    a aVar = new a();
                    f33663a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantImageReviewed", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33664b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public d deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33667a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33667a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new d(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33667a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33664b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull d dVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    d.a(dVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<d> serializer() {
                    return a.f33663a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000  2\u00020\u0001:\u0002\b\u0016B\u001f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bB3\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001a\u0010\u001fJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getNewToken$annotations", "()V", "newToken", "b", "e", "getSessionId$annotations", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33665a;

                /* renamed from: b  reason: collision with root package name */
                private final String f33666b;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantImageReviewed.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33667a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33668b;

                    static {
                        a aVar = new a();
                        f33667a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantImageReviewed.Payload", aVar, 2);
                        pluginGeneratedSerialDescriptor.k("newToken", true);
                        pluginGeneratedSerialDescriptor.k("sessionId", true);
                        f33668b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        int i10;
                        Object obj;
                        Object obj2;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        if (b10.o()) {
                            e2 e2Var = e2.f43502a;
                            obj = b10.p(descriptor, 0, e2Var, null);
                            obj2 = b10.p(descriptor, 1, e2Var, null);
                            i10 = 3;
                        } else {
                            obj2 = null;
                            Object obj3 = null;
                            int i11 = 0;
                            boolean z10 = true;
                            while (z10) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    z10 = false;
                                } else if (n10 == 0) {
                                    obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                                    i11 |= 1;
                                } else if (n10 == 1) {
                                    obj2 = b10.p(descriptor, 1, e2.f43502a, obj2);
                                    i11 |= 2;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            obj = obj3;
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (String) obj, (String) obj2, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33668b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$d$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33667a;
                    }
                }

                public c() {
                    this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, String str, String str2, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33667a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33665a = null;
                    } else {
                        this.f33665a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f33666b = null;
                    } else {
                        this.f33666b = str2;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f33665a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33665a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f33666b != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 1, e2.f43502a, cVar.f33666b);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.a(this.f33665a, cVar.f33665a) && Intrinsics.a(this.f33666b, cVar.f33666b);
                }

                public int hashCode() {
                    String str = this.f33665a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f33666b;
                    if (str2 != null) {
                        i10 = str2.hashCode();
                    }
                    return hashCode + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(newToken=" + this.f33665a + ", sessionId=" + this.f33666b + ')';
                }

                public c(String str, String str2) {
                    this.f33665a = str;
                    this.f33666b = str2;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
                }
            }

            public d() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ d(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33663a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33662b = null;
                } else {
                    this.f33662b = cVar;
                }
            }

            public static final void a(@NotNull d dVar, @NotNull yn.d dVar2, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(dVar, dVar2, fVar);
                if (dVar2.z(fVar, 1) || dVar.f33662b != null) {
                    dVar2.i(fVar, 1, c.a.f33667a, dVar.f33662b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.a(this.f33662b, ((d) obj).f33662b);
            }

            public int hashCode() {
                c cVar = this.f33662b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApplicantImageReviewed(payload=" + this.f33662b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ d(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public d(c cVar) {
                super(Type.APPLICANT_IMAGE_REVIEWED);
                this.f33662b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class e extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33669b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantLevelChange.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<e> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33670a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33671b;

                static {
                    a aVar = new a();
                    f33670a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantLevelChange", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33671b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public e deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33674a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33674a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new e(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33674a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33671b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull e eVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    e.a(eVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<e> serializer() {
                    return a.f33670a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\b\u0016B3\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getLevelName$annotations", "()V", "levelName", "b", "e", "getNewToken$annotations", "newToken", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33672a;

                /* renamed from: b  reason: collision with root package name */
                private final String f33673b;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantLevelChange.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33674a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33675b;

                    static {
                        a aVar = new a();
                        f33674a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantLevelChange.Payload", aVar, 2);
                        pluginGeneratedSerialDescriptor.k("levelName", true);
                        pluginGeneratedSerialDescriptor.k("newToken", false);
                        f33675b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        int i10;
                        Object obj;
                        Object obj2;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        if (b10.o()) {
                            e2 e2Var = e2.f43502a;
                            obj = b10.p(descriptor, 0, e2Var, null);
                            obj2 = b10.p(descriptor, 1, e2Var, null);
                            i10 = 3;
                        } else {
                            obj2 = null;
                            Object obj3 = null;
                            int i11 = 0;
                            boolean z10 = true;
                            while (z10) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    z10 = false;
                                } else if (n10 == 0) {
                                    obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                                    i11 |= 1;
                                } else if (n10 == 1) {
                                    obj2 = b10.p(descriptor, 1, e2.f43502a, obj2);
                                    i11 |= 2;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            obj = obj3;
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (String) obj, (String) obj2, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33675b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$e$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33674a;
                    }
                }

                public /* synthetic */ c(int i10, String str, String str2, z1 z1Var) {
                    if (2 != (i10 & 2)) {
                        p1.a(i10, 2, a.f33674a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33672a = null;
                    } else {
                        this.f33672a = str;
                    }
                    this.f33673b = str2;
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    if (dVar.z(fVar, 0) || cVar.f33672a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33672a);
                    }
                    dVar.i(fVar, 1, e2.f43502a, cVar.f33673b);
                }

                public final String e() {
                    return this.f33673b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.a(this.f33672a, cVar.f33672a) && Intrinsics.a(this.f33673b, cVar.f33673b);
                }

                public int hashCode() {
                    String str = this.f33672a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f33673b;
                    if (str2 != null) {
                        i10 = str2.hashCode();
                    }
                    return hashCode + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(levelName=" + this.f33672a + ", newToken=" + this.f33673b + ')';
                }
            }

            public e() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ e(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33670a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33669b = null;
                } else {
                    this.f33669b = cVar;
                }
            }

            public static final void a(@NotNull e eVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(eVar, dVar, fVar);
                if (dVar.z(fVar, 1) || eVar.f33669b != null) {
                    dVar.i(fVar, 1, c.a.f33674a, eVar.f33669b);
                }
            }

            public final c c() {
                return this.f33669b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.a(this.f33669b, ((e) obj).f33669b);
            }

            public int hashCode() {
                c cVar = this.f33669b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApplicantLevelChange(payload=" + this.f33669b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ e(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public e(c cVar) {
                super(Type.APPLICANT_LEVEL_CHANGE);
                this.f33669b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class f extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33676b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantQueueStatus.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<f> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33677a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33678b;

                static {
                    a aVar = new a();
                    f33677a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantQueueStatus", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33678b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public f deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33681a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33681a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new f(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33681a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33678b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull f fVar2) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    f.a(fVar2, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<f> serializer() {
                    return a.f33677a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 !2\u00020\u0001:\u0002\b\u0017B\u001f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001b\u0010\u001cB3\b\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001b\u0010 J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u0012\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\u0013¨\u0006\""}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "", "Ljava/lang/Long;", "e", "()Ljava/lang/Long;", "getWaitTimeSec$annotations", "()V", "waitTimeSec", "b", "c", "getQueuePlace$annotations", "queuePlace", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final Long f33679a;

                /* renamed from: b  reason: collision with root package name */
                private final Long f33680b;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantQueueStatus.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33681a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33682b;

                    static {
                        a aVar = new a();
                        f33681a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantQueueStatus.Payload", aVar, 2);
                        pluginGeneratedSerialDescriptor.k("waitTimeSec", true);
                        pluginGeneratedSerialDescriptor.k("queuePlace", true);
                        f33682b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        int i10;
                        Object obj;
                        Object obj2;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        if (b10.o()) {
                            b1 b1Var = b1.f43468a;
                            obj = b10.p(descriptor, 0, b1Var, null);
                            obj2 = b10.p(descriptor, 1, b1Var, null);
                            i10 = 3;
                        } else {
                            obj2 = null;
                            Object obj3 = null;
                            int i11 = 0;
                            boolean z10 = true;
                            while (z10) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    z10 = false;
                                } else if (n10 == 0) {
                                    obj3 = b10.p(descriptor, 0, b1.f43468a, obj3);
                                    i11 |= 1;
                                } else if (n10 == 1) {
                                    obj2 = b10.p(descriptor, 1, b1.f43468a, obj2);
                                    i11 |= 2;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            obj = obj3;
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (Long) obj, (Long) obj2, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        b1 b1Var = b1.f43468a;
                        return new wn.c[]{xn.a.t(b1Var), xn.a.t(b1Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33682b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$f$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33681a;
                    }
                }

                public c() {
                    this((Long) null, (Long) null, 3, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, Long l10, Long l11, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33681a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33679a = null;
                    } else {
                        this.f33679a = l10;
                    }
                    if ((i10 & 2) == 0) {
                        this.f33680b = null;
                    } else {
                        this.f33680b = l11;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f33679a != null) {
                        dVar.i(fVar, 0, b1.f43468a, cVar.f33679a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f33680b != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 1, b1.f43468a, cVar.f33680b);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.a(this.f33679a, cVar.f33679a) && Intrinsics.a(this.f33680b, cVar.f33680b);
                }

                public int hashCode() {
                    Long l10 = this.f33679a;
                    int i10 = 0;
                    int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
                    Long l11 = this.f33680b;
                    if (l11 != null) {
                        i10 = l11.hashCode();
                    }
                    return hashCode + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(waitTimeSec=" + this.f33679a + ", queuePlace=" + this.f33680b + ')';
                }

                public c(Long l10, Long l11) {
                    this.f33679a = l10;
                    this.f33680b = l11;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(Long l10, Long l11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11);
                }
            }

            public f() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ f(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33677a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33676b = null;
                } else {
                    this.f33676b = cVar;
                }
            }

            public static final void a(@NotNull f fVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar2) {
                ServerMessage.a(fVar, dVar, fVar2);
                if (dVar.z(fVar2, 1) || fVar.f33676b != null) {
                    dVar.i(fVar2, 1, c.a.f33681a, fVar.f33676b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && Intrinsics.a(this.f33676b, ((f) obj).f33676b);
            }

            public int hashCode() {
                c cVar = this.f33676b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApplicantQueueStatus(payload=" + this.f33676b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ f(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public f(c cVar) {
                super(Type.APPLICANT_QUEUE_STATUS);
                this.f33676b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class g extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33683b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantStatusChange.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<g> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33684a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33685b;

                static {
                    a aVar = new a();
                    f33684a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantStatusChange", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33685b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public g deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33689a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33689a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new g(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33689a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33685b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull g gVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    g.a(gVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<g> serializer() {
                    return a.f33684a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 $2\u00020\u0001:\u0002\b\u0016B+\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\u001fB?\b\u0017\u0012\u0006\u0010 \u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001e\u0010#J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001b\u0010\u0012¨\u0006%"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "getSessionId$annotations", "()V", "sessionId", "b", "h", "getStatus$annotations", "status", "c", "d", "getNewToken$annotations", "newToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33686a;

                /* renamed from: b  reason: collision with root package name */
                private final String f33687b;

                /* renamed from: c  reason: collision with root package name */
                private final String f33688c;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ApplicantStatusChange.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33689a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33690b;

                    static {
                        a aVar = new a();
                        f33689a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ApplicantStatusChange.Payload", aVar, 3);
                        pluginGeneratedSerialDescriptor.k("sessionId", true);
                        pluginGeneratedSerialDescriptor.k("status", true);
                        pluginGeneratedSerialDescriptor.k("newToken", true);
                        f33690b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    /* JADX WARNING: Multi-variable type inference failed */
                    @org.jetbrains.annotations.NotNull
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.g.c deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
                        /*
                            r11 = this;
                            kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                            yn.c r12 = r12.b(r0)
                            boolean r1 = r12.o()
                            r2 = 0
                            r3 = 2
                            r4 = 0
                            r5 = 1
                            if (r1 == 0) goto L_0x0023
                            kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r4 = r12.p(r0, r4, r1, r2)
                            java.lang.Object r5 = r12.p(r0, r5, r1, r2)
                            java.lang.Object r1 = r12.p(r0, r3, r1, r2)
                            r2 = 7
                            r3 = 7
                            goto L_0x005e
                        L_0x0023:
                            r1 = r2
                            r6 = r1
                            r7 = r6
                            r2 = 0
                            r8 = 1
                        L_0x0028:
                            if (r8 == 0) goto L_0x005a
                            int r9 = r12.n(r0)
                            r10 = -1
                            if (r9 == r10) goto L_0x0058
                            if (r9 == 0) goto L_0x004f
                            if (r9 == r5) goto L_0x0046
                            if (r9 != r3) goto L_0x0040
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r7 = r12.p(r0, r3, r9, r7)
                            r2 = r2 | 4
                            goto L_0x0028
                        L_0x0040:
                            wn.r r12 = new wn.r
                            r12.<init>((int) r9)
                            throw r12
                        L_0x0046:
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r6 = r12.p(r0, r5, r9, r6)
                            r2 = r2 | 2
                            goto L_0x0028
                        L_0x004f:
                            kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                            java.lang.Object r1 = r12.p(r0, r4, r9, r1)
                            r2 = r2 | 1
                            goto L_0x0028
                        L_0x0058:
                            r8 = 0
                            goto L_0x0028
                        L_0x005a:
                            r4 = r1
                            r3 = r2
                            r5 = r6
                            r1 = r7
                        L_0x005e:
                            r12.c(r0)
                            com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$g$c r12 = new com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$g$c
                            java.lang.String r4 = (java.lang.String) r4
                            java.lang.String r5 = (java.lang.String) r5
                            r6 = r1
                            java.lang.String r6 = (java.lang.String) r6
                            r7 = 0
                            r2 = r12
                            r2.<init>((int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (kotlinx.serialization.internal.z1) r7)
                            return r12
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.g.c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.SNSMessage$ServerMessage$g$c");
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        e2 e2Var = e2.f43502a;
                        return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33690b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$g$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33689a;
                    }
                }

                public c() {
                    this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, String str, String str2, String str3, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33689a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33686a = null;
                    } else {
                        this.f33686a = str;
                    }
                    if ((i10 & 2) == 0) {
                        this.f33687b = null;
                    } else {
                        this.f33687b = str2;
                    }
                    if ((i10 & 4) == 0) {
                        this.f33688c = null;
                    } else {
                        this.f33688c = str3;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    boolean z10 = false;
                    if (dVar.z(fVar, 0) || cVar.f33686a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33686a);
                    }
                    if (dVar.z(fVar, 1) || cVar.f33687b != null) {
                        dVar.i(fVar, 1, e2.f43502a, cVar.f33687b);
                    }
                    if (dVar.z(fVar, 2) || cVar.f33688c != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.i(fVar, 2, e2.f43502a, cVar.f33688c);
                    }
                }

                public final String d() {
                    return this.f33688c;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.a(this.f33686a, cVar.f33686a) && Intrinsics.a(this.f33687b, cVar.f33687b) && Intrinsics.a(this.f33688c, cVar.f33688c);
                }

                public int hashCode() {
                    String str = this.f33686a;
                    int i10 = 0;
                    int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f33687b;
                    int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.f33688c;
                    if (str3 != null) {
                        i10 = str3.hashCode();
                    }
                    return hashCode2 + i10;
                }

                @NotNull
                public String toString() {
                    return "Payload(sessionId=" + this.f33686a + ", status=" + this.f33687b + ", newToken=" + this.f33688c + ')';
                }

                public c(String str, String str2, String str3) {
                    this.f33686a = str;
                    this.f33687b = str2;
                    this.f33688c = str3;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
                }
            }

            public g() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ g(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33684a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33683b = null;
                } else {
                    this.f33683b = cVar;
                }
            }

            public static final void a(@NotNull g gVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(gVar, dVar, fVar);
                if (dVar.z(fVar, 1) || gVar.f33683b != null) {
                    dVar.i(fVar, 1, c.a.f33689a, gVar.f33683b);
                }
            }

            public final c c() {
                return this.f33683b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Intrinsics.a(this.f33683b, ((g) obj).f33683b);
            }

            public int hashCode() {
                c cVar = this.f33683b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "ApplicantStatusChange(payload=" + this.f33683b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ g(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public g(c cVar) {
                super(Type.APPLICANT_STATUS_CHANGE);
                this.f33683b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\b\u0013B\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$h;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "<init>", "()V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class h extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.CancelScreenshot.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$h;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<h> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33691a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33692b;

                static {
                    a aVar = new a();
                    f33691a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.CancelScreenshot", aVar, 1);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    f33692b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public h deserialize(@NotNull yn.e eVar) {
                    Object obj;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    int i10 = 1;
                    if (b10.o()) {
                        obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                    } else {
                        obj = null;
                        int i11 = 0;
                        while (i10 != 0) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                i10 = 0;
                            } else if (n10 == 0) {
                                obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                                i11 |= 1;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new h(i10, (Type) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33692b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull h hVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    h.a(hVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$h$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$h;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<h> serializer() {
                    return a.f33691a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ h(int i10, Type type, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33691a.getDescriptor());
                }
            }

            public static final void a(@NotNull h hVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(hVar, dVar, fVar);
            }

            public h() {
                super(Type.CANCEL_SCREENSHOT);
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\b\u0013B\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$i;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "<init>", "()V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class i extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.CancelVerifyMobilePhoneTan.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$i;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<i> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33693a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33694b;

                static {
                    a aVar = new a();
                    f33693a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.CancelVerifyMobilePhoneTan", aVar, 1);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    f33694b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public i deserialize(@NotNull yn.e eVar) {
                    Object obj;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    int i10 = 1;
                    if (b10.o()) {
                        obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                    } else {
                        obj = null;
                        int i11 = 0;
                        while (i10 != 0) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                i10 = 0;
                            } else if (n10 == 0) {
                                obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                                i11 |= 1;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new i(i10, (Type) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33694b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull i iVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    i.a(iVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$i$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$i;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<i> serializer() {
                    return a.f33693a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ i(int i10, Type type, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33693a.getDescriptor());
                }
            }

            public static final void a(@NotNull i iVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(iVar, dVar, fVar);
            }

            public i() {
                super(Type.CANCEL_VERIFY_MOBILE_PHONE_TAN);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0001¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$j;", "", "Lzn/a;", "json", "", "jsonString", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "a", "Lwn/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class j {
            private j() {
            }

            public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ServerMessage a(@NotNull zn.a aVar, @NotNull String str) {
                f.c cVar;
                ServerMessage fVar;
                d.c cVar2;
                b.c cVar3;
                c.C0547c cVar4;
                g.c cVar5;
                e.c cVar6;
                ScreenShotPayload screenShotPayload;
                ScreenShotPayload screenShotPayload2;
                k.c cVar7;
                p.c cVar8;
                try {
                    if (r.E(str)) {
                        return new l();
                    }
                    u uVar = (u) aVar.b(wn.n.c(aVar.a(), n0.n(u.class)), str);
                    String c10 = uVar.c();
                    if (Intrinsics.a(c10, Type.CANCEL_VERIFY_MOBILE_PHONE_TAN.getType())) {
                        return new i();
                    }
                    if (Intrinsics.a(c10, Type.VERIFY_MOBILE_PHONE_TAN.getType())) {
                        return new s();
                    }
                    if (Intrinsics.a(c10, Type.STEP_CHANGE.getType())) {
                        JsonElement a10 = uVar.a();
                        if (a10 != null) {
                            cVar8 = (p.c) aVar.d(p.c.Companion.serializer(), a10);
                        } else {
                            cVar8 = null;
                        }
                        fVar = new p(cVar8);
                    } else if (Intrinsics.a(c10, Type.COMPLETED.getType())) {
                        JsonElement a11 = uVar.a();
                        if (a11 != null) {
                            cVar7 = (k.c) aVar.d(k.c.Companion.serializer(), a11);
                        } else {
                            cVar7 = null;
                        }
                        fVar = new k(cVar7);
                    } else if (Intrinsics.a(c10, Type.MODERATOR_NAME.getType())) {
                        JsonElement a12 = uVar.a();
                        if (a12 != null) {
                            n.c cVar9 = (n.c) aVar.d(n.c.Companion.serializer(), a12);
                            if (cVar9 != null) {
                                fVar = new n(cVar9);
                            }
                        }
                        return new q(uVar.c());
                    } else if (Intrinsics.a(c10, Type.READY_FOR_SCREENSHOT.getType())) {
                        JsonElement a13 = uVar.a();
                        if (a13 != null) {
                            screenShotPayload2 = (ScreenShotPayload) aVar.d(ScreenShotPayload.Companion.serializer(), a13);
                        } else {
                            screenShotPayload2 = null;
                        }
                        fVar = new o(screenShotPayload2);
                    } else if (Intrinsics.a(c10, Type.MAKE_SCREENSHOT.getType())) {
                        JsonElement a14 = uVar.a();
                        if (a14 != null) {
                            screenShotPayload = (ScreenShotPayload) aVar.d(ScreenShotPayload.Companion.serializer(), a14);
                        } else {
                            screenShotPayload = null;
                        }
                        fVar = new m(screenShotPayload);
                    } else if (Intrinsics.a(c10, Type.CANCEL_SCREENSHOT.getType())) {
                        return new h();
                    } else {
                        if (Intrinsics.a(c10, Type.UPDATE_REQUIRED_ID_DOCS.getType())) {
                            return new r();
                        }
                        if (Intrinsics.a(c10, Type.APPLICANT_LEVEL_CHANGE.getType())) {
                            JsonElement a15 = uVar.a();
                            if (a15 != null) {
                                cVar6 = (e.c) aVar.d(e.c.Companion.serializer(), a15);
                            } else {
                                cVar6 = null;
                            }
                            fVar = new e(cVar6);
                        } else if (Intrinsics.a(c10, Type.APPLICANT_STATUS_CHANGE.getType())) {
                            JsonElement a16 = uVar.a();
                            if (a16 != null) {
                                cVar5 = (g.c) aVar.d(g.c.Companion.serializer(), a16);
                            } else {
                                cVar5 = null;
                            }
                            fVar = new g(cVar5);
                        } else if (Intrinsics.a(c10, Type.APPLICANT_ACTION_STATUS_CHANGE.getType())) {
                            JsonElement a17 = uVar.a();
                            if (a17 != null) {
                                cVar4 = (c.C0547c) aVar.d(c.C0547c.Companion.serializer(), a17);
                            } else {
                                cVar4 = null;
                            }
                            fVar = new c(cVar4);
                        } else if (Intrinsics.a(c10, Type.WELCOME.getType())) {
                            return new t();
                        } else {
                            if (Intrinsics.a(c10, Type.ADDED_ID_DOC.getType())) {
                                JsonElement a18 = uVar.a();
                                if (a18 != null) {
                                    cVar3 = (b.c) aVar.d(b.c.Companion.serializer(), a18);
                                } else {
                                    cVar3 = null;
                                }
                                fVar = new b(cVar3);
                            } else if (Intrinsics.a(c10, Type.APPLICANT_IMAGE_REVIEWED.getType())) {
                                JsonElement a19 = uVar.a();
                                if (a19 != null) {
                                    cVar2 = (d.c) aVar.d(d.c.Companion.serializer(), a19);
                                } else {
                                    cVar2 = null;
                                }
                                fVar = new d(cVar2);
                            } else if (Intrinsics.a(c10, Type.APPLICANT_QUEUE_STATUS.getType())) {
                                JsonElement a20 = uVar.a();
                                if (a20 != null) {
                                    cVar = (f.c) aVar.d(f.c.Companion.serializer(), a20);
                                } else {
                                    cVar = null;
                                }
                                fVar = new f(cVar);
                            } else {
                                wg.a.d(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "unknown message: " + str, (Throwable) null, 4, (Object) null);
                                return new q(uVar.c());
                            }
                        }
                    }
                    return fVar;
                } catch (Exception e10) {
                    com.sumsub.log.b.b(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Can't parse server message=" + str, e10);
                    return new q((String) null);
                }
            }

            @NotNull
            public final wn.c<ServerMessage> serializer() {
                return a.f33645a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0003\b\n\u0018B\u0013\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fB1\b\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000e\u0010\u0016J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;)V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class k extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33695b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.Completed.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<k> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33696a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33697b;

                static {
                    a aVar = new a();
                    f33696a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Completed", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33697b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public k deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33699a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33699a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new k(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33699a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33697b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull k kVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    k.a(kVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<k> serializer() {
                    return a.f33696a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\b\u0011B\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0017B'\b\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "getApplicantCompleted$annotations", "()V", "applicantCompleted", "<init>", "(Ljava/lang/Boolean;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final Boolean f33698a;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.Completed.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33699a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33700b;

                    static {
                        a aVar = new a();
                        f33699a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Completed.Payload", aVar, 1);
                        pluginGeneratedSerialDescriptor.k("applicantCompleted", true);
                        f33700b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        Object obj;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        int i10 = 1;
                        if (b10.o()) {
                            obj = b10.p(descriptor, 0, kotlinx.serialization.internal.i.f43529a, null);
                        } else {
                            obj = null;
                            int i11 = 0;
                            while (i10 != 0) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    i10 = 0;
                                } else if (n10 == 0) {
                                    obj = b10.p(descriptor, 0, kotlinx.serialization.internal.i.f43529a, obj);
                                    i11 |= 1;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (Boolean) obj, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        return new wn.c[]{xn.a.t(kotlinx.serialization.internal.i.f43529a)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33700b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$k$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33699a;
                    }
                }

                public c() {
                    this((Boolean) null, 1, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, Boolean bool, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33699a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33698a = null;
                    } else {
                        this.f33698a = bool;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    if (dVar.z(fVar, 0) || cVar.f33698a != null) {
                        dVar.i(fVar, 0, kotlinx.serialization.internal.i.f43529a, cVar.f33698a);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.a(this.f33698a, ((c) obj).f33698a);
                }

                public int hashCode() {
                    Boolean bool = this.f33698a;
                    if (bool == null) {
                        return 0;
                    }
                    return bool.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Payload(applicantCompleted=" + this.f33698a + ')';
                }

                public c(Boolean bool) {
                    this.f33698a = bool;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : bool);
                }
            }

            public k() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ k(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33696a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33695b = null;
                } else {
                    this.f33695b = cVar;
                }
            }

            public static final void a(@NotNull k kVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(kVar, dVar, fVar);
                if (dVar.z(fVar, 1) || kVar.f33695b != null) {
                    dVar.i(fVar, 1, c.a.f33699a, kVar.f33695b);
                }
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ k(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public k(c cVar) {
                super(Type.COMPLETED);
                this.f33695b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$l;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class l extends ServerMessage {
            public l() {
                super(Type.EMPTY);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\b\u0012B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$m;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class m extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final ScreenShotPayload f33701b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.MakeScreenshot.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$m;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<m> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33702a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33703b;

                static {
                    a aVar = new a();
                    f33702a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.MakeScreenshot", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33703b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public m deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, ScreenShotPayload.a.f33641a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, ScreenShotPayload.a.f33641a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new m(i10, (Type) obj2, (ScreenShotPayload) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(ScreenShotPayload.a.f33641a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33703b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull m mVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    m.a(mVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$m$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$m;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<m> serializer() {
                    return a.f33702a;
                }
            }

            public m() {
                this((ScreenShotPayload) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ m(int i10, Type type, ScreenShotPayload screenShotPayload, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33702a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33701b = null;
                } else {
                    this.f33701b = screenShotPayload;
                }
            }

            public static final void a(@NotNull m mVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(mVar, dVar, fVar);
                if (dVar.z(fVar, 1) || mVar.f33701b != null) {
                    dVar.i(fVar, 1, ScreenShotPayload.a.f33641a, mVar.f33701b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof m) && Intrinsics.a(this.f33701b, ((m) obj).f33701b);
            }

            public int hashCode() {
                ScreenShotPayload screenShotPayload = this.f33701b;
                if (screenShotPayload == null) {
                    return 0;
                }
                return screenShotPayload.hashCode();
            }

            @NotNull
            public String toString() {
                return "MakeScreenshot(payload=" + this.f33701b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ m(ScreenShotPayload screenShotPayload, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : screenShotPayload);
            }

            public m(ScreenShotPayload screenShotPayload) {
                super(Type.MAKE_SCREENSHOT);
                this.f33701b = screenShotPayload;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class n extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final c f33704b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ModeratorName.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<n> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33705a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33706b;

                static {
                    a aVar = new a();
                    f33705a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ModeratorName", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", false);
                    f33706b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public n deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.z(descriptor, 1, c.a.f33708a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.z(descriptor, 1, c.a.f33708a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new n(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, c.a.f33708a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33706b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull n nVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    n.a(nVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<n> serializer() {
                    return a.f33705a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\b\u0011B\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017B'\b\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getName$annotations", "()V", "name", "<init>", "(Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33707a;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ModeratorName.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33708a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33709b;

                    static {
                        a aVar = new a();
                        f33708a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ModeratorName.Payload", aVar, 1);
                        pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
                        f33709b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        Object obj;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        int i10 = 1;
                        if (b10.o()) {
                            obj = b10.p(descriptor, 0, e2.f43502a, null);
                        } else {
                            obj = null;
                            int i11 = 0;
                            while (i10 != 0) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    i10 = 0;
                                } else if (n10 == 0) {
                                    obj = b10.p(descriptor, 0, e2.f43502a, obj);
                                    i11 |= 1;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (String) obj, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        return new wn.c[]{xn.a.t(e2.f43502a)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33709b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$n$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33708a;
                    }
                }

                public c() {
                    this((String) null, 1, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, String str, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33708a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33707a = null;
                    } else {
                        this.f33707a = str;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    if (dVar.z(fVar, 0) || cVar.f33707a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33707a);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.a(this.f33707a, ((c) obj).f33707a);
                }

                public int hashCode() {
                    String str = this.f33707a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Payload(name=" + this.f33707a + ')';
                }

                public c(String str) {
                    this.f33707a = str;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str);
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ n(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (3 != (i10 & 3)) {
                    p1.a(i10, 3, a.f33705a.getDescriptor());
                }
                this.f33704b = cVar;
            }

            public static final void a(@NotNull n nVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(nVar, dVar, fVar);
                dVar.e(fVar, 1, c.a.f33708a, nVar.f33704b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof n) && Intrinsics.a(this.f33704b, ((n) obj).f33704b);
            }

            public int hashCode() {
                return this.f33704b.hashCode();
            }

            @NotNull
            public String toString() {
                return "ModeratorName(payload=" + this.f33704b + ')';
            }

            public n(@NotNull c cVar) {
                super(Type.MODERATOR_NAME);
                this.f33704b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\b\u0012B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$o;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$ScreenShotPayload;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class o extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final ScreenShotPayload f33710b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.ReadyForScreenshot.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$o;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<o> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33711a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33712b;

                static {
                    a aVar = new a();
                    f33711a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.ReadyForScreenshot", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33712b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public o deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, ScreenShotPayload.a.f33641a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, ScreenShotPayload.a.f33641a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new o(i10, (Type) obj2, (ScreenShotPayload) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(ScreenShotPayload.a.f33641a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33712b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull o oVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    o.a(oVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$o$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$o;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<o> serializer() {
                    return a.f33711a;
                }
            }

            public o() {
                this((ScreenShotPayload) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ o(int i10, Type type, ScreenShotPayload screenShotPayload, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33711a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33710b = null;
                } else {
                    this.f33710b = screenShotPayload;
                }
            }

            public static final void a(@NotNull o oVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(oVar, dVar, fVar);
                if (dVar.z(fVar, 1) || oVar.f33710b != null) {
                    dVar.i(fVar, 1, ScreenShotPayload.a.f33641a, oVar.f33710b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof o) && Intrinsics.a(this.f33710b, ((o) obj).f33710b);
            }

            public int hashCode() {
                ScreenShotPayload screenShotPayload = this.f33710b;
                if (screenShotPayload == null) {
                    return 0;
                }
                return screenShotPayload.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReadyForScreenshot(payload=" + this.f33710b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ o(ScreenShotPayload screenShotPayload, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : screenShotPayload);
            }

            public o(ScreenShotPayload screenShotPayload) {
                super(Type.READY_FOR_SCREENSHOT);
                this.f33710b = screenShotPayload;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\b\u0012\u0014B\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018B1\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "b", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "c", "()Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "payload", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class p extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final c f33713b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.StepChange.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<p> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33714a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33715b;

                static {
                    a aVar = new a();
                    f33714a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.StepChange", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("payload", true);
                    f33715b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public p deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, c.a.f33717a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, c.a.f33717a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new p(i10, (Type) obj2, (c) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(c.a.f33717a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33715b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull p pVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    p.a(pVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<p> serializer() {
                    return a.f33714a;
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\b\u0011B\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017B'\b\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getIdDocSetType$annotations", "()V", "idDocSetType", "<init>", "(Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            @wn.j
            public static final class c {
                @NotNull
                public static final b Companion = new b((DefaultConstructorMarker) null);

                /* renamed from: a  reason: collision with root package name */
                private final String f33716a;

                @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.StepChange.Payload.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class a implements i0<c> {
                    @NotNull

                    /* renamed from: a  reason: collision with root package name */
                    public static final a f33717a;

                    /* renamed from: b  reason: collision with root package name */
                    public static final /* synthetic */ kotlinx.serialization.descriptors.f f33718b;

                    static {
                        a aVar = new a();
                        f33717a = aVar;
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.StepChange.Payload", aVar, 1);
                        pluginGeneratedSerialDescriptor.k("idDocSetType", true);
                        f33718b = pluginGeneratedSerialDescriptor;
                    }

                    private a() {
                    }

                    @NotNull
                    /* renamed from: a */
                    public c deserialize(@NotNull yn.e eVar) {
                        Object obj;
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.c b10 = eVar.b(descriptor);
                        int i10 = 1;
                        if (b10.o()) {
                            obj = b10.p(descriptor, 0, e2.f43502a, null);
                        } else {
                            obj = null;
                            int i11 = 0;
                            while (i10 != 0) {
                                int n10 = b10.n(descriptor);
                                if (n10 == -1) {
                                    i10 = 0;
                                } else if (n10 == 0) {
                                    obj = b10.p(descriptor, 0, e2.f43502a, obj);
                                    i11 |= 1;
                                } else {
                                    throw new wn.r(n10);
                                }
                            }
                            i10 = i11;
                        }
                        b10.c(descriptor);
                        return new c(i10, (String) obj, (z1) null);
                    }

                    @NotNull
                    public wn.c<?>[] childSerializers() {
                        return new wn.c[]{xn.a.t(e2.f43502a)};
                    }

                    @NotNull
                    public kotlinx.serialization.descriptors.f getDescriptor() {
                        return f33718b;
                    }

                    @NotNull
                    public wn.c<?>[] typeParametersSerializers() {
                        return i0.a.a(this);
                    }

                    /* renamed from: a */
                    public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                        yn.d b10 = fVar.b(descriptor);
                        c.a(cVar, b10, descriptor);
                        b10.c(descriptor);
                    }
                }

                @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$p$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
                public static final class b {
                    private b() {
                    }

                    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    @NotNull
                    public final wn.c<c> serializer() {
                        return a.f33717a;
                    }
                }

                public c() {
                    this((String) null, 1, (DefaultConstructorMarker) null);
                }

                public /* synthetic */ c(int i10, String str, z1 z1Var) {
                    if ((i10 & 0) != 0) {
                        p1.a(i10, 0, a.f33717a.getDescriptor());
                    }
                    if ((i10 & 1) == 0) {
                        this.f33716a = null;
                    } else {
                        this.f33716a = str;
                    }
                }

                public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                    if (dVar.z(fVar, 0) || cVar.f33716a != null) {
                        dVar.i(fVar, 0, e2.f43502a, cVar.f33716a);
                    }
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof c) && Intrinsics.a(this.f33716a, ((c) obj).f33716a);
                }

                public int hashCode() {
                    String str = this.f33716a;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Payload(idDocSetType=" + this.f33716a + ')';
                }

                public c(String str) {
                    this.f33716a = str;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ c(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? null : str);
                }
            }

            public p() {
                this((c) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ p(int i10, Type type, c cVar, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33714a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33713b = null;
                } else {
                    this.f33713b = cVar;
                }
            }

            public static final void a(@NotNull p pVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(pVar, dVar, fVar);
                if (dVar.z(fVar, 1) || pVar.f33713b != null) {
                    dVar.i(fVar, 1, c.a.f33717a, pVar.f33713b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof p) && Intrinsics.a(this.f33713b, ((p) obj).f33713b);
            }

            public int hashCode() {
                c cVar = this.f33713b;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "StepChange(payload=" + this.f33713b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ p(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : cVar);
            }

            public p(c cVar) {
                super(Type.STEP_CHANGE);
                this.f33713b = cVar;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\b\u0011B\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017B1\b\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0016\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$q;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "messageType", "<init>", "(Ljava/lang/String;)V", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class q extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            /* renamed from: b  reason: collision with root package name */
            private final String f33719b;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.Unknown.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$q;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<q> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33720a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33721b;

                static {
                    a aVar = new a();
                    f33720a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Unknown", aVar, 2);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    pluginGeneratedSerialDescriptor.k("messageType", true);
                    f33721b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public q deserialize(@NotNull yn.e eVar) {
                    int i10;
                    Object obj;
                    Object obj2;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    if (b10.o()) {
                        obj2 = b10.z(descriptor, 0, Type.a.f33643a, null);
                        obj = b10.p(descriptor, 1, e2.f43502a, null);
                        i10 = 3;
                    } else {
                        obj2 = null;
                        Object obj3 = null;
                        int i11 = 0;
                        boolean z10 = true;
                        while (z10) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                z10 = false;
                            } else if (n10 == 0) {
                                obj2 = b10.z(descriptor, 0, Type.a.f33643a, obj2);
                                i11 |= 1;
                            } else if (n10 == 1) {
                                obj3 = b10.p(descriptor, 1, e2.f43502a, obj3);
                                i11 |= 2;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        obj = obj3;
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new q(i10, (Type) obj2, (String) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a, xn.a.t(e2.f43502a)};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33721b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull q qVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    q.a(qVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$q$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$q;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<q> serializer() {
                    return a.f33720a;
                }
            }

            public q() {
                this((String) null, 1, (DefaultConstructorMarker) null);
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ q(int i10, Type type, String str, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33720a.getDescriptor());
                }
                if ((i10 & 2) == 0) {
                    this.f33719b = null;
                } else {
                    this.f33719b = str;
                }
            }

            public static final void a(@NotNull q qVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(qVar, dVar, fVar);
                if (dVar.z(fVar, 1) || qVar.f33719b != null) {
                    dVar.i(fVar, 1, e2.f43502a, qVar.f33719b);
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof q) && Intrinsics.a(this.f33719b, ((q) obj).f33719b);
            }

            public int hashCode() {
                String str = this.f33719b;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Unknown(messageType=" + this.f33719b + ')';
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ q(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : str);
            }

            public q(String str) {
                super(Type.UNKNOWN);
                this.f33719b = str;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\b\u0013B\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$r;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "<init>", "()V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class r extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.UpdateRequiredIdDocs.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$r;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<r> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33722a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33723b;

                static {
                    a aVar = new a();
                    f33722a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.UpdateRequiredIdDocs", aVar, 1);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    f33723b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public r deserialize(@NotNull yn.e eVar) {
                    Object obj;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    int i10 = 1;
                    if (b10.o()) {
                        obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                    } else {
                        obj = null;
                        int i11 = 0;
                        while (i10 != 0) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                i10 = 0;
                            } else if (n10 == 0) {
                                obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                                i11 |= 1;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new r(i10, (Type) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33723b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull r rVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    r.a(rVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$r$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$r;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<r> serializer() {
                    return a.f33722a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ r(int i10, Type type, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33722a.getDescriptor());
                }
            }

            public static final void a(@NotNull r rVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(rVar, dVar, fVar);
            }

            public r() {
                super(Type.UPDATE_REQUIRED_ID_DOCS);
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\b\u0013B\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$s;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "<init>", "()V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class s extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.VerifyMobilePhoneTan.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$s;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<s> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33724a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33725b;

                static {
                    a aVar = new a();
                    f33724a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.VerifyMobilePhoneTan", aVar, 1);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    f33725b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public s deserialize(@NotNull yn.e eVar) {
                    Object obj;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    int i10 = 1;
                    if (b10.o()) {
                        obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                    } else {
                        obj = null;
                        int i11 = 0;
                        while (i10 != 0) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                i10 = 0;
                            } else if (n10 == 0) {
                                obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                                i11 |= 1;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new s(i10, (Type) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33725b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull s sVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    s.a(sVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$s$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$s;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<s> serializer() {
                    return a.f33724a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ s(int i10, Type type, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33724a.getDescriptor());
                }
            }

            public static final void a(@NotNull s sVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(sVar, dVar, fVar);
            }

            public s() {
                super(Type.VERIFY_MOBILE_PHONE_TAN);
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\b\u0013B\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$t;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "<init>", "()V", "", "seen1", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;", "type", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$Type;Lkotlinx/serialization/internal/z1;)V", "Companion", "b", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @wn.j
        public static final class t extends ServerMessage {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/SNSMessage.ServerMessage.Welcome.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$t;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class a implements i0<t> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33726a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33727b;

                static {
                    a aVar = new a();
                    f33726a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSMessage.ServerMessage.Welcome", aVar, 1);
                    pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
                    f33727b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                @NotNull
                /* renamed from: a */
                public t deserialize(@NotNull yn.e eVar) {
                    Object obj;
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.c b10 = eVar.b(descriptor);
                    int i10 = 1;
                    if (b10.o()) {
                        obj = b10.z(descriptor, 0, Type.a.f33643a, null);
                    } else {
                        obj = null;
                        int i11 = 0;
                        while (i10 != 0) {
                            int n10 = b10.n(descriptor);
                            if (n10 == -1) {
                                i10 = 0;
                            } else if (n10 == 0) {
                                obj = b10.z(descriptor, 0, Type.a.f33643a, obj);
                                i11 |= 1;
                            } else {
                                throw new wn.r(n10);
                            }
                        }
                        i10 = i11;
                    }
                    b10.c(descriptor);
                    return new t(i10, (Type) obj, (z1) null);
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{Type.a.f33643a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33727b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull t tVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    t.a(tVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$t$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage$t;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<t> serializer() {
                    return a.f33726a;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public /* synthetic */ t(int i10, Type type, z1 z1Var) {
                super(i10, type, z1Var);
                if (1 != (i10 & 1)) {
                    p1.a(i10, 1, a.f33726a.getDescriptor());
                }
            }

            public static final void a(@NotNull t tVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                ServerMessage.a(tVar, dVar, fVar);
            }

            public t() {
                super(Type.WELCOME);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ServerMessage(int i10, Type type, z1 z1Var) {
            super((DefaultConstructorMarker) null);
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.f33645a.getDescriptor());
            }
            this.f33633a = type;
        }

        public static final void a(@NotNull ServerMessage serverMessage, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
            dVar.e(fVar, 0, Type.a.f33643a, serverMessage.f33633a);
        }

        public ServerMessage(@NotNull Type type) {
            super((DefaultConstructorMarker) null);
            this.f33633a = type;
        }
    }

    private SNSMessage() {
    }

    public /* synthetic */ SNSMessage(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
