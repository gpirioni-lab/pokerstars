package com.sumsub.sns.geo.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000  2\u00020\u0001:\u0002\b\u0010B\u001f\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aB9\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0001\u0010\u000f\u001a\u00020\t\u0012\b\b\u0001\u0010\u0013\u001a\u00020\t\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0014\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001fJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR \u0010\u0013\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\fR \u0010\u0018\u001a\u00020\u00148\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u0012\u0004\b\u0017\u0010\u000e\u001a\u0004\b\b\u0010\u0016¨\u0006!"}, d2 = {"Lcom/sumsub/sns/geo/model/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "D", "c", "()D", "getLatitude$annotations", "()V", "latitude", "b", "e", "getLongitude$annotations", "longitude", "", "F", "()F", "getAccuracy$annotations", "accuracy", "<init>", "(DDF)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(IDDFLkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0591b Companion = new C0591b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final double f35006a;

    /* renamed from: b  reason: collision with root package name */
    private final double f35007b;

    /* renamed from: c  reason: collision with root package name */
    private final float f35008c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/geo/model/Location.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/geo/model/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f35009a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f35010b;

        static {
            a aVar = new a();
            f35009a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.geo.model.Location", aVar, 3);
            pluginGeneratedSerialDescriptor.k("lat", false);
            pluginGeneratedSerialDescriptor.k("lon", false);
            pluginGeneratedSerialDescriptor.k("accuracy", false);
            f35010b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public b deserialize(@NotNull e eVar) {
            float f10;
            double d10;
            double d11;
            int i10;
            f descriptor = getDescriptor();
            c b10 = eVar.b(descriptor);
            if (b10.o()) {
                double G = b10.G(descriptor, 0);
                double G2 = b10.G(descriptor, 1);
                f10 = b10.v(descriptor, 2);
                d10 = G2;
                d11 = G;
                i10 = 7;
            } else {
                float f11 = 0.0f;
                double d12 = 0.0d;
                boolean z10 = true;
                double d13 = 0.0d;
                int i11 = 0;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        d12 = b10.G(descriptor, 0);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        d13 = b10.G(descriptor, 1);
                        i11 |= 2;
                    } else if (n10 == 2) {
                        f11 = b10.v(descriptor, 2);
                        i11 |= 4;
                    } else {
                        throw new r(n10);
                    }
                }
                f10 = f11;
                i10 = i11;
                d10 = d13;
                d11 = d12;
            }
            b10.c(descriptor);
            return new b(i10, d11, d10, f10, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            a0 a0Var = a0.f43463a;
            return new wn.c[]{a0Var, a0Var, h0.f43520a};
        }

        @NotNull
        public f getDescriptor() {
            return f35010b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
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

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/geo/model/b$b;", "", "Lwn/c;", "Lcom/sumsub/sns/geo/model/b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.geo.model.b$b  reason: collision with other inner class name */
    public static final class C0591b {
        private C0591b() {
        }

        public /* synthetic */ C0591b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<b> serializer() {
            return a.f35009a;
        }
    }

    public b(double d10, double d11, float f10) {
        this.f35006a = d10;
        this.f35007b = d11;
        this.f35008c = f10;
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        dVar.E(fVar, 0, bVar.f35006a);
        dVar.E(fVar, 1, bVar.f35007b);
        dVar.s(fVar, 2, bVar.f35008c);
    }

    public /* synthetic */ b(int i10, double d10, double d11, float f10, z1 z1Var) {
        if (7 != (i10 & 7)) {
            p1.a(i10, 7, a.f35009a.getDescriptor());
        }
        this.f35006a = d10;
        this.f35007b = d11;
        this.f35008c = f10;
    }
}
