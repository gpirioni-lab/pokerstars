package com.sumsub.sentry;

import com.sumsub.sentry.f;
import com.sumsub.sentry.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\b\u0012B#\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0017\u0010\u0018B9\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\b\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sentry/g;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sentry/r;", "Lcom/sumsub/sentry/r;", "c", "()Lcom/sumsub/sentry/r;", "getSdkInfo$annotations", "()V", "sdkInfo", "", "Lcom/sumsub/sentry/f;", "b", "Ljava/util/List;", "()Ljava/util/List;", "getImages$annotations", "images", "<init>", "(Lcom/sumsub/sentry/r;Ljava/util/List;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sentry/r;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class g {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final r f32830a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f32831b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/DebugMeta.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/g;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<g> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32832a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32833b;

        static {
            a aVar = new a();
            f32832a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.DebugMeta", aVar, 2);
            pluginGeneratedSerialDescriptor.k("sdk_info", true);
            pluginGeneratedSerialDescriptor.k("images", true);
            f32833b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public g deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            c b10 = eVar.b(descriptor);
            if (b10.o()) {
                obj2 = b10.p(descriptor, 0, r.a.f32972a, null);
                obj = b10.z(descriptor, 1, new kotlinx.serialization.internal.f(f.a.f32822a), null);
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
                        obj2 = b10.p(descriptor, 0, r.a.f32972a, obj2);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj3 = b10.z(descriptor, 1, new kotlinx.serialization.internal.f(f.a.f32822a), obj3);
                        i11 |= 2;
                    } else {
                        throw new wn.r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new g(i10, (r) obj2, (List) obj, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            return new wn.c[]{xn.a.t(r.a.f32972a), new kotlinx.serialization.internal.f(f.a.f32822a)};
        }

        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return f32833b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull g gVar) {
            kotlinx.serialization.descriptors.f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            g.a(gVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/g$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/g;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<g> serializer() {
            return a.f32832a;
        }
    }

    public g() {
        this((r) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ g(int i10, r rVar, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32832a.getDescriptor());
        }
        this.f32830a = (i10 & 1) == 0 ? null : rVar;
        if ((i10 & 2) == 0) {
            this.f32831b = new ArrayList();
        } else {
            this.f32831b = list;
        }
    }

    public static final void a(@NotNull g gVar, @NotNull d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || gVar.f32830a != null) {
            dVar.i(fVar, 0, r.a.f32972a, gVar.f32830a);
        }
        if (dVar.z(fVar, 1) || !Intrinsics.a(gVar.f32831b, new ArrayList())) {
            z10 = true;
        }
        if (z10) {
            dVar.e(fVar, 1, new kotlinx.serialization.internal.f(f.a.f32822a), gVar.f32831b);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public final r c() {
        return this.f32830a;
    }

    public g(r rVar, @NotNull List<f> list) {
        this.f32830a = rVar;
        this.f32831b = list;
    }

    @NotNull
    public final List<f> a() {
        return this.f32831b;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(r rVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : rVar, (i10 & 2) != 0 ? new ArrayList() : list);
    }
}
