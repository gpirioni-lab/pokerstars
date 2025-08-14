package com.sumsub.sns.core.data.model.remote.response;

import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.remote.l;
import com.sumsub.sns.core.data.model.remote.response.c;
import com.sumsub.sns.core.data.model.remote.response.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 -2\u00020\u0001:\u0002\b\rB7\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b'\u0010(BM\b\u0017\u0012\u0006\u0010)\u001a\u00020\u0015\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0018\b\u0001\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b'\u0010,J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J9\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR.\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b \u0010!R\"\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010#\u0012\u0004\b&\u0010\u001e\u001a\u0004\b$\u0010%¨\u0006."}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/f;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sns/core/data/model/remote/response/c;", "", "Lcom/sumsub/sns/core/data/model/DocumentType;", "Lcom/sumsub/sns/core/data/model/remote/l;", "b", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "c", "inspectionReview", "requiredIdDocsStatus", "workflowStatus", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/remote/response/c;", "d", "()Lcom/sumsub/sns/core/data/model/remote/response/c;", "getInspectionReview$annotations", "()V", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "getRequiredIdDocsStatus$annotations", "Lcom/sumsub/sns/core/data/model/remote/response/h;", "h", "()Lcom/sumsub/sns/core/data/model/remote/response/h;", "getWorkflowStatus$annotations", "<init>", "(Lcom/sumsub/sns/core/data/model/remote/response/c;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/remote/response/h;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/model/remote/response/c;Ljava/util/Map;Lcom/sumsub/sns/core/data/model/remote/response/h;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class f {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final c f34094a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<DocumentType, l> f34095b;

    /* renamed from: c  reason: collision with root package name */
    private final h f34096c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/RequiredIdDocsStatusResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/f;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<f> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34097a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ kotlinx.serialization.descriptors.f f34098b;

        static {
            a aVar = new a();
            f34097a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.RequiredIdDocsStatusResponse", aVar, 3);
            pluginGeneratedSerialDescriptor.k("inspectionReview", true);
            pluginGeneratedSerialDescriptor.k("requiredIdDocsStatus", true);
            pluginGeneratedSerialDescriptor.k("workflowStatus", true);
            f34098b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.response.f deserialize(@org.jetbrains.annotations.NotNull yn.e r13) {
            /*
                r12 = this;
                kotlinx.serialization.descriptors.f r0 = r12.getDescriptor()
                yn.c r13 = r13.b(r0)
                boolean r1 = r13.o()
                r2 = 0
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0033
                com.sumsub.sns.core.data.model.remote.response.c$a r1 = com.sumsub.sns.core.data.model.remote.response.c.a.f34009a
                java.lang.Object r1 = r13.p(r0, r4, r1, r2)
                kotlinx.serialization.internal.v0 r4 = new kotlinx.serialization.internal.v0
                com.sumsub.sns.core.data.model.DocumentType$a$a r6 = com.sumsub.sns.core.data.model.DocumentType.a.C0543a.f33613a
                com.sumsub.sns.core.data.model.remote.l$a r7 = com.sumsub.sns.core.data.model.remote.l.a.f33987a
                wn.c r7 = xn.a.t(r7)
                r4.<init>(r6, r7)
                java.lang.Object r4 = r13.z(r0, r5, r4, r2)
                com.sumsub.sns.core.data.model.remote.response.h$a r5 = com.sumsub.sns.core.data.model.remote.response.h.a.f34112a
                java.lang.Object r2 = r13.p(r0, r3, r5, r2)
                r3 = 7
                r3 = r4
                r4 = 7
                goto L_0x0078
            L_0x0033:
                r1 = r2
                r6 = r1
                r7 = 0
                r8 = 1
            L_0x0037:
                if (r8 == 0) goto L_0x0074
                int r9 = r13.n(r0)
                r10 = -1
                if (r9 == r10) goto L_0x0072
                if (r9 == 0) goto L_0x0069
                if (r9 == r5) goto L_0x0055
                if (r9 != r3) goto L_0x004f
                com.sumsub.sns.core.data.model.remote.response.h$a r9 = com.sumsub.sns.core.data.model.remote.response.h.a.f34112a
                java.lang.Object r6 = r13.p(r0, r3, r9, r6)
                r7 = r7 | 4
                goto L_0x0037
            L_0x004f:
                wn.r r13 = new wn.r
                r13.<init>((int) r9)
                throw r13
            L_0x0055:
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                com.sumsub.sns.core.data.model.DocumentType$a$a r10 = com.sumsub.sns.core.data.model.DocumentType.a.C0543a.f33613a
                com.sumsub.sns.core.data.model.remote.l$a r11 = com.sumsub.sns.core.data.model.remote.l.a.f33987a
                wn.c r11 = xn.a.t(r11)
                r9.<init>(r10, r11)
                java.lang.Object r1 = r13.z(r0, r5, r9, r1)
                r7 = r7 | 2
                goto L_0x0037
            L_0x0069:
                com.sumsub.sns.core.data.model.remote.response.c$a r9 = com.sumsub.sns.core.data.model.remote.response.c.a.f34009a
                java.lang.Object r2 = r13.p(r0, r4, r9, r2)
                r7 = r7 | 1
                goto L_0x0037
            L_0x0072:
                r8 = 0
                goto L_0x0037
            L_0x0074:
                r3 = r1
                r1 = r2
                r2 = r6
                r4 = r7
            L_0x0078:
                r13.c(r0)
                com.sumsub.sns.core.data.model.remote.response.f r13 = new com.sumsub.sns.core.data.model.remote.response.f
                r5 = r1
                com.sumsub.sns.core.data.model.remote.response.c r5 = (com.sumsub.sns.core.data.model.remote.response.c) r5
                r6 = r3
                java.util.Map r6 = (java.util.Map) r6
                r7 = r2
                com.sumsub.sns.core.data.model.remote.response.h r7 = (com.sumsub.sns.core.data.model.remote.response.h) r7
                r8 = 0
                r3 = r13
                r3.<init>((int) r4, (com.sumsub.sns.core.data.model.remote.response.c) r5, (java.util.Map) r6, (com.sumsub.sns.core.data.model.remote.response.h) r7, (kotlinx.serialization.internal.z1) r8)
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.f.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.f");
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{xn.a.t(c.a.f34009a), new v0(DocumentType.a.C0543a.f33613a, xn.a.t(l.a.f33987a)), xn.a.t(h.a.f34112a)};
        }

        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return f34098b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull f fVar2) {
            kotlinx.serialization.descriptors.f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            f.a(fVar2, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/f$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/f;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<f> serializer() {
            return a.f34097a;
        }
    }

    public f() {
        this((c) null, (Map) null, (h) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ f(int i10, c cVar, Map map, h hVar, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34097a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34094a = null;
        } else {
            this.f34094a = cVar;
        }
        if ((i10 & 2) == 0) {
            this.f34095b = n0.i();
        } else {
            this.f34095b = map;
        }
        if ((i10 & 4) == 0) {
            this.f34096c = null;
        } else {
            this.f34096c = hVar;
        }
    }

    public static /* synthetic */ f a(f fVar, c cVar, Map<DocumentType, l> map, h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = fVar.f34094a;
        }
        if ((i10 & 2) != 0) {
            map = fVar.f34095b;
        }
        if ((i10 & 4) != 0) {
            hVar = fVar.f34096c;
        }
        return fVar.a(cVar, map, hVar);
    }

    public static final void a(@NotNull f fVar, @NotNull d dVar, @NotNull kotlinx.serialization.descriptors.f fVar2) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (!dVar.z(fVar2, 0) && fVar.f34094a == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar2, 0, c.a.f34009a, fVar.f34094a);
        }
        if (!dVar.z(fVar2, 1) && Intrinsics.a(fVar.f34095b, n0.i())) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            dVar.e(fVar2, 1, new v0(DocumentType.a.C0543a.f33613a, xn.a.t(l.a.f33987a)), fVar.f34095b);
        }
        if (dVar.z(fVar2, 2) || fVar.f34096c != null) {
            z12 = true;
        }
        if (z12) {
            dVar.i(fVar2, 2, h.a.f34112a, fVar.f34096c);
        }
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public final c a() {
        return this.f34094a;
    }

    @NotNull
    public final f a(c cVar, @NotNull Map<DocumentType, l> map, h hVar) {
        return new f(cVar, map, hVar);
    }

    @NotNull
    public final Map<DocumentType, l> b() {
        return this.f34095b;
    }

    public final h c() {
        return this.f34096c;
    }

    public final c d() {
        return this.f34094a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f34094a, fVar.f34094a) && Intrinsics.a(this.f34095b, fVar.f34095b) && Intrinsics.a(this.f34096c, fVar.f34096c);
    }

    @NotNull
    public final Map<DocumentType, l> f() {
        return this.f34095b;
    }

    public final h h() {
        return this.f34096c;
    }

    public int hashCode() {
        c cVar = this.f34094a;
        int i10 = 0;
        int hashCode = (((cVar == null ? 0 : cVar.hashCode()) * 31) + this.f34095b.hashCode()) * 31;
        h hVar = this.f34096c;
        if (hVar != null) {
            i10 = hVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "RequiredIdDocsStatusResponse(inspectionReview=" + this.f34094a + ", requiredIdDocsStatus=" + this.f34095b + ", workflowStatus=" + this.f34096c + ')';
    }

    public f(c cVar, @NotNull Map<DocumentType, l> map, h hVar) {
        this.f34094a = cVar;
        this.f34095b = map;
        this.f34096c = hVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(c cVar, Map map, h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? n0.i() : map, (i10 & 4) != 0 ? null : hVar);
    }
}
