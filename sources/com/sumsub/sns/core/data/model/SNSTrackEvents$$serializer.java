package com.sumsub.sns.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;
import wn.c;
import xn.a;
import yn.d;

@Metadata(bv = {}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0012\u001a\u00020\u000f8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"com/sumsub/sns/core/data/model/SNSTrackEvents.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "deserialize", "Lyn/f;", "encoder", "value", "", "serialize", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public final class SNSTrackEvents$$serializer implements i0<SNSTrackEvents> {
    @NotNull
    public static final SNSTrackEvents$$serializer INSTANCE;
    public static final /* synthetic */ f descriptor;

    static {
        SNSTrackEvents$$serializer sNSTrackEvents$$serializer = new SNSTrackEvents$$serializer();
        INSTANCE = sNSTrackEvents$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.SNSTrackEvents", sNSTrackEvents$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("activity", false);
        pluginGeneratedSerialDescriptor.k("ts", true);
        pluginGeneratedSerialDescriptor.k("payload", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SNSTrackEvents$$serializer() {
    }

    @NotNull
    public c<?>[] childSerializers() {
        e2 e2Var = e2.f43502a;
        return new c[]{e2Var, a.t(e2Var), a.t(new v0(e2Var, new wn.a(n0.b(Object.class), (c) null, new c[0])))};
    }

    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.sumsub.sns.core.data.model.SNSTrackEvents deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
        /*
            r16 = this;
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            kotlinx.serialization.descriptors.f r1 = r16.getDescriptor()
            r2 = r17
            yn.c r2 = r2.b(r1)
            boolean r3 = r2.o()
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L_0x0037
            java.lang.String r3 = r2.m(r1, r7)
            kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
            java.lang.Object r6 = r2.p(r1, r6, r8, r5)
            kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
            wn.a r10 = new wn.a
            kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
            wn.c[] r7 = new wn.c[r7]
            r10.<init>(r0, r5, r7)
            r9.<init>(r8, r10)
            java.lang.Object r0 = r2.p(r1, r4, r9, r5)
            r4 = 7
            r5 = r3
            goto L_0x0083
        L_0x0037:
            r3 = r5
            r8 = r3
            r10 = r8
            r9 = 0
            r11 = 1
        L_0x003c:
            if (r11 == 0) goto L_0x007f
            int r12 = r2.n(r1)
            r13 = -1
            if (r12 == r13) goto L_0x007d
            if (r12 == 0) goto L_0x0074
            if (r12 == r6) goto L_0x006a
            if (r12 != r4) goto L_0x0064
            kotlinx.serialization.internal.v0 r12 = new kotlinx.serialization.internal.v0
            kotlinx.serialization.internal.e2 r13 = kotlinx.serialization.internal.e2.f43502a
            wn.a r14 = new wn.a
            kotlin.reflect.d r15 = kotlin.jvm.internal.n0.b(r0)
            wn.c[] r6 = new wn.c[r7]
            r14.<init>(r15, r5, r6)
            r12.<init>(r13, r14)
            java.lang.Object r3 = r2.p(r1, r4, r12, r3)
            r9 = r9 | 4
            goto L_0x007b
        L_0x0064:
            wn.r r0 = new wn.r
            r0.<init>((int) r12)
            throw r0
        L_0x006a:
            kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
            r12 = 1
            java.lang.Object r10 = r2.p(r1, r12, r6, r10)
            r9 = r9 | 2
            goto L_0x007b
        L_0x0074:
            r12 = 1
            java.lang.String r8 = r2.m(r1, r7)
            r9 = r9 | 1
        L_0x007b:
            r6 = 1
            goto L_0x003c
        L_0x007d:
            r11 = 0
            goto L_0x003c
        L_0x007f:
            r0 = r3
            r5 = r8
            r4 = r9
            r6 = r10
        L_0x0083:
            r2.c(r1)
            com.sumsub.sns.core.data.model.SNSTrackEvents r1 = new com.sumsub.sns.core.data.model.SNSTrackEvents
            java.lang.String r6 = (java.lang.String) r6
            r7 = r0
            java.util.Map r7 = (java.util.Map) r7
            r8 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.SNSTrackEvents$$serializer.deserialize(yn.e):com.sumsub.sns.core.data.model.SNSTrackEvents");
    }

    @NotNull
    public f getDescriptor() {
        return descriptor;
    }

    public void serialize(@NotNull yn.f fVar, @NotNull SNSTrackEvents sNSTrackEvents) {
        f descriptor2 = getDescriptor();
        d b10 = fVar.b(descriptor2);
        SNSTrackEvents.write$Self(sNSTrackEvents, b10, descriptor2);
        b10.c(descriptor2);
    }

    @NotNull
    public c<?>[] typeParametersSerializers() {
        return i0.a.a(this);
    }
}
