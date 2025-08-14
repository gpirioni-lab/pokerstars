package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.source.applicant.remote.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 I2\u00020\u0001:\u0002\b'By\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\bC\u0010DB\u0001\b\u0017\u0012\u0006\u0010E\u001a\u00020\u0018\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bC\u0010HJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0001\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b\b\u0010\u0016J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0018HÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\u0019\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0018HÖ\u0001R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\"\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b'\u0010\"\u0012\u0004\b)\u0010&\u001a\u0004\b(\u0010$R\"\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b*\u0010\"\u0012\u0004\b,\u0010&\u001a\u0004\b+\u0010$R\"\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b-\u0010\"\u0012\u0004\b/\u0010&\u001a\u0004\b.\u0010$R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010&\u001a\u0004\b2\u00103R\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b5\u0010\"\u0012\u0004\b7\u0010&\u001a\u0004\b6\u0010$R\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b8\u0010\"\u0012\u0004\b:\u0010&\u001a\u0004\b9\u0010$R\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b;\u0010\"\u0012\u0004\b=\u0010&\u001a\u0004\b<\u0010$R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bB\u0010&\u001a\u0004\b@\u0010A¨\u0006J"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "id", "title", "desc", "type", "", "required", "format", "placeholder", "condition", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/m;", "options", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "getId$annotations", "()V", "b", "x", "getTitle$annotations", "c", "l", "getDesc$annotations", "d", "z", "getType$annotations", "e", "Ljava/lang/Boolean;", "v", "()Ljava/lang/Boolean;", "getRequired$annotations", "f", "n", "getFormat$annotations", "g", "t", "getPlaceholder$annotations", "h", "j", "getCondition$annotations", "i", "Ljava/util/List;", "r", "()Ljava/util/List;", "getOptions$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class g implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<g> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34197a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34198b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34199c;

    /* renamed from: d  reason: collision with root package name */
    private final String f34200d;

    /* renamed from: e  reason: collision with root package name */
    private final Boolean f34201e;

    /* renamed from: f  reason: collision with root package name */
    private final String f34202f;

    /* renamed from: g  reason: collision with root package name */
    private final String f34203g;

    /* renamed from: h  reason: collision with root package name */
    private final String f34204h;

    /* renamed from: i  reason: collision with root package name */
    private final List<m> f34205i;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/Item.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<g> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34206a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34207b;

        static {
            a aVar = new a();
            f34206a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.Item", aVar, 9);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("title", true);
            pluginGeneratedSerialDescriptor.k("desc", true);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
            pluginGeneratedSerialDescriptor.k("required", true);
            pluginGeneratedSerialDescriptor.k("format", true);
            pluginGeneratedSerialDescriptor.k("placeholder", true);
            pluginGeneratedSerialDescriptor.k("condition", true);
            pluginGeneratedSerialDescriptor.k("options", true);
            f34207b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.g deserialize(@org.jetbrains.annotations.NotNull yn.e r21) {
            /*
                r20 = this;
                kotlinx.serialization.descriptors.f r0 = r20.getDescriptor()
                r1 = r21
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 8
                r8 = 4
                r9 = 2
                r10 = 0
                r11 = 1
                r12 = 0
                if (r2 == 0) goto L_0x0052
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r10, r2, r12)
                java.lang.Object r11 = r1.p(r0, r11, r2, r12)
                java.lang.Object r9 = r1.p(r0, r9, r2, r12)
                java.lang.Object r6 = r1.p(r0, r6, r2, r12)
                kotlinx.serialization.internal.i r13 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r8 = r1.p(r0, r8, r13, r12)
                java.lang.Object r5 = r1.p(r0, r5, r2, r12)
                java.lang.Object r4 = r1.p(r0, r4, r2, r12)
                java.lang.Object r2 = r1.p(r0, r3, r2, r12)
                kotlinx.serialization.internal.f r3 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.m$a r13 = com.sumsub.sns.core.data.source.applicant.remote.m.a.f34219a
                r3.<init>(r13)
                java.lang.Object r3 = r1.p(r0, r7, r3, r12)
                r7 = 511(0x1ff, float:7.16E-43)
                r12 = r10
                r10 = r8
                r8 = 511(0x1ff, float:7.16E-43)
                goto L_0x00e5
            L_0x0052:
                r6 = r12
                r8 = r6
                r9 = r8
                r10 = r9
                r11 = r10
                r13 = r11
                r14 = r13
                r15 = r14
                r2 = 0
                r19 = 1
            L_0x005d:
                if (r19 == 0) goto L_0x00dd
                int r5 = r1.n(r0)
                switch(r5) {
                    case -1: goto L_0x00d7;
                    case 0: goto L_0x00c8;
                    case 1: goto L_0x00bc;
                    case 2: goto L_0x00b0;
                    case 3: goto L_0x00a4;
                    case 4: goto L_0x0098;
                    case 5: goto L_0x008d;
                    case 6: goto L_0x0083;
                    case 7: goto L_0x007a;
                    case 8: goto L_0x006c;
                    default: goto L_0x0066;
                }
            L_0x0066:
                wn.r r0 = new wn.r
                r0.<init>((int) r5)
                throw r0
            L_0x006c:
                kotlinx.serialization.internal.f r5 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.m$a r4 = com.sumsub.sns.core.data.source.applicant.remote.m.a.f34219a
                r5.<init>(r4)
                java.lang.Object r8 = r1.p(r0, r7, r5, r8)
                r2 = r2 | 256(0x100, float:3.59E-43)
                goto L_0x00d4
            L_0x007a:
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r3, r4, r6)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00d4
            L_0x0083:
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r5 = 6
                java.lang.Object r9 = r1.p(r0, r5, r4, r9)
                r2 = r2 | 64
                goto L_0x00d4
            L_0x008d:
                r5 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = 5
                java.lang.Object r11 = r1.p(r0, r3, r4, r11)
                r2 = r2 | 32
                goto L_0x00d3
            L_0x0098:
                r3 = 5
                r5 = 6
                kotlinx.serialization.internal.i r4 = kotlinx.serialization.internal.i.f43529a
                r3 = 4
                java.lang.Object r10 = r1.p(r0, r3, r4, r10)
                r2 = r2 | 16
                goto L_0x00d3
            L_0x00a4:
                r3 = 4
                r5 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = 3
                java.lang.Object r15 = r1.p(r0, r3, r4, r15)
                r2 = r2 | 8
                goto L_0x00d3
            L_0x00b0:
                r3 = 3
                r5 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = 2
                java.lang.Object r14 = r1.p(r0, r3, r4, r14)
                r2 = r2 | 4
                goto L_0x00d3
            L_0x00bc:
                r3 = 2
                r5 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r13 = r1.p(r0, r3, r4, r13)
                r2 = r2 | 2
                goto L_0x00d3
            L_0x00c8:
                r3 = 1
                r5 = 6
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r12 = r1.p(r0, r3, r4, r12)
                r2 = r2 | 1
            L_0x00d3:
                r3 = 7
            L_0x00d4:
                r4 = 6
                r5 = 5
                goto L_0x005d
            L_0x00d7:
                r3 = 0
                r3 = 7
                r5 = 5
                r19 = 0
                goto L_0x005d
            L_0x00dd:
                r3 = r8
                r4 = r9
                r5 = r11
                r11 = r13
                r9 = r14
                r8 = r2
                r2 = r6
                r6 = r15
            L_0x00e5:
                r1.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.g r0 = new com.sumsub.sns.core.data.source.applicant.remote.g
                r1 = r12
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r11 = (java.lang.String) r11
                r12 = r9
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String r6 = (java.lang.String) r6
                r13 = r10
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r15 = r4
                java.lang.String r15 = (java.lang.String) r15
                r16 = r2
                java.lang.String r16 = (java.lang.String) r16
                r17 = r3
                java.util.List r17 = (java.util.List) r17
                r18 = 0
                r7 = r0
                r9 = r1
                r10 = r11
                r11 = r12
                r12 = r6
                r7.<init>((int) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.Boolean) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.util.List) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.g.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.g");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(i.f43529a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(m.a.f34219a))};
        }

        @NotNull
        public f getDescriptor() {
            return f34207b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull g gVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            g.a(gVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/g$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<g> serializer() {
            return a.f34206a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<g> {
        @NotNull
        /* renamed from: a */
        public final g createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(m.CREATOR.createFromParcel(parcel));
                }
            }
            return new g(readString, readString2, readString3, readString4, bool, readString5, readString6, readString7, arrayList);
        }

        @NotNull
        /* renamed from: a */
        public final g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public g() {
        this((String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (List) null, 511, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ g(int i10, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34206a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34197a = null;
        } else {
            this.f34197a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34198b = null;
        } else {
            this.f34198b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f34199c = null;
        } else {
            this.f34199c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f34200d = null;
        } else {
            this.f34200d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f34201e = null;
        } else {
            this.f34201e = bool;
        }
        if ((i10 & 32) == 0) {
            this.f34202f = null;
        } else {
            this.f34202f = str5;
        }
        if ((i10 & 64) == 0) {
            this.f34203g = null;
        } else {
            this.f34203g = str6;
        }
        if ((i10 & 128) == 0) {
            this.f34204h = null;
        } else {
            this.f34204h = str7;
        }
        if ((i10 & 256) == 0) {
            this.f34205i = r.j();
        } else {
            this.f34205i = list;
        }
    }

    public static /* synthetic */ g a(g gVar, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, List list, int i10, Object obj) {
        g gVar2 = gVar;
        int i11 = i10;
        return gVar.a((i11 & 1) != 0 ? gVar2.f34197a : str, (i11 & 2) != 0 ? gVar2.f34198b : str2, (i11 & 4) != 0 ? gVar2.f34199c : str3, (i11 & 8) != 0 ? gVar2.f34200d : str4, (i11 & 16) != 0 ? gVar2.f34201e : bool, (i11 & 32) != 0 ? gVar2.f34202f : str5, (i11 & 64) != 0 ? gVar2.f34203g : str6, (i11 & 128) != 0 ? gVar2.f34204h : str7, (i11 & 256) != 0 ? gVar2.f34205i : list);
    }

    public static final void a(@NotNull g gVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18 = false;
        if (!dVar.z(fVar, 0) && gVar.f34197a == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 0, e2.f43502a, gVar.f34197a);
        }
        if (!dVar.z(fVar, 1) && gVar.f34198b == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            dVar.i(fVar, 1, e2.f43502a, gVar.f34198b);
        }
        if (!dVar.z(fVar, 2) && gVar.f34199c == null) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            dVar.i(fVar, 2, e2.f43502a, gVar.f34199c);
        }
        if (!dVar.z(fVar, 3) && gVar.f34200d == null) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            dVar.i(fVar, 3, e2.f43502a, gVar.f34200d);
        }
        if (!dVar.z(fVar, 4) && gVar.f34201e == null) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (z14) {
            dVar.i(fVar, 4, i.f43529a, gVar.f34201e);
        }
        if (!dVar.z(fVar, 5) && gVar.f34202f == null) {
            z15 = false;
        } else {
            z15 = true;
        }
        if (z15) {
            dVar.i(fVar, 5, e2.f43502a, gVar.f34202f);
        }
        if (!dVar.z(fVar, 6) && gVar.f34203g == null) {
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            dVar.i(fVar, 6, e2.f43502a, gVar.f34203g);
        }
        if (!dVar.z(fVar, 7) && gVar.f34204h == null) {
            z17 = false;
        } else {
            z17 = true;
        }
        if (z17) {
            dVar.i(fVar, 7, e2.f43502a, gVar.f34204h);
        }
        if (dVar.z(fVar, 8) || !Intrinsics.a(gVar.f34205i, r.j())) {
            z18 = true;
        }
        if (z18) {
            dVar.i(fVar, 8, new kotlinx.serialization.internal.f(m.a.f34219a), gVar.f34205i);
        }
    }

    @NotNull
    public final g a(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, List<m> list) {
        return new g(str, str2, str3, str4, bool, str5, str6, str7, list);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.a(this.f34197a, gVar.f34197a) && Intrinsics.a(this.f34198b, gVar.f34198b) && Intrinsics.a(this.f34199c, gVar.f34199c) && Intrinsics.a(this.f34200d, gVar.f34200d) && Intrinsics.a(this.f34201e, gVar.f34201e) && Intrinsics.a(this.f34202f, gVar.f34202f) && Intrinsics.a(this.f34203g, gVar.f34203g) && Intrinsics.a(this.f34204h, gVar.f34204h) && Intrinsics.a(this.f34205i, gVar.f34205i);
    }

    public int hashCode() {
        String str = this.f34197a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34198b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34199c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34200d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f34201e;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f34202f;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f34203g;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f34204h;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<m> list = this.f34205i;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode8 + i10;
    }

    public final String j() {
        return this.f34204h;
    }

    public final String l() {
        return this.f34199c;
    }

    public final String n() {
        return this.f34202f;
    }

    public final String p() {
        return this.f34197a;
    }

    public final List<m> r() {
        return this.f34205i;
    }

    public final String t() {
        return this.f34203g;
    }

    @NotNull
    public String toString() {
        return "Item(id=" + this.f34197a + ", title=" + this.f34198b + ", desc=" + this.f34199c + ", type=" + this.f34200d + ", required=" + this.f34201e + ", format=" + this.f34202f + ", placeholder=" + this.f34203g + ", condition=" + this.f34204h + ", options=" + this.f34205i + ')';
    }

    public final Boolean v() {
        return this.f34201e;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34197a);
        parcel.writeString(this.f34198b);
        parcel.writeString(this.f34199c);
        parcel.writeString(this.f34200d);
        Boolean bool = this.f34201e;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.f34202f);
        parcel.writeString(this.f34203g);
        parcel.writeString(this.f34204h);
        List<m> list = this.f34205i;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (m writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }

    public final String x() {
        return this.f34198b;
    }

    public final String z() {
        return this.f34200d;
    }

    public g(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, List<m> list) {
        this.f34197a = str;
        this.f34198b = str2;
        this.f34199c = str3;
        this.f34200d = str4;
        this.f34201e = bool;
        this.f34202f = str5;
        this.f34203g = str6;
        this.f34204h = str7;
        this.f34205i = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ g(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Boolean r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.List r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r2 = r18
        L_0x003d:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0046
            java.util.List r0 = kotlin.collections.r.j()
            goto L_0x0048
        L_0x0046:
            r0 = r19
        L_0x0048:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r2
            r20 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.g.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
