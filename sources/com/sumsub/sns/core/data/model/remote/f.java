package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.FlowActionType;
import com.sumsub.sns.core.data.model.FlowActionType$$serializer;
import com.sumsub.sns.core.data.model.VideoRequiredType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 =2\u00020\u0001:\u0004\b\n\f\rB?\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b7\u00108Bo\b\u0017\u0012\u0006\u00109\u001a\u00020\u001b\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b7\u0010<J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\b\u001a\u00020\tHÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J\t\u0010\r\u001a\u00020\tHÆ\u0003J\t\u0010\u000e\u001a\u00020\tHÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003JO\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u0011HÆ\u0001J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u0013\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R \u0010\u0014\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010 \u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\"R \u0010\u0015\u001a\u00020\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010'\u0012\u0004\b*\u0010$\u001a\u0004\b(\u0010)R \u0010\u0016\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010 \u0012\u0004\b,\u0010$\u001a\u0004\b+\u0010\"R \u0010\u0017\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010 \u0012\u0004\b.\u0010$\u001a\u0004\b-\u0010\"R \u0010\u0018\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010/\u0012\u0004\b2\u0010$\u001a\u0004\b0\u00101R \u0010\u0019\u001a\u00020\u00118\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u00103\u0012\u0004\b6\u0010$\u001a\u0004\b4\u00105¨\u0006>"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "c", "d", "e", "Lcom/sumsub/sns/core/data/model/remote/f$c;", "f", "Lcom/sumsub/sns/core/data/model/remote/f$d;", "g", "id", "applicantId", "type", "createdAt", "externalActionId", "requiredIdDocs", "review", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "getId$annotations", "()V", "h", "getApplicantId$annotations", "Lcom/sumsub/sns/core/data/model/FlowActionType;", "t", "()Lcom/sumsub/sns/core/data/model/FlowActionType;", "getType$annotations", "j", "getCreatedAt$annotations", "l", "getExternalActionId$annotations", "Lcom/sumsub/sns/core/data/model/remote/f$c;", "p", "()Lcom/sumsub/sns/core/data/model/remote/f$c;", "getRequiredIdDocs$annotations", "Lcom/sumsub/sns/core/data/model/remote/f$d;", "r", "()Lcom/sumsub/sns/core/data/model/remote/f$d;", "getReview$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowActionType;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/f$c;Lcom/sumsub/sns/core/data/model/remote/f$d;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/FlowActionType;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/remote/f$c;Lcom/sumsub/sns/core/data/model/remote/f$d;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class f {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33926a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33927b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final FlowActionType f33928c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f33929d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f33930e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final c f33931f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final d f33932g;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteAction.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/f;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<f> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33933a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ kotlinx.serialization.descriptors.f f33934b;

        static {
            a aVar = new a();
            f33933a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteAction", aVar, 7);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, false);
            pluginGeneratedSerialDescriptor.k("applicantId", false);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, false);
            pluginGeneratedSerialDescriptor.k("createdAt", false);
            pluginGeneratedSerialDescriptor.k("externalActionId", false);
            pluginGeneratedSerialDescriptor.k("requiredIdDocs", false);
            pluginGeneratedSerialDescriptor.k("review", false);
            f33934b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.f deserialize(@org.jetbrains.annotations.NotNull yn.e r21) {
            /*
                r20 = this;
                kotlinx.serialization.descriptors.f r0 = r20.getDescriptor()
                r1 = r21
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 6
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
                r8 = 0
                r9 = 1
                r10 = 0
                if (r2 == 0) goto L_0x0045
                java.lang.String r2 = r1.m(r0, r8)
                java.lang.String r8 = r1.m(r0, r9)
                com.sumsub.sns.core.data.model.FlowActionType$$serializer r9 = com.sumsub.sns.core.data.model.FlowActionType$$serializer.INSTANCE
                java.lang.Object r7 = r1.z(r0, r7, r9, r10)
                java.lang.String r5 = r1.m(r0, r5)
                java.lang.String r6 = r1.m(r0, r6)
                com.sumsub.sns.core.data.model.remote.f$c$a r9 = com.sumsub.sns.core.data.model.remote.f.c.a.f33936a
                java.lang.Object r4 = r1.z(r0, r4, r9, r10)
                com.sumsub.sns.core.data.model.remote.f$d$a r9 = com.sumsub.sns.core.data.model.remote.f.d.a.f33948a
                java.lang.Object r3 = r1.z(r0, r3, r9, r10)
                r9 = 127(0x7f, float:1.78E-43)
                r12 = r2
                r15 = r5
                r16 = r6
                r13 = r8
                r11 = 127(0x7f, float:1.78E-43)
                goto L_0x00a6
            L_0x0045:
                r8 = r10
                r11 = r8
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r16 = 1
            L_0x004e:
                if (r16 == 0) goto L_0x009d
                int r9 = r1.n(r0)
                switch(r9) {
                    case -1: goto L_0x0099;
                    case 0: goto L_0x008e;
                    case 1: goto L_0x0086;
                    case 2: goto L_0x007d;
                    case 3: goto L_0x0076;
                    case 4: goto L_0x006f;
                    case 5: goto L_0x0066;
                    case 6: goto L_0x005d;
                    default: goto L_0x0057;
                }
            L_0x0057:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x005d:
                com.sumsub.sns.core.data.model.remote.f$d$a r9 = com.sumsub.sns.core.data.model.remote.f.d.a.f33948a
                java.lang.Object r8 = r1.z(r0, r3, r9, r8)
                r2 = r2 | 64
                goto L_0x009b
            L_0x0066:
                com.sumsub.sns.core.data.model.remote.f$c$a r9 = com.sumsub.sns.core.data.model.remote.f.c.a.f33936a
                java.lang.Object r15 = r1.z(r0, r4, r9, r15)
                r2 = r2 | 32
                goto L_0x009b
            L_0x006f:
                java.lang.String r14 = r1.m(r0, r6)
                r2 = r2 | 16
                goto L_0x009b
            L_0x0076:
                java.lang.String r13 = r1.m(r0, r5)
                r2 = r2 | 8
                goto L_0x009b
            L_0x007d:
                com.sumsub.sns.core.data.model.FlowActionType$$serializer r9 = com.sumsub.sns.core.data.model.FlowActionType$$serializer.INSTANCE
                java.lang.Object r12 = r1.z(r0, r7, r9, r12)
                r2 = r2 | 4
                goto L_0x009b
            L_0x0086:
                r9 = 1
                java.lang.String r11 = r1.m(r0, r9)
                r2 = r2 | 2
                goto L_0x004e
            L_0x008e:
                r9 = 1
                r10 = 0
                java.lang.String r17 = r1.m(r0, r10)
                r2 = r2 | 1
                r10 = r17
                goto L_0x004e
            L_0x0099:
                r16 = 0
            L_0x009b:
                r9 = 1
                goto L_0x004e
            L_0x009d:
                r3 = r8
                r7 = r12
                r16 = r14
                r4 = r15
                r12 = r10
                r15 = r13
                r13 = r11
                r11 = r2
            L_0x00a6:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.f r0 = new com.sumsub.sns.core.data.model.remote.f
                r14 = r7
                com.sumsub.sns.core.data.model.FlowActionType r14 = (com.sumsub.sns.core.data.model.FlowActionType) r14
                r17 = r4
                com.sumsub.sns.core.data.model.remote.f$c r17 = (com.sumsub.sns.core.data.model.remote.f.c) r17
                r18 = r3
                com.sumsub.sns.core.data.model.remote.f$d r18 = (com.sumsub.sns.core.data.model.remote.f.d) r18
                r19 = 0
                r10 = r0
                r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.f.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.f");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{e2Var, e2Var, FlowActionType$$serializer.INSTANCE, e2Var, e2Var, c.a.f33936a, d.a.f33948a};
        }

        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return f33934b;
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

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/f;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<f> serializer() {
            return a.f33933a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0003\b\u0014\u001fB\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0018\u0010\u0019B-\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Lcom/sumsub/sns/core/data/model/remote/f$c$c;", "docSets", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "b", "()Ljava/util/List;", "getDocSets$annotations", "()V", "<init>", "(Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "c", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class c {
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<C0557c> f33935a;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteAction.RequiredIdDocs.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/f$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<c> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33936a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f33937b;

            static {
                a aVar = new a();
                f33936a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteAction.RequiredIdDocs", aVar, 1);
                pluginGeneratedSerialDescriptor.k("docSets", false);
                f33937b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @NotNull
            /* renamed from: a */
            public c deserialize(@NotNull e eVar) {
                Object obj;
                kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                yn.c b10 = eVar.b(descriptor);
                int i10 = 1;
                if (b10.o()) {
                    obj = b10.z(descriptor, 0, new kotlinx.serialization.internal.f(C0557c.a.f33941a), null);
                } else {
                    obj = null;
                    int i11 = 0;
                    while (i10 != 0) {
                        int n10 = b10.n(descriptor);
                        if (n10 == -1) {
                            i10 = 0;
                        } else if (n10 == 0) {
                            obj = b10.z(descriptor, 0, new kotlinx.serialization.internal.f(C0557c.a.f33941a), obj);
                            i11 |= 1;
                        } else {
                            throw new r(n10);
                        }
                    }
                    i10 = i11;
                }
                b10.c(descriptor);
                return new c(i10, (List) obj, (z1) null);
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                return new wn.c[]{new kotlinx.serialization.internal.f(C0557c.a.f33941a)};
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f33937b;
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

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/f$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<c> serializer() {
                return a.f33936a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 +2\u00020\u0001:\u0002\b\fB%\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b%\u0010&BE\b\u0017\u0012\u0006\u0010'\u001a\u00020\u0013\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b%\u0010*J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\b\u001a\u00020\tHÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J-\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0011\u001a\u00020\rHÆ\u0001J\t\u0010\u0012\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0011\u001a\u00020\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010!\u0012\u0004\b$\u0010\u001c\u001a\u0004\b\"\u0010#¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$c$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/DocumentType;", "", "", "b", "Lcom/sumsub/sns/core/data/model/VideoRequiredType;", "c", "idDocSetType", "types", "videoRequired", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/DocumentType;", "d", "()Lcom/sumsub/sns/core/data/model/DocumentType;", "getIdDocSetType$annotations", "()V", "Ljava/util/List;", "f", "()Ljava/util/List;", "getTypes$annotations", "Lcom/sumsub/sns/core/data/model/VideoRequiredType;", "h", "()Lcom/sumsub/sns/core/data/model/VideoRequiredType;", "getVideoRequired$annotations", "<init>", "(Lcom/sumsub/sns/core/data/model/DocumentType;Ljava/util/List;Lcom/sumsub/sns/core/data/model/VideoRequiredType;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/DocumentType;Ljava/util/List;Lcom/sumsub/sns/core/data/model/VideoRequiredType;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        @j
        /* renamed from: com.sumsub.sns.core.data.model.remote.f$c$c  reason: collision with other inner class name */
        public static final class C0557c {
            @NotNull
            public static final b Companion = new b((DefaultConstructorMarker) null);
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final DocumentType f33938a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final List<String> f33939b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final VideoRequiredType f33940c;

            @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteAction.RequiredIdDocs.DocSetsItem.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/f$c$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.f$c$c$a */
            public static final class a implements i0<C0557c> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final a f33941a;

                /* renamed from: b  reason: collision with root package name */
                public static final /* synthetic */ kotlinx.serialization.descriptors.f f33942b;

                static {
                    a aVar = new a();
                    f33941a = aVar;
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteAction.RequiredIdDocs.DocSetsItem", aVar, 3);
                    pluginGeneratedSerialDescriptor.k("idDocSetType", false);
                    pluginGeneratedSerialDescriptor.k("types", false);
                    pluginGeneratedSerialDescriptor.k("videoRequired", false);
                    f33942b = pluginGeneratedSerialDescriptor;
                }

                private a() {
                }

                /* JADX WARNING: Multi-variable type inference failed */
                @org.jetbrains.annotations.NotNull
                /* renamed from: a */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public com.sumsub.sns.core.data.model.remote.f.c.C0557c deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
                    /*
                        r11 = this;
                        kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                        yn.c r12 = r12.b(r0)
                        boolean r1 = r12.o()
                        r2 = 0
                        r3 = 2
                        r4 = 0
                        r5 = 1
                        if (r1 == 0) goto L_0x002d
                        com.sumsub.sns.core.data.model.DocumentType$a$a r1 = com.sumsub.sns.core.data.model.DocumentType.a.C0543a.f33613a
                        java.lang.Object r1 = r12.z(r0, r4, r1, r2)
                        kotlinx.serialization.internal.f r4 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                        r4.<init>(r6)
                        java.lang.Object r4 = r12.z(r0, r5, r4, r2)
                        com.sumsub.sns.core.data.model.VideoRequiredType$a r5 = com.sumsub.sns.core.data.model.VideoRequiredType.a.f33728a
                        java.lang.Object r2 = r12.z(r0, r3, r5, r2)
                        r3 = 7
                        r3 = r4
                        r4 = 7
                        goto L_0x006c
                    L_0x002d:
                        r1 = r2
                        r6 = r1
                        r7 = 0
                        r8 = 1
                    L_0x0031:
                        if (r8 == 0) goto L_0x0068
                        int r9 = r12.n(r0)
                        r10 = -1
                        if (r9 == r10) goto L_0x0066
                        if (r9 == 0) goto L_0x005d
                        if (r9 == r5) goto L_0x004f
                        if (r9 != r3) goto L_0x0049
                        com.sumsub.sns.core.data.model.VideoRequiredType$a r9 = com.sumsub.sns.core.data.model.VideoRequiredType.a.f33728a
                        java.lang.Object r6 = r12.z(r0, r3, r9, r6)
                        r7 = r7 | 4
                        goto L_0x0031
                    L_0x0049:
                        wn.r r12 = new wn.r
                        r12.<init>((int) r9)
                        throw r12
                    L_0x004f:
                        kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                        kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                        r9.<init>(r10)
                        java.lang.Object r1 = r12.z(r0, r5, r9, r1)
                        r7 = r7 | 2
                        goto L_0x0031
                    L_0x005d:
                        com.sumsub.sns.core.data.model.DocumentType$a$a r9 = com.sumsub.sns.core.data.model.DocumentType.a.C0543a.f33613a
                        java.lang.Object r2 = r12.z(r0, r4, r9, r2)
                        r7 = r7 | 1
                        goto L_0x0031
                    L_0x0066:
                        r8 = 0
                        goto L_0x0031
                    L_0x0068:
                        r3 = r1
                        r1 = r2
                        r2 = r6
                        r4 = r7
                    L_0x006c:
                        r12.c(r0)
                        com.sumsub.sns.core.data.model.remote.f$c$c r12 = new com.sumsub.sns.core.data.model.remote.f$c$c
                        r5 = r1
                        com.sumsub.sns.core.data.model.DocumentType r5 = (com.sumsub.sns.core.data.model.DocumentType) r5
                        r6 = r3
                        java.util.List r6 = (java.util.List) r6
                        r7 = r2
                        com.sumsub.sns.core.data.model.VideoRequiredType r7 = (com.sumsub.sns.core.data.model.VideoRequiredType) r7
                        r8 = 0
                        r3 = r12
                        r3.<init>(r4, r5, r6, r7, r8)
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.f.c.C0557c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.f$c$c");
                }

                @NotNull
                public wn.c<?>[] childSerializers() {
                    return new wn.c[]{DocumentType.a.C0543a.f33613a, new kotlinx.serialization.internal.f(e2.f43502a), VideoRequiredType.a.f33728a};
                }

                @NotNull
                public kotlinx.serialization.descriptors.f getDescriptor() {
                    return f33942b;
                }

                @NotNull
                public wn.c<?>[] typeParametersSerializers() {
                    return i0.a.a(this);
                }

                /* renamed from: a */
                public void serialize(@NotNull yn.f fVar, @NotNull C0557c cVar) {
                    kotlinx.serialization.descriptors.f descriptor = getDescriptor();
                    yn.d b10 = fVar.b(descriptor);
                    C0557c.a(cVar, b10, descriptor);
                    b10.c(descriptor);
                }
            }

            @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$c$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/f$c$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
            /* renamed from: com.sumsub.sns.core.data.model.remote.f$c$c$b */
            public static final class b {
                private b() {
                }

                public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wn.c<C0557c> serializer() {
                    return a.f33941a;
                }
            }

            public /* synthetic */ C0557c(int i10, DocumentType documentType, List list, VideoRequiredType videoRequiredType, z1 z1Var) {
                if (7 != (i10 & 7)) {
                    p1.a(i10, 7, a.f33941a.getDescriptor());
                }
                this.f33938a = documentType;
                this.f33939b = list;
                this.f33940c = videoRequiredType;
            }

            public static /* synthetic */ C0557c a(C0557c cVar, DocumentType documentType, List<String> list, VideoRequiredType videoRequiredType, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    documentType = cVar.f33938a;
                }
                if ((i10 & 2) != 0) {
                    list = cVar.f33939b;
                }
                if ((i10 & 4) != 0) {
                    videoRequiredType = cVar.f33940c;
                }
                return cVar.a(documentType, list, videoRequiredType);
            }

            public static final void a(@NotNull C0557c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
                dVar.e(fVar, 0, DocumentType.a.C0543a.f33613a, cVar.f33938a);
                dVar.e(fVar, 1, new kotlinx.serialization.internal.f(e2.f43502a), cVar.f33939b);
                dVar.e(fVar, 2, VideoRequiredType.a.f33728a, cVar.f33940c);
            }

            public static /* synthetic */ void e() {
            }

            public static /* synthetic */ void g() {
            }

            public static /* synthetic */ void i() {
            }

            @NotNull
            public final DocumentType a() {
                return this.f33938a;
            }

            @NotNull
            public final C0557c a(@NotNull DocumentType documentType, @NotNull List<String> list, @NotNull VideoRequiredType videoRequiredType) {
                return new C0557c(documentType, list, videoRequiredType);
            }

            @NotNull
            public final List<String> b() {
                return this.f33939b;
            }

            @NotNull
            public final VideoRequiredType c() {
                return this.f33940c;
            }

            @NotNull
            public final DocumentType d() {
                return this.f33938a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0557c)) {
                    return false;
                }
                C0557c cVar = (C0557c) obj;
                return Intrinsics.a(this.f33938a, cVar.f33938a) && Intrinsics.a(this.f33939b, cVar.f33939b) && this.f33940c == cVar.f33940c;
            }

            @NotNull
            public final List<String> f() {
                return this.f33939b;
            }

            @NotNull
            public final VideoRequiredType h() {
                return this.f33940c;
            }

            public int hashCode() {
                return (((this.f33938a.hashCode() * 31) + this.f33939b.hashCode()) * 31) + this.f33940c.hashCode();
            }

            @NotNull
            public String toString() {
                return "DocSetsItem(idDocSetType=" + this.f33938a + ", types=" + this.f33939b + ", videoRequired=" + this.f33940c + ')';
            }

            public C0557c(@NotNull DocumentType documentType, @NotNull List<String> list, @NotNull VideoRequiredType videoRequiredType) {
                this.f33938a = documentType;
                this.f33939b = list;
                this.f33940c = videoRequiredType;
            }
        }

        public /* synthetic */ c(int i10, List list, z1 z1Var) {
            if (1 != (i10 & 1)) {
                p1.a(i10, 1, a.f33936a.getDescriptor());
            }
            this.f33935a = list;
        }

        public static /* synthetic */ c a(c cVar, List<C0557c> list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = cVar.f33935a;
            }
            return cVar.a(list);
        }

        public static final void a(@NotNull c cVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
            dVar.e(fVar, 0, new kotlinx.serialization.internal.f(C0557c.a.f33941a), cVar.f33935a);
        }

        public static /* synthetic */ void c() {
        }

        @NotNull
        public final c a(@NotNull List<C0557c> list) {
            return new c(list);
        }

        @NotNull
        public final List<C0557c> a() {
            return this.f33935a;
        }

        @NotNull
        public final List<C0557c> b() {
            return this.f33935a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f33935a, ((c) obj).f33935a);
        }

        public int hashCode() {
            return this.f33935a.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequiredIdDocs(docSets=" + this.f33935a + ')';
        }

        public c(@NotNull List<C0557c> list) {
            this.f33935a = list;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 12\u00020\u0001:\u0002\b\fBC\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,BW\b\u0017\u0012\u0006\u0010-\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b+\u00100J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0012\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u000eHÆ\u0003JL\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\b\u0010\u0017J\t\u0010\u0018\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0019\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\nR\"\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\rR\"\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010#\u0012\u0004\b&\u0010\u001f\u001a\u0004\b$\u0010%R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u0012\u0004\b(\u0010\u001f\u001a\u0004\b'\u0010\nR\"\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010#\u0012\u0004\b*\u0010\u001f\u001a\u0004\b)\u0010%¨\u00062"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$d;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "()Ljava/lang/Boolean;", "", "b", "()Ljava/lang/Integer;", "", "c", "d", "e", "reprocessing", "notificationFailureCnt", "reviewStatus", "autoChecked", "createDate", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/sumsub/sns/core/data/model/remote/f$d;", "toString", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "l", "getReprocessing$annotations", "()V", "Ljava/lang/Integer;", "j", "getNotificationFailureCnt$annotations", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "getReviewStatus$annotations", "f", "getAutoChecked$annotations", "h", "getCreateDate$annotations", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class d {
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final Boolean f33943a;

        /* renamed from: b  reason: collision with root package name */
        private final Integer f33944b;

        /* renamed from: c  reason: collision with root package name */
        private final String f33945c;

        /* renamed from: d  reason: collision with root package name */
        private final Boolean f33946d;

        /* renamed from: e  reason: collision with root package name */
        private final String f33947e;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteAction.Review.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/f$d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<d> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33948a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ kotlinx.serialization.descriptors.f f33949b;

            static {
                a aVar = new a();
                f33948a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteAction.Review", aVar, 5);
                pluginGeneratedSerialDescriptor.k("reprocessing", true);
                pluginGeneratedSerialDescriptor.k("notificationFailureCnt", true);
                pluginGeneratedSerialDescriptor.k("reviewStatus", true);
                pluginGeneratedSerialDescriptor.k("autoChecked", true);
                pluginGeneratedSerialDescriptor.k("createDate", true);
                f33949b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            /* JADX WARNING: Multi-variable type inference failed */
            @org.jetbrains.annotations.NotNull
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public com.sumsub.sns.core.data.model.remote.f.d deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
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
                    if (r2 == 0) goto L_0x0036
                    kotlinx.serialization.internal.i r2 = kotlinx.serialization.internal.i.f43529a
                    java.lang.Object r6 = r1.p(r0, r6, r2, r7)
                    kotlinx.serialization.internal.r0 r9 = kotlinx.serialization.internal.r0.f43577a
                    java.lang.Object r8 = r1.p(r0, r8, r9, r7)
                    kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r5 = r1.p(r0, r5, r9, r7)
                    java.lang.Object r2 = r1.p(r0, r3, r2, r7)
                    java.lang.Object r3 = r1.p(r0, r4, r9, r7)
                    r4 = 31
                    r10 = r5
                    r5 = 31
                    goto L_0x0089
                L_0x0036:
                    r9 = r7
                    r10 = r9
                    r11 = r10
                    r12 = r11
                    r2 = 0
                    r13 = 1
                L_0x003c:
                    if (r13 == 0) goto L_0x0084
                    int r14 = r1.n(r0)
                    r15 = -1
                    if (r14 == r15) goto L_0x0082
                    if (r14 == 0) goto L_0x0079
                    if (r14 == r8) goto L_0x0070
                    if (r14 == r5) goto L_0x0067
                    if (r14 == r3) goto L_0x005e
                    if (r14 != r4) goto L_0x0058
                    kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r12 = r1.p(r0, r4, r14, r12)
                    r2 = r2 | 16
                    goto L_0x003c
                L_0x0058:
                    wn.r r0 = new wn.r
                    r0.<init>((int) r14)
                    throw r0
                L_0x005e:
                    kotlinx.serialization.internal.i r14 = kotlinx.serialization.internal.i.f43529a
                    java.lang.Object r11 = r1.p(r0, r3, r14, r11)
                    r2 = r2 | 8
                    goto L_0x003c
                L_0x0067:
                    kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r10 = r1.p(r0, r5, r14, r10)
                    r2 = r2 | 4
                    goto L_0x003c
                L_0x0070:
                    kotlinx.serialization.internal.r0 r14 = kotlinx.serialization.internal.r0.f43577a
                    java.lang.Object r9 = r1.p(r0, r8, r14, r9)
                    r2 = r2 | 2
                    goto L_0x003c
                L_0x0079:
                    kotlinx.serialization.internal.i r14 = kotlinx.serialization.internal.i.f43529a
                    java.lang.Object r7 = r1.p(r0, r6, r14, r7)
                    r2 = r2 | 1
                    goto L_0x003c
                L_0x0082:
                    r13 = 0
                    goto L_0x003c
                L_0x0084:
                    r5 = r2
                    r6 = r7
                    r8 = r9
                    r2 = r11
                    r3 = r12
                L_0x0089:
                    r1.c(r0)
                    com.sumsub.sns.core.data.model.remote.f$d r0 = new com.sumsub.sns.core.data.model.remote.f$d
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    r7 = r8
                    java.lang.Integer r7 = (java.lang.Integer) r7
                    r8 = r10
                    java.lang.String r8 = (java.lang.String) r8
                    r9 = r2
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    r10 = r3
                    java.lang.String r10 = (java.lang.String) r10
                    r11 = 0
                    r4 = r0
                    r4.<init>((int) r5, (java.lang.Boolean) r6, (java.lang.Integer) r7, (java.lang.String) r8, (java.lang.Boolean) r9, (java.lang.String) r10, (kotlinx.serialization.internal.z1) r11)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.f.d.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.f$d");
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                i iVar = i.f43529a;
                e2 e2Var = e2.f43502a;
                return new wn.c[]{xn.a.t(iVar), xn.a.t(r0.f43577a), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(e2Var)};
            }

            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return f33949b;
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

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/f$d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/f$d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<d> serializer() {
                return a.f33948a;
            }
        }

        public d() {
            this((Boolean) null, (Integer) null, (String) null, (Boolean) null, (String) null, 31, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ d(int i10, Boolean bool, Integer num, String str, Boolean bool2, String str2, z1 z1Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.f33948a.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.f33943a = null;
            } else {
                this.f33943a = bool;
            }
            if ((i10 & 2) == 0) {
                this.f33944b = null;
            } else {
                this.f33944b = num;
            }
            if ((i10 & 4) == 0) {
                this.f33945c = null;
            } else {
                this.f33945c = str;
            }
            if ((i10 & 8) == 0) {
                this.f33946d = null;
            } else {
                this.f33946d = bool2;
            }
            if ((i10 & 16) == 0) {
                this.f33947e = null;
            } else {
                this.f33947e = str2;
            }
        }

        public static /* synthetic */ d a(d dVar, Boolean bool, Integer num, String str, Boolean bool2, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = dVar.f33943a;
            }
            if ((i10 & 2) != 0) {
                num = dVar.f33944b;
            }
            Integer num2 = num;
            if ((i10 & 4) != 0) {
                str = dVar.f33945c;
            }
            String str3 = str;
            if ((i10 & 8) != 0) {
                bool2 = dVar.f33946d;
            }
            Boolean bool3 = bool2;
            if ((i10 & 16) != 0) {
                str2 = dVar.f33947e;
            }
            return dVar.a(bool, num2, str3, bool3, str2);
        }

        public static final void a(@NotNull d dVar, @NotNull yn.d dVar2, @NotNull kotlinx.serialization.descriptors.f fVar) {
            boolean z10 = false;
            if (dVar2.z(fVar, 0) || dVar.f33943a != null) {
                dVar2.i(fVar, 0, i.f43529a, dVar.f33943a);
            }
            if (dVar2.z(fVar, 1) || dVar.f33944b != null) {
                dVar2.i(fVar, 1, r0.f43577a, dVar.f33944b);
            }
            if (dVar2.z(fVar, 2) || dVar.f33945c != null) {
                dVar2.i(fVar, 2, e2.f43502a, dVar.f33945c);
            }
            if (dVar2.z(fVar, 3) || dVar.f33946d != null) {
                dVar2.i(fVar, 3, i.f43529a, dVar.f33946d);
            }
            if (dVar2.z(fVar, 4) || dVar.f33947e != null) {
                z10 = true;
            }
            if (z10) {
                dVar2.i(fVar, 4, e2.f43502a, dVar.f33947e);
            }
        }

        public static /* synthetic */ void g() {
        }

        public static /* synthetic */ void i() {
        }

        public static /* synthetic */ void k() {
        }

        public static /* synthetic */ void m() {
        }

        public static /* synthetic */ void o() {
        }

        @NotNull
        public final d a(Boolean bool, Integer num, String str, Boolean bool2, String str2) {
            return new d(bool, num, str, bool2, str2);
        }

        public final Boolean a() {
            return this.f33943a;
        }

        public final Integer b() {
            return this.f33944b;
        }

        public final String c() {
            return this.f33945c;
        }

        public final Boolean d() {
            return this.f33946d;
        }

        public final String e() {
            return this.f33947e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f33943a, dVar.f33943a) && Intrinsics.a(this.f33944b, dVar.f33944b) && Intrinsics.a(this.f33945c, dVar.f33945c) && Intrinsics.a(this.f33946d, dVar.f33946d) && Intrinsics.a(this.f33947e, dVar.f33947e);
        }

        public final Boolean f() {
            return this.f33946d;
        }

        public final String h() {
            return this.f33947e;
        }

        public int hashCode() {
            Boolean bool = this.f33943a;
            int i10 = 0;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Integer num = this.f33944b;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.f33945c;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool2 = this.f33946d;
            int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str2 = this.f33947e;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode4 + i10;
        }

        public final Integer j() {
            return this.f33944b;
        }

        public final Boolean l() {
            return this.f33943a;
        }

        public final String n() {
            return this.f33945c;
        }

        @NotNull
        public String toString() {
            return "Review(reprocessing=" + this.f33943a + ", notificationFailureCnt=" + this.f33944b + ", reviewStatus=" + this.f33945c + ", autoChecked=" + this.f33946d + ", createDate=" + this.f33947e + ')';
        }

        public d(Boolean bool, Integer num, String str, Boolean bool2, String str2) {
            this.f33943a = bool;
            this.f33944b = num;
            this.f33945c = str;
            this.f33946d = bool2;
            this.f33947e = str2;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ d(java.lang.Boolean r5, java.lang.Integer r6, java.lang.String r7, java.lang.Boolean r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            /*
                r4 = this;
                r11 = r10 & 1
                r0 = 0
                if (r11 == 0) goto L_0x0007
                r11 = r0
                goto L_0x0008
            L_0x0007:
                r11 = r5
            L_0x0008:
                r5 = r10 & 2
                if (r5 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r6
            L_0x000f:
                r5 = r10 & 4
                if (r5 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r7
            L_0x0016:
                r5 = r10 & 8
                if (r5 == 0) goto L_0x001c
                r3 = r0
                goto L_0x001d
            L_0x001c:
                r3 = r8
            L_0x001d:
                r5 = r10 & 16
                if (r5 == 0) goto L_0x0023
                r10 = r0
                goto L_0x0024
            L_0x0023:
                r10 = r9
            L_0x0024:
                r5 = r4
                r6 = r11
                r7 = r1
                r8 = r2
                r9 = r3
                r5.<init>(r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.f.d.<init>(java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.Boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    public /* synthetic */ f(int i10, String str, String str2, FlowActionType flowActionType, String str3, String str4, c cVar, d dVar, z1 z1Var) {
        if (127 != (i10 & 127)) {
            p1.a(i10, 127, a.f33933a.getDescriptor());
        }
        this.f33926a = str;
        this.f33927b = str2;
        this.f33928c = flowActionType;
        this.f33929d = str3;
        this.f33930e = str4;
        this.f33931f = cVar;
        this.f33932g = dVar;
    }

    public static /* synthetic */ f a(f fVar, String str, String str2, FlowActionType flowActionType, String str3, String str4, c cVar, d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fVar.f33926a;
        }
        if ((i10 & 2) != 0) {
            str2 = fVar.f33927b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            flowActionType = fVar.f33928c;
        }
        FlowActionType flowActionType2 = flowActionType;
        if ((i10 & 8) != 0) {
            str3 = fVar.f33929d;
        }
        String str6 = str3;
        if ((i10 & 16) != 0) {
            str4 = fVar.f33930e;
        }
        String str7 = str4;
        if ((i10 & 32) != 0) {
            cVar = fVar.f33931f;
        }
        c cVar2 = cVar;
        if ((i10 & 64) != 0) {
            dVar = fVar.f33932g;
        }
        return fVar.a(str, str5, flowActionType2, str6, str7, cVar2, dVar);
    }

    public static final void a(@NotNull f fVar, @NotNull yn.d dVar, @NotNull kotlinx.serialization.descriptors.f fVar2) {
        dVar.y(fVar2, 0, fVar.f33926a);
        dVar.y(fVar2, 1, fVar.f33927b);
        dVar.e(fVar2, 2, FlowActionType$$serializer.INSTANCE, fVar.f33928c);
        dVar.y(fVar2, 3, fVar.f33929d);
        dVar.y(fVar2, 4, fVar.f33930e);
        dVar.e(fVar2, 5, c.a.f33936a, fVar.f33931f);
        dVar.e(fVar2, 6, d.a.f33948a, fVar.f33932g);
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o() {
    }

    public static /* synthetic */ void q() {
    }

    public static /* synthetic */ void s() {
    }

    public static /* synthetic */ void u() {
    }

    @NotNull
    public final f a(@NotNull String str, @NotNull String str2, @NotNull FlowActionType flowActionType, @NotNull String str3, @NotNull String str4, @NotNull c cVar, @NotNull d dVar) {
        return new f(str, str2, flowActionType, str3, str4, cVar, dVar);
    }

    @NotNull
    public final String a() {
        return this.f33926a;
    }

    @NotNull
    public final String b() {
        return this.f33927b;
    }

    @NotNull
    public final FlowActionType c() {
        return this.f33928c;
    }

    @NotNull
    public final String d() {
        return this.f33929d;
    }

    @NotNull
    public final String e() {
        return this.f33930e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f33926a, fVar.f33926a) && Intrinsics.a(this.f33927b, fVar.f33927b) && this.f33928c == fVar.f33928c && Intrinsics.a(this.f33929d, fVar.f33929d) && Intrinsics.a(this.f33930e, fVar.f33930e) && Intrinsics.a(this.f33931f, fVar.f33931f) && Intrinsics.a(this.f33932g, fVar.f33932g);
    }

    @NotNull
    public final c f() {
        return this.f33931f;
    }

    @NotNull
    public final d g() {
        return this.f33932g;
    }

    @NotNull
    public final String h() {
        return this.f33927b;
    }

    public int hashCode() {
        return (((((((((((this.f33926a.hashCode() * 31) + this.f33927b.hashCode()) * 31) + this.f33928c.hashCode()) * 31) + this.f33929d.hashCode()) * 31) + this.f33930e.hashCode()) * 31) + this.f33931f.hashCode()) * 31) + this.f33932g.hashCode();
    }

    @NotNull
    public final String j() {
        return this.f33929d;
    }

    @NotNull
    public final String l() {
        return this.f33930e;
    }

    @NotNull
    public final String n() {
        return this.f33926a;
    }

    @NotNull
    public final c p() {
        return this.f33931f;
    }

    @NotNull
    public final d r() {
        return this.f33932g;
    }

    @NotNull
    public final FlowActionType t() {
        return this.f33928c;
    }

    @NotNull
    public String toString() {
        return "RemoteAction(id=" + this.f33926a + ", applicantId=" + this.f33927b + ", type=" + this.f33928c + ", createdAt=" + this.f33929d + ", externalActionId=" + this.f33930e + ", requiredIdDocs=" + this.f33931f + ", review=" + this.f33932g + ')';
    }

    public f(@NotNull String str, @NotNull String str2, @NotNull FlowActionType flowActionType, @NotNull String str3, @NotNull String str4, @NotNull c cVar, @NotNull d dVar) {
        this.f33926a = str;
        this.f33927b = str2;
        this.f33928c = flowActionType;
        this.f33929d = str3;
        this.f33930e = str4;
        this.f33931f = cVar;
        this.f33932g = dVar;
    }
}
