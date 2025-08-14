package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.IdentitySide;
import com.sumsub.sns.core.data.model.remote.e;
import com.urbanairship.util.Attributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 A2\u00020\u0001:\u0002\b\nBm\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b;\u0010<B\u0001\b\u0017\u0012\u0006\u0010=\u001a\u00020\u001b\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0001\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0001\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b;\u0010@J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rHÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rHÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003Jo\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001bHÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\"\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010 \u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\"R\"\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010'\u0012\u0004\b*\u0010$\u001a\u0004\b(\u0010)R(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010+\u0012\u0004\b.\u0010$\u001a\u0004\b,\u0010-R(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010+\u0012\u0004\b0\u0010$\u001a\u0004\b/\u0010-R(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010+\u0012\u0004\b2\u0010$\u001a\u0004\b1\u0010-R*\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010 \u0012\u0004\b5\u0010$\u001a\u0004\b3\u0010\"\"\u0004\b\b\u00104R\u0011\u00108\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010:\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b9\u00107¨\u0006B"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/k;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "c", "", "d", "e", "Lcom/sumsub/sns/core/data/model/remote/e;", "f", "g", "idDocType", "country", "idDocSubType", "warnings", "errors", "metadata", "imageId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "getIdDocType$annotations", "()V", "h", "getCountry$annotations", "Lcom/sumsub/sns/core/data/model/IdentitySide;", "m", "()Lcom/sumsub/sns/core/data/model/IdentitySide;", "getIdDocSubType$annotations", "Ljava/util/List;", "u", "()Ljava/util/List;", "getWarnings$annotations", "j", "getErrors$annotations", "s", "getMetadata$annotations", "q", "(Ljava/lang/String;)V", "getImageId$annotations", "w", "()Z", "isFatal", "l", "hasErrors", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/IdentitySide;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class k {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33973a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33974b;

    /* renamed from: c  reason: collision with root package name */
    private final IdentitySide f33975c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f33976d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f33977e;

    /* renamed from: f  reason: collision with root package name */
    private final List<e> f33978f;

    /* renamed from: g  reason: collision with root package name */
    private String f33979g;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteIdDoc.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/k;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<k> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33980a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33981b;

        static {
            a aVar = new a();
            f33980a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteIdDoc", aVar, 7);
            pluginGeneratedSerialDescriptor.k("idDocType", true);
            pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, true);
            pluginGeneratedSerialDescriptor.k("idDocSubType", true);
            pluginGeneratedSerialDescriptor.k("warnings", true);
            pluginGeneratedSerialDescriptor.k("errors", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.TAG_METADATA, true);
            pluginGeneratedSerialDescriptor.k("imageId", true);
            f33981b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.k deserialize(@org.jetbrains.annotations.NotNull yn.e r18) {
            /*
                r17 = this;
                kotlinx.serialization.descriptors.f r0 = r17.getDescriptor()
                r1 = r18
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
                if (r2 == 0) goto L_0x0050
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r2, r10)
                java.lang.Object r9 = r1.p(r0, r9, r2, r10)
                com.sumsub.sns.core.data.model.IdentitySide$a r11 = com.sumsub.sns.core.data.model.IdentitySide.a.f33617a
                java.lang.Object r7 = r1.p(r0, r7, r11, r10)
                kotlinx.serialization.internal.f r11 = new kotlinx.serialization.internal.f
                r11.<init>(r2)
                java.lang.Object r5 = r1.p(r0, r5, r11, r10)
                kotlinx.serialization.internal.f r11 = new kotlinx.serialization.internal.f
                r11.<init>(r2)
                java.lang.Object r6 = r1.p(r0, r6, r11, r10)
                kotlinx.serialization.internal.f r11 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.remote.e$a r12 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                r11.<init>(r12)
                java.lang.Object r4 = r1.p(r0, r4, r11, r10)
                java.lang.Object r2 = r1.p(r0, r3, r2, r10)
                r3 = 127(0x7f, float:1.78E-43)
                r15 = r4
                r4 = 127(0x7f, float:1.78E-43)
                goto L_0x00cb
            L_0x0050:
                r8 = r10
                r11 = r8
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r16 = 1
            L_0x0059:
                if (r16 == 0) goto L_0x00c4
                int r9 = r1.n(r0)
                switch(r9) {
                    case -1: goto L_0x00be;
                    case 0: goto L_0x00b1;
                    case 1: goto L_0x00a6;
                    case 2: goto L_0x009b;
                    case 3: goto L_0x008d;
                    case 4: goto L_0x007f;
                    case 5: goto L_0x0071;
                    case 6: goto L_0x0068;
                    default: goto L_0x0062;
                }
            L_0x0062:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x0068:
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r3, r9, r8)
                r2 = r2 | 64
                goto L_0x00a4
            L_0x0071:
                kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.remote.e$a r3 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                r9.<init>(r3)
                java.lang.Object r15 = r1.p(r0, r4, r9, r15)
                r2 = r2 | 32
                goto L_0x00a3
            L_0x007f:
                kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                r3.<init>(r9)
                java.lang.Object r14 = r1.p(r0, r6, r3, r14)
                r2 = r2 | 16
                goto L_0x00a3
            L_0x008d:
                kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                r3.<init>(r9)
                java.lang.Object r13 = r1.p(r0, r5, r3, r13)
                r2 = r2 | 8
                goto L_0x00a3
            L_0x009b:
                com.sumsub.sns.core.data.model.IdentitySide$a r3 = com.sumsub.sns.core.data.model.IdentitySide.a.f33617a
                java.lang.Object r12 = r1.p(r0, r7, r3, r12)
                r2 = r2 | 4
            L_0x00a3:
                r3 = 6
            L_0x00a4:
                r9 = 1
                goto L_0x0059
            L_0x00a6:
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r9 = 1
                java.lang.Object r11 = r1.p(r0, r9, r3, r11)
                r2 = r2 | 2
                r3 = 6
                goto L_0x0059
            L_0x00b1:
                r9 = 1
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r4 = 0
                java.lang.Object r10 = r1.p(r0, r4, r3, r10)
                r2 = r2 | 1
                r3 = 6
                r4 = 5
                goto L_0x0059
            L_0x00be:
                r4 = 0
                r9 = 1
                r4 = 5
                r16 = 0
                goto L_0x0059
            L_0x00c4:
                r4 = r2
                r2 = r8
                r8 = r10
                r9 = r11
                r7 = r12
                r5 = r13
                r6 = r14
            L_0x00cb:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.k r0 = new com.sumsub.sns.core.data.model.remote.k
                r1 = r8
                java.lang.String r1 = (java.lang.String) r1
                r8 = r9
                java.lang.String r8 = (java.lang.String) r8
                com.sumsub.sns.core.data.model.IdentitySide r7 = (com.sumsub.sns.core.data.model.IdentitySide) r7
                r9 = r5
                java.util.List r9 = (java.util.List) r9
                r10 = r6
                java.util.List r10 = (java.util.List) r10
                r11 = r15
                java.util.List r11 = (java.util.List) r11
                java.lang.String r2 = (java.lang.String) r2
                r12 = 0
                r3 = r0
                r5 = r1
                r6 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r2
                r3.<init>((int) r4, (java.lang.String) r5, (java.lang.String) r6, (com.sumsub.sns.core.data.model.IdentitySide) r7, (java.util.List) r8, (java.util.List) r9, (java.util.List) r10, (java.lang.String) r11, (kotlinx.serialization.internal.z1) r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.k.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.k");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(IdentitySide.a.f33617a), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(new kotlinx.serialization.internal.f(e.a.f33924a)), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f33981b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull k kVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            k.a(kVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/k$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/k;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<k> serializer() {
            return a.f33980a;
        }
    }

    public k() {
        this((String) null, (String) null, (IdentitySide) null, (List) null, (List) null, (List) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ k(int i10, String str, String str2, IdentitySide identitySide, List list, List list2, List list3, String str3, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f33980a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33973a = null;
        } else {
            this.f33973a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33974b = null;
        } else {
            this.f33974b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f33975c = null;
        } else {
            this.f33975c = identitySide;
        }
        if ((i10 & 8) == 0) {
            this.f33976d = null;
        } else {
            this.f33976d = list;
        }
        if ((i10 & 16) == 0) {
            this.f33977e = null;
        } else {
            this.f33977e = list2;
        }
        if ((i10 & 32) == 0) {
            this.f33978f = null;
        } else {
            this.f33978f = list3;
        }
        if ((i10 & 64) == 0) {
            this.f33979g = null;
        } else {
            this.f33979g = str3;
        }
    }

    public static /* synthetic */ k a(k kVar, String str, String str2, IdentitySide identitySide, List<String> list, List<String> list2, List<e> list3, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = kVar.f33973a;
        }
        if ((i10 & 2) != 0) {
            str2 = kVar.f33974b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            identitySide = kVar.f33975c;
        }
        IdentitySide identitySide2 = identitySide;
        if ((i10 & 8) != 0) {
            list = kVar.f33976d;
        }
        List<String> list4 = list;
        if ((i10 & 16) != 0) {
            list2 = kVar.f33977e;
        }
        List<String> list5 = list2;
        if ((i10 & 32) != 0) {
            list3 = kVar.f33978f;
        }
        List<e> list6 = list3;
        if ((i10 & 64) != 0) {
            str3 = kVar.f33979g;
        }
        return kVar.a(str, str4, identitySide2, list4, list5, list6, str3);
    }

    public static final void a(@NotNull k kVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || kVar.f33973a != null) {
            dVar.i(fVar, 0, e2.f43502a, kVar.f33973a);
        }
        if (dVar.z(fVar, 1) || kVar.f33974b != null) {
            dVar.i(fVar, 1, e2.f43502a, kVar.f33974b);
        }
        if (dVar.z(fVar, 2) || kVar.f33975c != null) {
            dVar.i(fVar, 2, IdentitySide.a.f33617a, kVar.f33975c);
        }
        if (dVar.z(fVar, 3) || kVar.f33976d != null) {
            dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), kVar.f33976d);
        }
        if (dVar.z(fVar, 4) || kVar.f33977e != null) {
            dVar.i(fVar, 4, new kotlinx.serialization.internal.f(e2.f43502a), kVar.f33977e);
        }
        if (dVar.z(fVar, 5) || kVar.f33978f != null) {
            dVar.i(fVar, 5, new kotlinx.serialization.internal.f(e.a.f33924a), kVar.f33978f);
        }
        if (dVar.z(fVar, 6) || kVar.f33979g != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 6, e2.f43502a, kVar.f33979g);
        }
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ void v() {
    }

    @NotNull
    public final k a(String str, String str2, IdentitySide identitySide, List<String> list, List<String> list2, List<e> list3, String str3) {
        return new k(str, str2, identitySide, list, list2, list3, str3);
    }

    public final String a() {
        return this.f33973a;
    }

    public final String b() {
        return this.f33974b;
    }

    public final IdentitySide c() {
        return this.f33975c;
    }

    public final List<String> d() {
        return this.f33976d;
    }

    public final List<String> e() {
        return this.f33977e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.a(this.f33973a, kVar.f33973a) && Intrinsics.a(this.f33974b, kVar.f33974b) && this.f33975c == kVar.f33975c && Intrinsics.a(this.f33976d, kVar.f33976d) && Intrinsics.a(this.f33977e, kVar.f33977e) && Intrinsics.a(this.f33978f, kVar.f33978f) && Intrinsics.a(this.f33979g, kVar.f33979g);
    }

    public final List<e> f() {
        return this.f33978f;
    }

    public final String g() {
        return this.f33979g;
    }

    public final String h() {
        return this.f33974b;
    }

    public int hashCode() {
        String str = this.f33973a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33974b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IdentitySide identitySide = this.f33975c;
        int hashCode3 = (hashCode2 + (identitySide == null ? 0 : identitySide.hashCode())) * 31;
        List<String> list = this.f33976d;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.f33977e;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<e> list3 = this.f33978f;
        int hashCode6 = (hashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.f33979g;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode6 + i10;
    }

    public final List<String> j() {
        return this.f33977e;
    }

    public final boolean l() {
        List<String> list = this.f33977e;
        boolean z10 = false;
        boolean z11 = list == null || list.isEmpty();
        List<String> list2 = this.f33976d;
        if (list2 == null || list2.isEmpty()) {
            z10 = true;
        }
        return !(z11 & z10);
    }

    public final IdentitySide m() {
        return this.f33975c;
    }

    public final String o() {
        return this.f33973a;
    }

    public final String q() {
        return this.f33979g;
    }

    public final List<e> s() {
        return this.f33978f;
    }

    @NotNull
    public String toString() {
        return "RemoteIdDoc(idDocType=" + this.f33973a + ", country=" + this.f33974b + ", idDocSubType=" + this.f33975c + ", warnings=" + this.f33976d + ", errors=" + this.f33977e + ", metadata=" + this.f33978f + ", imageId=" + this.f33979g + ')';
    }

    public final List<String> u() {
        return this.f33976d;
    }

    public final boolean w() {
        List<String> list = this.f33977e;
        return !(list == null || list.isEmpty());
    }

    public k(String str, String str2, IdentitySide identitySide, List<String> list, List<String> list2, List<e> list3, String str3) {
        this.f33973a = str;
        this.f33974b = str2;
        this.f33975c = identitySide;
        this.f33976d = list;
        this.f33977e = list2;
        this.f33978f = list3;
        this.f33979g = str3;
    }

    public final void a(String str) {
        this.f33979g = str;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ k(java.lang.String r7, java.lang.String r8, com.sumsub.sns.core.data.model.IdentitySide r9, java.util.List r10, java.util.List r11, java.util.List r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.k.<init>(java.lang.String, java.lang.String, com.sumsub.sns.core.data.model.IdentitySide, java.util.List, java.util.List, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
