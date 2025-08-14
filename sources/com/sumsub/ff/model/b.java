package com.sumsub.ff.model;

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
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 &2\u00020\u0001:\u0002\b\u0016B'\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b \u0010!B;\b\u0017\u0012\u0006\u0010\"\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u000e\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b \u0010%J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u0015\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0019\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012R\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/sumsub/ff/model/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Z", "f", "()Z", "getExperiment$annotations", "()V", "experiment", "b", "d", "getEnabled$annotations", "enabled", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "getValue$annotations", "value", "<init>", "(ZZLjava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(IZZLjava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0497b Companion = new C0497b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f32449a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f32450b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32451c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/ff/model/RemoteFeatureFlag.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/ff/model/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32452a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32453b;

        static {
            a aVar = new a();
            f32452a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.ff.model.RemoteFeatureFlag", aVar, 3);
            pluginGeneratedSerialDescriptor.k("experiment", true);
            pluginGeneratedSerialDescriptor.k("enabled", true);
            pluginGeneratedSerialDescriptor.k("value", true);
            f32453b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.ff.model.b deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
            /*
                r16 = this;
                kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                r1 = r17
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 2
                r4 = 1
                r5 = 0
                r6 = 0
                if (r2 == 0) goto L_0x0027
                boolean r2 = r1.D(r0, r5)
                boolean r4 = r1.D(r0, r4)
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r3 = r1.p(r0, r3, r5, r6)
                r5 = 7
                r12 = r2
                r13 = r4
                r11 = 7
                goto L_0x005e
            L_0x0027:
                r8 = r6
                r2 = 0
                r6 = 0
                r7 = 0
                r9 = 1
            L_0x002c:
                if (r9 == 0) goto L_0x005a
                int r10 = r1.n(r0)
                r11 = -1
                if (r10 == r11) goto L_0x0058
                if (r10 == 0) goto L_0x0051
                if (r10 == r4) goto L_0x004a
                if (r10 != r3) goto L_0x0044
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r3, r10, r8)
                r7 = r7 | 4
                goto L_0x002c
            L_0x0044:
                wn.r r0 = new wn.r
                r0.<init>((int) r10)
                throw r0
            L_0x004a:
                boolean r6 = r1.D(r0, r4)
                r7 = r7 | 2
                goto L_0x002c
            L_0x0051:
                boolean r2 = r1.D(r0, r5)
                r7 = r7 | 1
                goto L_0x002c
            L_0x0058:
                r9 = 0
                goto L_0x002c
            L_0x005a:
                r12 = r2
                r13 = r6
                r11 = r7
                r3 = r8
            L_0x005e:
                r1.c(r0)
                com.sumsub.ff.model.b r0 = new com.sumsub.ff.model.b
                r14 = r3
                java.lang.String r14 = (java.lang.String) r14
                r15 = 0
                r10 = r0
                r10.<init>((int) r11, (boolean) r12, (boolean) r13, (java.lang.String) r14, (kotlinx.serialization.internal.z1) r15)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.ff.model.b.a.deserialize(yn.e):com.sumsub.ff.model.b");
        }

        @NotNull
        public c<?>[] childSerializers() {
            i iVar = i.f43529a;
            return new c[]{iVar, iVar, xn.a.t(e2.f43502a)};
        }

        @NotNull
        public f getDescriptor() {
            return f32453b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull b bVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            b.a(bVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/ff/model/b$b;", "", "Lwn/c;", "Lcom/sumsub/ff/model/b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ff.model.b$b  reason: collision with other inner class name */
    public static final class C0497b {
        private C0497b() {
        }

        public /* synthetic */ C0497b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<b> serializer() {
            return a.f32452a;
        }
    }

    public b() {
        this(false, false, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ b(int i10, boolean z10, boolean z11, String str, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32452a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32449a = false;
        } else {
            this.f32449a = z10;
        }
        if ((i10 & 2) == 0) {
            this.f32450b = false;
        } else {
            this.f32450b = z11;
        }
        if ((i10 & 4) == 0) {
            this.f32451c = null;
        } else {
            this.f32451c = str;
        }
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || bVar.f32449a) {
            dVar.x(fVar, 0, bVar.f32449a);
        }
        if (dVar.z(fVar, 1) || bVar.f32450b) {
            dVar.x(fVar, 1, bVar.f32450b);
        }
        if (dVar.z(fVar, 2) || bVar.f32451c != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 2, e2.f43502a, bVar.f32451c);
        }
    }

    public final boolean d() {
        return this.f32450b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32449a == bVar.f32449a && this.f32450b == bVar.f32450b && Intrinsics.a(this.f32451c, bVar.f32451c);
    }

    public final String h() {
        return this.f32451c;
    }

    public int hashCode() {
        boolean z10 = this.f32449a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f32450b;
        if (!z12) {
            z11 = z12;
        }
        int i11 = (i10 + (z11 ? 1 : 0)) * 31;
        String str = this.f32451c;
        return i11 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RemoteFeatureFlag(experiment=" + this.f32449a + ", enabled=" + this.f32450b + ", value=" + this.f32451c + ')';
    }

    public b(boolean z10, boolean z11, String str) {
        this.f32449a = z10;
        this.f32450b = z11;
        this.f32451c = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, boolean z11, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : str);
    }
}
