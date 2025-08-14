package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.ReviewAnswerType;
import com.urbanairship.util.Attributes;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 52\u00020\u0001:\u0003\b\u000b\fBU\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010¢\u0006\u0004\b/\u00100Bi\b\u0017\u0012\u0006\u00101\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0001\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b/\u00104J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0003JW\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010HÆ\u0001J\t\u0010\u0017\u001a\u00020\nHÖ\u0001J\t\u0010\u0018\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#R\"\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010!\u0012\u0004\b&\u0010 \u001a\u0004\b%\u0010#R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010'\u0012\u0004\b*\u0010 \u001a\u0004\b(\u0010)R.\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010+\u0012\u0004\b.\u0010 \u001a\u0004\b,\u0010-¨\u00066"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/l;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/remote/l$c;", "", "b", "c", "", "", "d", "", "e", "reviewResult", "country", "identity", "imageIds", "imageReviewResults", "toString", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/remote/l$c;", "n", "()Lcom/sumsub/sns/core/data/model/remote/l$c;", "getReviewResult$annotations", "()V", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "getCountry$annotations", "h", "getIdentity$annotations", "Ljava/util/List;", "j", "()Ljava/util/List;", "getImageIds$annotations", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "getImageReviewResults$annotations", "<init>", "(Lcom/sumsub/sns/core/data/model/remote/l$c;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/remote/l$c;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class l {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final c f33982a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33983b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33984c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f33985d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<Integer, c> f33986e;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteRequiredDoc.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/l;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<l> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33987a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33988b;

        static {
            a aVar = new a();
            f33987a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteRequiredDoc", aVar, 5);
            pluginGeneratedSerialDescriptor.k("reviewResult", true);
            pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, true);
            pluginGeneratedSerialDescriptor.k("idDocType", true);
            pluginGeneratedSerialDescriptor.k("imageIds", true);
            pluginGeneratedSerialDescriptor.k("imageReviewResults", true);
            f33988b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.l deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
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
                if (r2 == 0) goto L_0x0041
                com.sumsub.sns.core.data.model.remote.l$c$a r2 = com.sumsub.sns.core.data.model.remote.l.c.a.f33993a
                java.lang.Object r6 = r1.p(r0, r6, r2, r7)
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r9, r7)
                java.lang.Object r5 = r1.p(r0, r5, r9, r7)
                kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.r0 r10 = kotlinx.serialization.internal.r0.f43577a
                r9.<init>(r10)
                java.lang.Object r3 = r1.p(r0, r3, r9, r7)
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                r9.<init>(r10, r2)
                java.lang.Object r2 = r1.p(r0, r4, r9, r7)
                r4 = 31
                r10 = r5
                r5 = 31
                goto L_0x00a4
            L_0x0041:
                r9 = r7
                r10 = r9
                r11 = r10
                r12 = r11
                r2 = 0
                r13 = 1
            L_0x0047:
                if (r13 == 0) goto L_0x009f
                int r14 = r1.n(r0)
                r15 = -1
                if (r14 == r15) goto L_0x009b
                if (r14 == 0) goto L_0x0090
                if (r14 == r8) goto L_0x0087
                if (r14 == r5) goto L_0x007e
                if (r14 == r3) goto L_0x0070
                if (r14 != r4) goto L_0x006a
                kotlinx.serialization.internal.v0 r14 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.r0 r15 = kotlinx.serialization.internal.r0.f43577a
                com.sumsub.sns.core.data.model.remote.l$c$a r6 = com.sumsub.sns.core.data.model.remote.l.c.a.f33993a
                r14.<init>(r15, r6)
                java.lang.Object r12 = r1.p(r0, r4, r14, r12)
                r2 = r2 | 16
                goto L_0x0099
            L_0x006a:
                wn.r r0 = new wn.r
                r0.<init>((int) r14)
                throw r0
            L_0x0070:
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.r0 r14 = kotlinx.serialization.internal.r0.f43577a
                r6.<init>(r14)
                java.lang.Object r11 = r1.p(r0, r3, r6, r11)
                r2 = r2 | 8
                goto L_0x0099
            L_0x007e:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r5, r6, r10)
                r2 = r2 | 4
                goto L_0x0099
            L_0x0087:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r8, r6, r9)
                r2 = r2 | 2
                goto L_0x0099
            L_0x0090:
                com.sumsub.sns.core.data.model.remote.l$c$a r6 = com.sumsub.sns.core.data.model.remote.l.c.a.f33993a
                r14 = 0
                java.lang.Object r7 = r1.p(r0, r14, r6, r7)
                r2 = r2 | 1
            L_0x0099:
                r6 = 0
                goto L_0x0047
            L_0x009b:
                r14 = 0
                r6 = 0
                r13 = 0
                goto L_0x0047
            L_0x009f:
                r5 = r2
                r6 = r7
                r8 = r9
                r3 = r11
                r2 = r12
            L_0x00a4:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.l r0 = new com.sumsub.sns.core.data.model.remote.l
                com.sumsub.sns.core.data.model.remote.l$c r6 = (com.sumsub.sns.core.data.model.remote.l.c) r6
                r7 = r8
                java.lang.String r7 = (java.lang.String) r7
                r8 = r10
                java.lang.String r8 = (java.lang.String) r8
                r9 = r3
                java.util.List r9 = (java.util.List) r9
                r10 = r2
                java.util.Map r10 = (java.util.Map) r10
                r11 = 0
                r4 = r0
                r4.<init>((int) r5, (com.sumsub.sns.core.data.model.remote.l.c) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List) r9, (java.util.Map) r10, (kotlinx.serialization.internal.z1) r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.l.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.l");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            c.a aVar = c.a.f33993a;
            e2 e2Var = e2.f43502a;
            r0 r0Var = r0.f43577a;
            return new wn.c[]{xn.a.t(aVar), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(r0Var)), xn.a.t(new v0(r0Var, aVar))};
        }

        @NotNull
        public f getDescriptor() {
            return f33988b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull l lVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            l.a(lVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/l$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/l;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<l> serializer() {
            return a.f33987a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 .2\u00020\u0001:\u0002\b\u000bB=\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b(\u0010)BQ\b\u0017\u0012\u0006\u0010*\u001a\u00020\u0014\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b(\u0010-J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rHÆ\u0003J?\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\rHÆ\u0001J\t\u0010\u0013\u001a\u00020\nHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u001e\u0012\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u0012\u0004\b#\u0010\u001d\u001a\u0004\b\"\u0010 R(\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010$\u0012\u0004\b'\u0010\u001d\u001a\u0004\b%\u0010&¨\u0006/"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/l$c;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "", "b", "c", "", "d", "answer", "moderationComment", "clientComment", "rejectLabels", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "e", "()Lcom/sumsub/sns/core/data/model/ReviewAnswerType;", "getAnswer$annotations", "()V", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getModerationComment$annotations", "g", "getClientComment$annotations", "Ljava/util/List;", "k", "()Ljava/util/List;", "getRejectLabels$annotations", "<init>", "(Lcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/ReviewAnswerType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    public static final class c {
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final ReviewAnswerType f33989a;

        /* renamed from: b  reason: collision with root package name */
        private final String f33990b;

        /* renamed from: c  reason: collision with root package name */
        private final String f33991c;

        /* renamed from: d  reason: collision with root package name */
        private final List<String> f33992d;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteRequiredDoc.ReviewResult.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/l$c;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements i0<c> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final a f33993a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ f f33994b;

            static {
                a aVar = new a();
                f33993a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteRequiredDoc.ReviewResult", aVar, 4);
                pluginGeneratedSerialDescriptor.k("reviewAnswer", true);
                pluginGeneratedSerialDescriptor.k("moderationComment", true);
                pluginGeneratedSerialDescriptor.k("clientComment", true);
                pluginGeneratedSerialDescriptor.k("rejectLabels", true);
                f33994b = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            /* JADX WARNING: Multi-variable type inference failed */
            @org.jetbrains.annotations.NotNull
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public com.sumsub.sns.core.data.model.remote.l.c deserialize(@org.jetbrains.annotations.NotNull yn.e r14) {
                /*
                    r13 = this;
                    kotlinx.serialization.descriptors.f r0 = r13.getDescriptor()
                    yn.c r14 = r14.b(r0)
                    boolean r1 = r14.o()
                    r2 = 3
                    r3 = 2
                    r4 = 0
                    r5 = 0
                    r6 = 1
                    if (r1 == 0) goto L_0x0031
                    com.sumsub.sns.core.data.model.ReviewAnswerType$a r1 = com.sumsub.sns.core.data.model.ReviewAnswerType.a.f33623a
                    java.lang.Object r1 = r14.p(r0, r5, r1, r4)
                    kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r6 = r14.p(r0, r6, r5, r4)
                    java.lang.Object r3 = r14.p(r0, r3, r5, r4)
                    kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                    r7.<init>(r5)
                    java.lang.Object r2 = r14.p(r0, r2, r7, r4)
                    r4 = 15
                    r5 = 15
                    goto L_0x007d
                L_0x0031:
                    r1 = r4
                    r7 = r1
                    r8 = r7
                    r9 = r8
                    r4 = 0
                    r10 = 1
                L_0x0037:
                    if (r10 == 0) goto L_0x0079
                    int r11 = r14.n(r0)
                    r12 = -1
                    if (r11 == r12) goto L_0x0077
                    if (r11 == 0) goto L_0x006e
                    if (r11 == r6) goto L_0x0065
                    if (r11 == r3) goto L_0x005c
                    if (r11 != r2) goto L_0x0056
                    kotlinx.serialization.internal.f r11 = new kotlinx.serialization.internal.f
                    kotlinx.serialization.internal.e2 r12 = kotlinx.serialization.internal.e2.f43502a
                    r11.<init>(r12)
                    java.lang.Object r9 = r14.p(r0, r2, r11, r9)
                    r4 = r4 | 8
                    goto L_0x0037
                L_0x0056:
                    wn.r r14 = new wn.r
                    r14.<init>((int) r11)
                    throw r14
                L_0x005c:
                    kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r8 = r14.p(r0, r3, r11, r8)
                    r4 = r4 | 4
                    goto L_0x0037
                L_0x0065:
                    kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                    java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                    r4 = r4 | 2
                    goto L_0x0037
                L_0x006e:
                    com.sumsub.sns.core.data.model.ReviewAnswerType$a r11 = com.sumsub.sns.core.data.model.ReviewAnswerType.a.f33623a
                    java.lang.Object r1 = r14.p(r0, r5, r11, r1)
                    r4 = r4 | 1
                    goto L_0x0037
                L_0x0077:
                    r10 = 0
                    goto L_0x0037
                L_0x0079:
                    r5 = r4
                    r6 = r7
                    r3 = r8
                    r2 = r9
                L_0x007d:
                    r14.c(r0)
                    com.sumsub.sns.core.data.model.remote.l$c r14 = new com.sumsub.sns.core.data.model.remote.l$c
                    r0 = r1
                    com.sumsub.sns.core.data.model.ReviewAnswerType r0 = (com.sumsub.sns.core.data.model.ReviewAnswerType) r0
                    r7 = r6
                    java.lang.String r7 = (java.lang.String) r7
                    r8 = r3
                    java.lang.String r8 = (java.lang.String) r8
                    r9 = r2
                    java.util.List r9 = (java.util.List) r9
                    r10 = 0
                    r4 = r14
                    r6 = r0
                    r4.<init>((int) r5, (com.sumsub.sns.core.data.model.ReviewAnswerType) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List) r9, (kotlinx.serialization.internal.z1) r10)
                    return r14
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.l.c.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.l$c");
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                e2 e2Var = e2.f43502a;
                return new wn.c[]{xn.a.t(ReviewAnswerType.a.f33623a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var))};
            }

            @NotNull
            public f getDescriptor() {
                return f33994b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull c cVar) {
                f descriptor = getDescriptor();
                d b10 = fVar.b(descriptor);
                c.a(cVar, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/l$c$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/l$c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<c> serializer() {
                return a.f33993a;
            }
        }

        public c() {
            this((ReviewAnswerType) null, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
        }

        public /* synthetic */ c(int i10, ReviewAnswerType reviewAnswerType, String str, String str2, List list, z1 z1Var) {
            if ((i10 & 0) != 0) {
                p1.a(i10, 0, a.f33993a.getDescriptor());
            }
            if ((i10 & 1) == 0) {
                this.f33989a = null;
            } else {
                this.f33989a = reviewAnswerType;
            }
            if ((i10 & 2) == 0) {
                this.f33990b = null;
            } else {
                this.f33990b = str;
            }
            if ((i10 & 4) == 0) {
                this.f33991c = null;
            } else {
                this.f33991c = str2;
            }
            if ((i10 & 8) == 0) {
                this.f33992d = null;
            } else {
                this.f33992d = list;
            }
        }

        public static /* synthetic */ c a(c cVar, ReviewAnswerType reviewAnswerType, String str, String str2, List<String> list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                reviewAnswerType = cVar.f33989a;
            }
            if ((i10 & 2) != 0) {
                str = cVar.f33990b;
            }
            if ((i10 & 4) != 0) {
                str2 = cVar.f33991c;
            }
            if ((i10 & 8) != 0) {
                list = cVar.f33992d;
            }
            return cVar.a(reviewAnswerType, str, str2, list);
        }

        public static final void a(@NotNull c cVar, @NotNull d dVar, @NotNull f fVar) {
            boolean z10 = false;
            if (dVar.z(fVar, 0) || cVar.f33989a != null) {
                dVar.i(fVar, 0, ReviewAnswerType.a.f33623a, cVar.f33989a);
            }
            if (dVar.z(fVar, 1) || cVar.f33990b != null) {
                dVar.i(fVar, 1, e2.f43502a, cVar.f33990b);
            }
            if (dVar.z(fVar, 2) || cVar.f33991c != null) {
                dVar.i(fVar, 2, e2.f43502a, cVar.f33991c);
            }
            if (dVar.z(fVar, 3) || cVar.f33992d != null) {
                z10 = true;
            }
            if (z10) {
                dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), cVar.f33992d);
            }
        }

        public static /* synthetic */ void f() {
        }

        public static /* synthetic */ void h() {
        }

        public static /* synthetic */ void j() {
        }

        public static /* synthetic */ void l() {
        }

        public final ReviewAnswerType a() {
            return this.f33989a;
        }

        @NotNull
        public final c a(ReviewAnswerType reviewAnswerType, String str, String str2, List<String> list) {
            return new c(reviewAnswerType, str, str2, list);
        }

        public final String b() {
            return this.f33990b;
        }

        public final String c() {
            return this.f33991c;
        }

        public final List<String> d() {
            return this.f33992d;
        }

        public final ReviewAnswerType e() {
            return this.f33989a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f33989a == cVar.f33989a && Intrinsics.a(this.f33990b, cVar.f33990b) && Intrinsics.a(this.f33991c, cVar.f33991c) && Intrinsics.a(this.f33992d, cVar.f33992d);
        }

        public final String g() {
            return this.f33991c;
        }

        public int hashCode() {
            ReviewAnswerType reviewAnswerType = this.f33989a;
            int i10 = 0;
            int hashCode = (reviewAnswerType == null ? 0 : reviewAnswerType.hashCode()) * 31;
            String str = this.f33990b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f33991c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<String> list = this.f33992d;
            if (list != null) {
                i10 = list.hashCode();
            }
            return hashCode3 + i10;
        }

        public final String i() {
            return this.f33990b;
        }

        public final List<String> k() {
            return this.f33992d;
        }

        @NotNull
        public String toString() {
            return "ReviewResult(answer=" + this.f33989a + ", moderationComment=" + this.f33990b + ", clientComment=" + this.f33991c + ", rejectLabels=" + this.f33992d + ')';
        }

        public c(ReviewAnswerType reviewAnswerType, String str, String str2, List<String> list) {
            this.f33989a = reviewAnswerType;
            this.f33990b = str;
            this.f33991c = str2;
            this.f33992d = list;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(ReviewAnswerType reviewAnswerType, String str, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : reviewAnswerType, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : list);
        }
    }

    public l() {
        this((c) null, (String) null, (String) null, (List) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ l(int i10, c cVar, String str, String str2, List list, Map map, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f33987a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33982a = null;
        } else {
            this.f33982a = cVar;
        }
        if ((i10 & 2) == 0) {
            this.f33983b = null;
        } else {
            this.f33983b = str;
        }
        if ((i10 & 4) == 0) {
            this.f33984c = null;
        } else {
            this.f33984c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f33985d = null;
        } else {
            this.f33985d = list;
        }
        if ((i10 & 16) == 0) {
            this.f33986e = null;
        } else {
            this.f33986e = map;
        }
    }

    public static /* synthetic */ l a(l lVar, c cVar, String str, String str2, List<Integer> list, Map<Integer, c> map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = lVar.f33982a;
        }
        if ((i10 & 2) != 0) {
            str = lVar.f33983b;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = lVar.f33984c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            list = lVar.f33985d;
        }
        List<Integer> list2 = list;
        if ((i10 & 16) != 0) {
            map = lVar.f33986e;
        }
        return lVar.a(cVar, str3, str4, list2, map);
    }

    public static final void a(@NotNull l lVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || lVar.f33982a != null) {
            dVar.i(fVar, 0, c.a.f33993a, lVar.f33982a);
        }
        if (dVar.z(fVar, 1) || lVar.f33983b != null) {
            dVar.i(fVar, 1, e2.f43502a, lVar.f33983b);
        }
        if (dVar.z(fVar, 2) || lVar.f33984c != null) {
            dVar.i(fVar, 2, e2.f43502a, lVar.f33984c);
        }
        if (dVar.z(fVar, 3) || lVar.f33985d != null) {
            dVar.i(fVar, 3, new kotlinx.serialization.internal.f(r0.f43577a), lVar.f33985d);
        }
        if (dVar.z(fVar, 4) || lVar.f33986e != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 4, new v0(r0.f43577a, c.a.f33993a), lVar.f33986e);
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

    public final c a() {
        return this.f33982a;
    }

    @NotNull
    public final l a(c cVar, String str, String str2, List<Integer> list, Map<Integer, c> map) {
        return new l(cVar, str, str2, list, map);
    }

    public final String b() {
        return this.f33983b;
    }

    public final String c() {
        return this.f33984c;
    }

    public final List<Integer> d() {
        return this.f33985d;
    }

    public final Map<Integer, c> e() {
        return this.f33986e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.a(this.f33982a, lVar.f33982a) && Intrinsics.a(this.f33983b, lVar.f33983b) && Intrinsics.a(this.f33984c, lVar.f33984c) && Intrinsics.a(this.f33985d, lVar.f33985d) && Intrinsics.a(this.f33986e, lVar.f33986e);
    }

    public final String f() {
        return this.f33983b;
    }

    public final String h() {
        return this.f33984c;
    }

    public int hashCode() {
        c cVar = this.f33982a;
        int i10 = 0;
        int hashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        String str = this.f33983b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33984c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.f33985d;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<Integer, c> map = this.f33986e;
        if (map != null) {
            i10 = map.hashCode();
        }
        return hashCode4 + i10;
    }

    public final List<Integer> j() {
        return this.f33985d;
    }

    public final Map<Integer, c> l() {
        return this.f33986e;
    }

    public final c n() {
        return this.f33982a;
    }

    @NotNull
    public String toString() {
        return "RemoteRequiredDoc(reviewResult=" + this.f33982a + ", country=" + this.f33983b + ", identity=" + this.f33984c + ", imageIds=" + this.f33985d + ", imageReviewResults=" + this.f33986e + ')';
    }

    public l(c cVar, String str, String str2, List<Integer> list, Map<Integer, c> map) {
        this.f33982a = cVar;
        this.f33983b = str;
        this.f33984c = str2;
        this.f33985d = list;
        this.f33986e = map;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ l(com.sumsub.sns.core.data.model.remote.l.c r5, java.lang.String r6, java.lang.String r7, java.util.List r8, java.util.Map r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.l.<init>(com.sumsub.sns.core.data.model.remote.l$c, java.lang.String, java.lang.String, java.util.List, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
